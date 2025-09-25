import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface Alumno {
    id?: number;
    legajo: number;
    nombre: string;
    nota1: number;
    nota2: number;
}

@Injectable({
    providedIn: 'root'
})
export class AlumnoService {
    private apiUrl = 'http://localhost:8080/alumnos';

    constructor(private http: HttpClient) { }

    // 🔹 Cabeceras con JWT
    private getAuthHeaders(): HttpHeaders {
        const token = localStorage.getItem('token') || '';
        return new HttpHeaders({
            'Authorization': `Bearer ${token}`
        });
    }

    // 🔹 Obtener todos los alumnos
    getAlumnos(): Observable<Alumno[]> {
        return this.http.get<Alumno[]>(this.apiUrl, { headers: this.getAuthHeaders() });
    }

    // Obtener alumno por legajo
    getAlumnoPorLegajo(legajo: number): Observable<Alumno> {
        return this.http.get<Alumno>(`${this.apiUrl}/${legajo}`, { headers: this.getAuthHeaders() });
    }

    // 🔹 Eliminar alumno por legajo
    deleteAlumno(legajo: number) {
        return this.http.delete(`${this.apiUrl}/${legajo}`, { headers: this.getAuthHeaders() });
    }

    // 🔹 Editar alumno
    updateAlumno(alumno: Alumno) {
        if (!alumno.legajo) throw new Error("El alumno debe tener un legajo para actualizar");
        return this.http.put<Alumno>(
            `${this.apiUrl}/${alumno.legajo}`,
            {
                nombre: alumno.nombre,
                nota1: alumno.nota1,
                nota2: alumno.nota2
            },
            { headers: this.getAuthHeaders() }
        );
    }

    // 🔹 Crear alumno
    createAlumno(alumno: Alumno): Observable<Alumno> {
        return this.http.post<Alumno>(
            this.apiUrl,
            alumno,
            { headers: this.getAuthHeaders() }
        );
    }
}
