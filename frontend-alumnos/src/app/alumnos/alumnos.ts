// Es el archivo principal del componente. Define la clase Alumnos con su lógica en TypeScript.
// Acá se pone variables, métodos y la lógica que maneja el HTML.
import { Component, OnInit } from '@angular/core';
import { HttpClientModule } from '@angular/common/http';
import { NgFor, NgIf, NgClass, DecimalPipe, CommonModule } from '@angular/common';
import { Alumno, AlumnoService } from '../services/alumno.service';
import { AuthService } from '../services/auth.service'; // servicio para obtener rol
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-alumnos',
  templateUrl: './alumnos.html',
  styleUrls: ['./alumnos.css'],
  standalone: true,
  imports: [CommonModule, NgFor, NgClass, NgIf, DecimalPipe, HttpClientModule, FormsModule],
  providers: [AlumnoService]
})
export class Alumnos implements OnInit {
  alumnos: Alumno[] = [];
  isAdmin: boolean = false; // bandera para mostrar botones solo a Admin
  rol: string | null = null;
  // 🔹 Para controlar si mostramos el formulario
  mostrarFormulario = false;
  // 🔹 Controlar formularios
  mostrarEditar = false;

  mostrarBusqueda: boolean = false;

  // Alumno en blanco para el formulario
  nuevoAlumno: Alumno = { legajo: 0, nombre: '', nota1: 0, nota2: 0 };

  isAlumno(): boolean {
    return this.rol === 'ALUMNO';
  }

  constructor(
    private alumnoService: AlumnoService,
    private authService: AuthService
  ) { }

  ngOnInit() {
    this.cargarAlumnos();
    this.isAdmin = this.authService.esAdmin(); // 👈 usamos AuthService
  }

  // 🔹 Cargar lista de alumnos
  cargarAlumnos() {
    this.alumnoService.getAlumnos().subscribe({
      next: (data) => this.alumnos = data,
      error: (err) => console.error('Error al cargar alumnos', err)
    });
  }

  // Buscar alumno por legajo
  legajoBusqueda: number = 0;
  alumnoEncontrado: Alumno | null = null;
  mensajeError: string = "";

  buscarAlumnoPorLegajo() {
    if (!this.legajoBusqueda) {
      this.mensajeError = "Debe ingresar un legajo válido";
      this.alumnoEncontrado = null;
      return;
    }

    this.alumnoService.getAlumnoPorLegajo(this.legajoBusqueda).subscribe({
      next: (alumno) => {
        this.alumnoEncontrado = alumno;
        this.mensajeError = "";
      },
      error: (err) => {
        if (err.status === 404) {
          this.mensajeError = "No se encontró un alumno con ese legajo.";
        } else {
          this.mensajeError = "Error inesperado al buscar alumno.";
        }
        this.alumnoEncontrado = null;
      }
    });
  }

  // cancelar: oculta input y limpia estado
  cancelarBusqueda() {
    this.mostrarBusqueda = false;
    this.legajoBusqueda = 0;
    this.alumnoEncontrado = null;
    this.mensajeError = "";
  }

  // 🔹 Paso 1: preguntar por legajo
  seleccionarAlumnoEditar() {
    // Si el formulario ya está visible, al volver a hacer click lo cerramos
    if (this.mostrarEditar) {
      this.mostrarEditar = false;
      return;
    }

    // Si no está visible, pedimos el legajo
    const legajoStr = prompt("Ingrese el legajo del alumno que desea editar:");
    if (!legajoStr) return;

    const legajo = parseInt(legajoStr, 10);
    const alumno = this.alumnos.find(a => a.legajo === legajo);

    if (alumno) {
      this.nuevoAlumno = { ...alumno };
      this.mostrarEditar = true;
    } else {
      alert("No se encontró un alumno con ese legajo.");
    }
  }


  // 🔹 Paso 2: enviar actualización al backend
  guardarEdicion() {
    console.log("Alumno a editar:", this.nuevoAlumno); // Debug
    this.alumnoService.updateAlumno(this.nuevoAlumno).subscribe({
      next: (alumnoActualizado) => {
        const index = this.alumnos.findIndex(a => a.legajo === alumnoActualizado.legajo);
        if (index !== -1) this.alumnos[index] = alumnoActualizado;
        alert("Alumno actualizado correctamente");
        this.mostrarEditar = false;
      },
      error: (err) => {
        console.error("Error al actualizar alumno", err);
        alert("Error al actualizar el alumno");
      }
    });
  }

  // 🔹 Mostrar/Ocultar formulario
  toggleFormulario() {
    this.mostrarFormulario = !this.mostrarFormulario;
  }

  // 🔹 Guardar nuevo alumno
  agregarAlumno() {
    this.alumnoService.createAlumno(this.nuevoAlumno).subscribe({
      next: (alumnoCreado) => {
        this.alumnos.push(alumnoCreado);
        this.mostrarFormulario = false; // Ocultamos el form de creación una vez que se guarda
        this.nuevoAlumno = { legajo: 0, nombre: '', nota1: 0, nota2: 0 }; // Reseteamos el form pra que quede limpio y listo para una nueva creación
      },
      error: (err) => {
        // Verificamos si vienen mensajes de validación
        if (err.status === 400 && err.error) {
          const mensajes = Object.values(err.error).join('\n');
          alert(mensajes); // muestra los mensajes de validación
        } else if (err.status === 409 && err.error?.error) {
          alert(err.error.error); // mensaje de legajo duplicado
        } else {
          alert("Error inesperado al crear alumno"); // Para cualquier otro error (ej: servidor caído, error inesperado)
        }
      }
    });
  }

  // 🔹 Eliminar alumno
  seleccionarAlumnoEliminar() {
    const legajoStr = prompt("Ingrese el legajo del alumno que desea eliminar:");
    if (!legajoStr) return;

    const legajo = parseInt(legajoStr, 10);
    const alumno = this.alumnos.find(a => a.legajo === legajo);

    if (alumno) {
      const confirmar = confirm(`¿Seguro que desea eliminar al alumno ${alumno.nombre} (Legajo: ${alumno.legajo})?`);
      if (confirmar) {
        this.alumnoService.deleteAlumno(alumno.legajo).subscribe({
          next: () => {
            alert("Alumno eliminado correctamente");
            this.cargarAlumnos();
          },
          error: (err) => console.error("Error al eliminar alumno", err)
        });
      }
    } else {
      alert("No se encontró un alumno con ese legajo.");
    }
  }

}
