// src/app/services/auth.service.ts
import { Injectable } from '@angular/core';

@Injectable({
    providedIn: 'root'
})
export class AuthService {

    constructor() { }

    // 🔹 Obtener rol del usuario desde el token guardado en localStorage
    usuarioRol(): string {
        const token = localStorage.getItem('token'); // suponiendo que guardas el JWT
        if (!token) return '';

        try {
            const payload = JSON.parse(atob(token.split('.')[1]));
            return payload.rol || ''; // 🔹 usamos "rol" en lugar de "role"
        } catch (e) {
            console.error('Error al decodificar token', e);
            return '';
        }
    }

    // 🔹 Verificar si el usuario es Admin
    esAdmin(): boolean {
        return this.usuarioRol() === 'ADMIN';
    }

    // 🔹 Opcional: verificar si está logueado
    estaLogueado(): boolean {
        return !!localStorage.getItem('token');
    }
}
