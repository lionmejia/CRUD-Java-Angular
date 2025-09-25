// AuthGuard es una clase especial que se usa para proteger rutas en tu aplicación.

import { Injectable } from '@angular/core';
import { CanActivate, Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(private router: Router) { }

  // Busca si hay un token en localStorage.
  // Si lo encuentra → deja entrar.
  // Si no lo encuentra → te manda a /login.
  canActivate(): boolean {
    const token = localStorage.getItem('token'); // verificamos si hay token

    if (token) {
      return true; // ✅ deja entrar
    } else {
      this.router.navigate(['/login']); // 🔄 redirige al login
      return false; // ❌ bloquea el acceso
    }
  }
}
