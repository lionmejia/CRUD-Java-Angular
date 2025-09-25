import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';


export interface Profesor {
    id: number;
    nombre: string;
    apellido: string;
    email: string;
}

export interface Materia {
    id: number;
    nombre: string;
    curso?: any;   // luego definimos la interfaz de Curso
    profesor?: Profesor;
}

@Injectable({
    providedIn: 'root'
})
export class MateriaService {

    private apiUrl = 'http://localhost:8080/materias'; // URL del backend

    constructor(private http: HttpClient) { }

    // Obtener todas las materias
    getMaterias(): Observable<Materia[]> {
        return this.http.get<Materia[]>(this.apiUrl);
    }

    // Obtener una materia por ID
    getMateriaById(id: number): Observable<Materia> {
        return this.http.get<Materia>(`${this.apiUrl}/${id}`);
    }

    // Buscar materias por nombre (usando PathVariable)
    buscarMaterias(nombre: string): Observable<Materia[]> {
        return this.http.get<Materia[]>(`${this.apiUrl}/nombre/${nombre}`);
    }

    // Crear nueva materia
    crearMateria(materia: Partial<Materia>): Observable<Materia> {
        return this.http.post<Materia>(this.apiUrl, materia);
    }

    // Actualizar materia
    actualizarMateria(id: number, materia: Partial<Materia>): Observable<Materia> {
        return this.http.put<Materia>(`${this.apiUrl}/${id}`, materia);
    }

    // Eliminar materia
    eliminarMateria(id: number): Observable<void> {
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }
}