import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Profesor } from '../model/profesor.model';

// export interface Profesor {
//     id?: number;
//     nombre?: string;
//     apellido?: string;
//     email?: string;
// }

@Injectable({
    providedIn: 'root'
})
export class ProfesorService {
    private apiUrl = 'http://localhost:8080/profesores';

    constructor(private http: HttpClient) { }

    getProfesores(): Observable<Profesor[]> {
        return this.http.get<Profesor[]>(this.apiUrl);
    }

    getProfesor(id: number): Observable<Profesor> {
        return this.http.get<Profesor>(`${this.apiUrl}/${id}`);
    }

    // Buscar profesores por apellido (usando PathVariable)
    buscarPorApellido(apellido: string): Observable<Profesor[]> {
        return this.http.get<Profesor[]>(`${this.apiUrl}/apellido/${apellido}`);
    }

    crearProfesor(profesor: Profesor): Observable<Profesor> {
        return this.http.post<Profesor>(this.apiUrl, profesor);
    }

    actualizarProfesor(id: number, profesor: Profesor): Observable<Profesor> {
        return this.http.put<Profesor>(`${this.apiUrl}/${id}`, profesor);
    }

    eliminarProfesor(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}
