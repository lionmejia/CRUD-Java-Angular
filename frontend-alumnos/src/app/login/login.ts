import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { HttpClient, HttpClientModule, HttpErrorResponse } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, HttpClientModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})

export class Login {
  loginForm: FormGroup;
  loginError: string = '';

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private router: Router
  ) {
    // Definimos el formulario reactivo
    this.loginForm = this.fb.group({
      username: ['', [Validators.required]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });

  }

  // Método que se ejecuta al enviar el formulario
  onSubmit(): void {
    if (this.loginForm.invalid) return;

    const credentials = this.loginForm.value;

    this.http.post<any>('http://localhost:8080/login', credentials)
      .subscribe({
        next: (response) => {
          // Guardamos token y rol en localStorage
          localStorage.setItem('token', response.token);
          localStorage.setItem('rol', response.rol);

          // 🔹 Redirigir directamente al dashboard después de login
          this.router.navigate(['/admin/dashboard']);
        },
        error: (error: HttpErrorResponse) => {
          this.loginError = error.status === 401
            ? 'Usuario o contraseña incorrectos'
            : 'Error al conectar con el servidor';
        }
      });
  }
}
