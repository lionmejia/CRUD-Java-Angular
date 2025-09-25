import { Component } from '@angular/core';
import { RouterModule, RouterOutlet } from '@angular/router';
import { Router } from '@angular/router'
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-template',
  imports: [CommonModule, RouterOutlet, RouterModule],
  templateUrl: './admin-template.html',
  styleUrls: ['./admin-template.css'] // corregí de styleUrl a styleUrls
})
export class AdminTemplate {
  menuColapsado = true;

  // Atributo para guardar el rol del usuario
  rol: string | null = null; // → almacena el rol del usuario que se guardó en localStorage al loguear.

  constructor(private router: Router) {
    // Al inicializar el componente, recuperamos el rol del localStorage
    this.rol = localStorage.getItem('rol');
  }

  toggleMenu() {
    this.menuColapsado = !this.menuColapsado;
  }

  // Métodos de ayuda para chequear roles, ayuda para usar en el HTML con *ngIf.
  isAdmin(): boolean {
    return this.rol === 'ADMIN';
  }

  isAlumno(): boolean {
    return this.rol === 'ALUMNO';
  }

  logout(): void {
    localStorage.removeItem('token'); // borra el token
    localStorage.removeItem('rol');   // borra también el rol
    this.router.navigate(['/login']); // redirige al login
  }
}
