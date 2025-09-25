import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, Router, RouterStateSnapshot, UrlTree } from '@angular/router';

@Injectable({
    providedIn: 'root'
})
export class AuthorizationGuard implements CanActivate {

    constructor(private router: Router) { }

    canActivate(
        route: ActivatedRouteSnapshot,
        state: RouterStateSnapshot
    ): boolean | UrlTree {

        // 1. Recuperamos el rol del usuario desde el localStorage
        const rol = localStorage.getItem('rol');

        // 2. Leemos los roles requeridos que vienen en la ruta
        const requiredRoles = route.data['roles'] as string[];

        // 3. Validamos
        if (rol && requiredRoles.includes(rol)) {
            return true; // acceso permitido
        }

        // Si no cumple, lo redirigimos al login
        return this.router.createUrlTree(['/login']);
    }
}
