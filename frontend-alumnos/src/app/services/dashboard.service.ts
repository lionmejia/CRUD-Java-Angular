import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class DashboardService {

    private baseUrl = 'http://localhost:8080'; // tu backend

    constructor(private http: HttpClient) { }

    getAlumnosCount(): Observable<number> {
        return this.http.get<number>(`${this.baseUrl}/alumnos/count`);
    }

    getProfesoresCount(): Observable<number> {
        return this.http.get<number>(`${this.baseUrl}/profesores/count`);
    }

    getMateriasCount(): Observable<number> {
        return this.http.get<number>(`${this.baseUrl}/materias/count`);
    }
}
