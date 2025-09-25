import { Routes } from '@angular/router';
import { AdminTemplate } from './admin-template/admin-template';
import { Login } from './login/login';
import { Materias } from './materias/materias';
import { Cursos } from './cursos/cursos';
import { Profesores } from './profesores/profesores';
import { Dashboard } from './dashboard/dashboard';
import { Alumnos } from './alumnos/alumnos';
import { AuthGuard } from './guards/auth-guard';
import { AuthorizationGuard } from './guards/authorization.guard';

export const routes: Routes = [
    { path: '', component: Login },
    { path: 'login', component: Login },
    {
        path: 'admin',
        component: AdminTemplate, // Padre de las rutas
        canActivate: [AuthGuard], // 👈 solo checkea login acá
        children: [
            { path: 'materias', component: Materias, canActivate: [AuthorizationGuard], data: { roles: ['ADMIN', 'ALUMNO'] } },
            { path: 'cursos', component: Cursos, canActivate: [AuthorizationGuard], data: { roles: ['ADMIN', 'ALUMNO'] } },
            { path: 'profesores', component: Profesores, canActivate: [AuthorizationGuard], data: { roles: ['ADMIN', 'ALUMNO'] } },
            { path: 'dashboard', component: Dashboard, canActivate: [AuthorizationGuard], data: { roles: ['ADMIN', 'ALUMNO'] } },
            { path: 'alumnos', component: Alumnos, canActivate: [AuthorizationGuard], data: { roles: ['ADMIN', 'ALUMNO'] } },
        ]
    },
    {
        path: '**', // Esto quiere decir que cualquier path que no este incluido.
        redirectTo: '', // Redirige al path inicial
    },
];
