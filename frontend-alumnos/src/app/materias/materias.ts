import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MateriaService, Materia, Profesor } from '../services/materia.service';
import { AuthService } from '../services/auth.service'; // servicio para manejar roles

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
  profesorIdInput: number | null = null;
  editando: Materia | null = null; // <-- para saber cuál fila está en edición

  constructor(private materiaService: MateriaService, private authService: AuthService) { } // para saber el rol

  ngOnInit() {
    this.cargarMaterias();
  }

  // --- Rol check ---
  isAdmin(): boolean {
    return this.authService.esAdmin();
  }

  cargarMaterias() {
    this.materiaService.getMaterias().subscribe((data) => (this.materias = data));
  }

  agregarMateria() {
    if (!this.isAdmin()) return;
    if (this.profesorIdInput) {
      this.materia.profesor = { id: this.profesorIdInput } as Profesor;
    }
    this.materiaService.crearMateria(this.materia).subscribe(() => this.cargarMaterias());
    this.resetForm();
  }

  modificarMateria() {
    if (!this.isAdmin() || !this.materia.id) return;
    if (this.materia.id) {
      if (this.profesorIdInput) {
        this.materia.profesor = { id: this.profesorIdInput } as Profesor;
      }
      this.materiaService
        .actualizarMateria(this.materia.id, this.materia)
        .subscribe(() => this.cargarMaterias());
      this.resetForm();
    }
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
    // Pregunta de confirmación antes de eliminar
    const confirmado = confirm("¿Estás seguro que querés eliminar esta materia?");
    if (!confirmado) return; // si el usuario presiona 'Cancelar', no hace nada

    this.materiaService.eliminarMateria(id).subscribe({
      next: () => {
        // Si hay un término de búsqueda, recargamos las materias filtradas
        if (this.busquedaNombre.trim()) {
          this.buscarMaterias(); // método que filtra por nombre
        } else {
          this.cargarMaterias(); // si no, recargamos la lista completa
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
    this.editando = { ...m }; // copiamos el objeto para no romper la lista
  }

  guardarEdicion() {
    if (!this.isAdmin() || !this.editando?.id) return;
    this.materiaService.actualizarMateria(this.editando.id, this.editando).subscribe({
      next: () => {
        this.cargarMaterias();
        this.editando = null;
      },
      error: (err) => {
        // Verificamos si vienen mensajes de validación
        if (err.status === 400 && err.error) {
          const mensajes = Object.values(err.error).join('\n');
          alert(mensajes); // muestra los mensajes de validación
        } else {
          alert("Error inesperado al crear materia"); // Para cualquier otro error (ej: servidor caído, error inesperado)
        }
      }
    });
  }

  cancelarEdicion() {
    this.editando = null;
  }

  resetForm() {
    this.materia = {};
    this.profesorIdInput = null;
  }
}
