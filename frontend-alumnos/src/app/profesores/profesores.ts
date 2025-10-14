import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Profesor } from '../model/profesor.model';
import { ProfesorService } from '../services/profesor.service';

@Component({
  selector: 'app-profesores',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profesores.html',
  styleUrls: ['./profesores.css']
})
export class Profesores implements OnInit {
  profesores: Profesor[] = [];        // Lista de profesores
  profesor: Partial<Profesor> = {};
  nuevoProfesor: Profesor = { nombre: '', apellido: '', email: '' }; // Formulario de alta
  editando: Partial<Profesor> | null = null;
  profesorBuscado: Partial<Profesor> | null = null;
  editandoProfesorId: number | null = null;       // para edición

  enBusqueda: boolean = false;        // Flag para saber si estamos mostrando búsqueda
  mensajeError: string | null = null;
  busquedaApellido: string = '';

  constructor(private profesorService: ProfesorService) { }

  // 🔹 Guardamos el rol actual (ADMIN o ALUMNO)
  rol: string | null = null;

  ngOnInit(): void {
    this.cargarProfesores();
    this.rol = localStorage.getItem("rol"); // suponiendo que guardaste el rol en el login
  }

  // 🔹 Verificar permisos
  isAdmin(): boolean {
    return this.rol === 'ADMIN';
  }

  isAlumno(): boolean {
    return this.rol === 'ALUMNO';
  }

  // 🔹 Cargar todos
  cargarProfesores() {
    this.profesorService.getProfesores().subscribe({
      next: (data) => (this.profesores = data),
      error: (err) => console.error('Error al cargar profesores', err)
    });
  }

  // 🔹 Crear nuevo
  agregarProfesor() {
    if (!this.isAdmin()) return;

    this.profesorService.crearProfesor(this.nuevoProfesor).subscribe({
      next: () => {
        this.cargarProfesores();
        this.nuevoProfesor = { nombre: '', apellido: '', email: '' };
      },
      error: (err) => {
        // Verificamos si vienen mensajes de validación
        if (err.status === 400 && err.error) {
          const mensajes = Object.values(err.error).join('\n');
          alert(mensajes); // muestra los mensajes de validación
        } else {
          alert("Error inesperado al crear alumno"); // Para cualquier otro error (ej: servidor caído, error inesperado)
        }
      }
    });
  }

  // 🔹 Eliminar
  eliminarProfesor(id: number) {
    if (!this.isAdmin()) return;

    if (confirm('¿Seguro que quieres eliminar este profesor?')) {
      this.profesorService.eliminarProfesor(id).subscribe({
        next: () => {
          if (this.enBusqueda) {
            this.cancelarBusqueda(); // Si estoy en búsqueda y lo elimino, vuelvo a la lista
          } else {
            this.cargarProfesores();
          }
        },
        error: (err) => console.error('Error al eliminar profesor', err)
      });
    }
  }

  // 🔹 Poner en modo edición
  editarProfesor(profesor: Profesor) {
    if (!this.isAdmin()) return;

    this.editando = { ...profesor }; // clonamos para no pisar datos hasta guardar
  }

  // 🔹 Guardar cambios de edición
  guardarEdicion() {
    if (!this.isAdmin() || !this.editando?.id) return;

    // Validamos que todos los campos obligatorios estén definidos
    const { id, nombre, apellido, email } = this.editando;
    if (!nombre || !apellido || !email) {
      alert("Todos los campos son obligatorios para guardar la edición.");
      return;
    }

    // Creamos un objeto Profesor completo
    const profesorCompleto: Profesor = { id, nombre, apellido, email };

    this.profesorService.actualizarProfesor(id, profesorCompleto).subscribe({
      next: () => {
        if (this.enBusqueda) {
          this.profesorBuscado = { ...profesorCompleto }; // actualizo solo el buscado
        } else {
          this.cargarProfesores(); // recargo lista completa
        }
        this.editando = null; // salimos del modo edición
      },
      error: (err) => {
        // Verificamos si vienen mensajes de validación
        if (err.status === 400 && err.error) {
          const mensajes = Object.values(err.error).join('\n');
          alert(mensajes); // muestra los mensajes de validación
        } else {
          alert("Error inesperado al actualizar profesor"); // mensaje genérico
        }
      }
    });
  }


  // 🔹 Cancelar edición
  cancelarEdicion() {
    this.editando = null;
  }

  // // 🔹 Buscar profesor por id
  // buscarProfesorPorId() {
  //   if (this.idBusqueda == null || this.idBusqueda <= 0) {
  //     this.mensajeError = "Debes ingresar un número de ID válido.";
  //     this.profesorBuscado = null;
  //     return; // salimos sin llamar al backend
  //   }

  //   this.enBusqueda = true;
  //   this.profesorService.getProfesor(this.idBusqueda).subscribe({
  //     next: (data) => {
  //       this.profesorBuscado = data;
  //       this.mensajeError = null;   // limpiar error si lo encontró
  //     },
  //     error: (err) => {
  //       if (err.status === 404) {
  //         this.mensajeError = "No se encontró el profesor con id " + this.idBusqueda;
  //       } else {
  //         this.mensajeError = "Error inesperado al buscar profesor.";
  //       }
  //       this.profesorBuscado = null;
  //     }
  //   });
  // }

  // Método para buscar profesores por apeliido
  buscarProfesor() {
    const apellido = this.busquedaApellido.trim();

    if (!apellido) {
      alert("Por favor, ingrese un apellido para buscar la materia.");
      return;
    }

    this.profesorService.buscarPorApellido(apellido).subscribe({
      next: (data) => {
        if (data.length === 0) {
          alert(`No se encontró el profesor con el apellido "${apellido}".`);
        } else {
          this.profesores = data;
        }
      },
      error: (err) => {
        console.error(err);
        alert("Ocurrió un error al buscar el profesor.");
      }
    });
  }

  // 🔹 Cancelar búsqueda y volver a la lista completa
  cancelarBusqueda() {
    this.profesorBuscado = null;
    this.enBusqueda = false;
    this.editando = null;
    this.mensajeError = null;
    this.cargarProfesores();
  }

  resetForm() {
    this.nuevoProfesor = { nombre: '', apellido: '', email: '' };
  }
}
