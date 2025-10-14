import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MateriaService, Materia } from '../services/materia.service';
import { AuthService } from '../services/auth.service';
import { ProfesorService } from '../services/profesor.service'; // 👈 nuevo servicio para traer profesores
import { Profesor } from '../model/profesor.model';

@Component({
  selector: 'app-materia-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './materias.html',
  styleUrls: ['./materias.css']
})
export class Materias {
  materias: Materia[] = [];
  materia: Partial<Materia> = {};
  busquedaNombre: string = '';
  editando: Materia | null = null; // para saber cuál fila está en edición

  profesores: Profesor[] = []; // lista de profesores disponibles
  profesorSeleccionadoNuevo: number | null = null; // para el alta
  editandoProfesorId: number | null = null;       // para edición


  constructor(
    private materiaService: MateriaService,
    private profesorService: ProfesorService, // inyectamos el servicio de profesores
    private authService: AuthService
  ) { }

  ngOnInit() {
    this.cargarMaterias();
    this.cargarProfesores(); // cargamos profesores al iniciar
  }

  // --- Rol check ---
  isAdmin(): boolean {
    return this.authService.esAdmin();
  }

  cargarMaterias() {
    this.materiaService.getMaterias().subscribe((data) => (this.materias = data));
  }

  cargarProfesores() {
    this.profesorService.getProfesores().subscribe((data) => (this.profesores = data));
  }

  agregarMateria() {
    if (!this.isAdmin()) return;
    if (this.profesorSeleccionadoNuevo) {
      this.materia.profesor = { id: this.profesorSeleccionadoNuevo } as Profesor;
    }

    this.materiaService.crearMateria(this.materia).subscribe({
      next: () => {
        this.cargarMaterias();
        this.resetForm();
      },
      error: (err) => {
        if (err.error && err.error.error) {
          alert(err.error.error); // muestra el mensaje del backend
        } else {
          alert("Error al crear la materia");
        }
        console.error(err);
      }
    });
  }

  // modificarMateria() {
  //   if (!this.isAdmin() || !this.editando?.id) return;

  //   if (this.editandoProfesorId) {
  //     this.editando.profesor = { id: this.editandoProfesorId } as Profesor;
  //   }

  //   this.materiaService.actualizarMateria(this.editando.id, this.editando).subscribe({
  //     next: () => {
  //       this.cargarMaterias();
  //       this.resetForm();
  //     },
  //     error: (err) => {
  //       if (err.status === 400 && err.error) {
  //         const mensajes = Object.values(err.error).join('\n');
  //         alert(mensajes);
  //       } else {
  //         alert("Error inesperado al actualizar la materia");
  //       }
  //     }
  //   });
  // }

  guardarEdicion() {
    if (!this.isAdmin() || !this.editando?.id) return;
    if (this.editandoProfesorId) {
      this.editando.profesor = { id: this.editandoProfesorId } as Profesor;
    }

    this.materiaService.actualizarMateria(this.editando.id, this.editando).subscribe({
      next: () => {
        this.cargarMaterias();
        this.editando = null;
        this.editandoProfesorId = null;
      },
      error: (err) => {
        if (err.status === 400 && err.error) {
          const mensajes = Object.values(err.error).join('\n');
          alert(mensajes);
        } else {
          alert("Error inesperado al actualizar la materia");
        }
      }
    });
  }

  buscarMaterias() {
    const nombre = this.busquedaNombre.trim();
    if (!nombre) {
      alert("Por favor, ingrese un nombre para buscar la materia.");
      return;
    }

    this.materiaService.buscarMaterias(nombre).subscribe({
      next: (data) => {
        if (data.length === 0) {
          alert(`No se encontraron materias con el nombre "${nombre}".`);
        } else {
          this.materias = data;
        }
      },
      error: (err) => {
        console.error(err);
        alert("Ocurrió un error al buscar las materias.");
      }
    });
  }

  eliminarMateria(id: number) {
    if (!this.isAdmin()) return;
    const confirmado = confirm("¿Estás seguro que querés eliminar esta materia?");
    if (!confirmado) return;

    this.materiaService.eliminarMateria(id).subscribe({
      next: () => {
        if (this.busquedaNombre.trim()) {
          this.buscarMaterias();
        } else {
          this.cargarMaterias();
        }
      },
      error: (err) => {
        alert("Ocurrió un error al eliminar la materia");
        console.error(err);
      }
    });
  }

  // ----- edición en tabla -----
  activarEdicion(m: Materia) {
    if (!this.isAdmin()) return;
    this.editando = { ...m };
    this.editandoProfesorId = m.profesor?.id || null; // preseleccionar en el menú
  }

  cancelarEdicion() {
    this.editando = null;
    this.editandoProfesorId = null;
  }

  resetForm() {
    this.materia = {};
    this.editandoProfesorId = null;
  }
}
