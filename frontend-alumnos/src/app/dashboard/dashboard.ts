import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DashboardService } from '../services/dashboard.service';
import { AuthService } from '../services/auth.service';
import { catchError, of } from 'rxjs';

interface Card {
  title: string;
  number: number;
  desc: string;
  icon: string;
  show: boolean; // Mostrar según rol
}

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './dashboard.html',
  styleUrls: ['./dashboard.css']
})
export class Dashboard implements OnInit {

  cards: Card[] = [];
  rol: string = '';

  constructor(
    private dashboardService: DashboardService,
    private authService: AuthService
  ) { }

  ngOnInit(): void {
    // 🔹 Obtener rol del usuario desde AuthService
    this.rol = this.authService.usuarioRol();

    // 🔹 Inicializar tarjetas según rol
    this.cards = [
      {
        title: 'Alumnos',
        number: 0,
        desc: 'Alumnos registrados',
        icon: '👤',
        show: this.rol === 'ADMIN' || this.rol === 'ALUMNO'
      },
      {
        title: 'Profesores',
        number: 0,
        desc: 'Profesores activos',
        icon: '👨‍🏫',
        show: this.rol === 'ADMIN' || this.rol === 'ALUMNO'
      },
      {
        title: 'Materias',
        number: 0,
        desc: 'Materias disponibles',
        icon: '📚',
        show: this.rol === 'ADMIN' || this.rol === 'ALUMNO'
      }
    ];

    this.loadData();
  }

  loadData() {
    // 🔹 Alumnos
    if (this.cards.find(c => c.title.includes('Alumnos'))?.show) {
      this.dashboardService.getAlumnosCount()
        .pipe(catchError(err => {
          console.error('Error al cargar alumnos', err);
          return of(0);
        }))
        .subscribe(count => {
          const card = this.cards.find(c => c.title.includes('Alumnos'));
          if (card) card.number = count;
        });
    }

    // 🔹 Profesores
    if (this.cards.find(c => c.title.includes('Profesores'))?.show) {
      this.dashboardService.getProfesoresCount()
        .pipe(catchError(err => of(0)))
        .subscribe(count => {
          const card = this.cards.find(c => c.title.includes('Profesores'));
          if (card) card.number = count;
        });
    }

    // 🔹 Materias
    if (this.cards.find(c => c.title.includes('Materias'))?.show) {
      this.dashboardService.getMateriasCount()
        .pipe(catchError(err => of(0)))
        .subscribe(count => {
          const card = this.cards.find(c => c.title.includes('Materias'));
          if (card) card.number = count;
        });
    }
  }
}
