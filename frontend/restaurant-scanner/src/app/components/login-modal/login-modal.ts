import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-login-modal',
  imports: [FormsModule, CommonModule],
  templateUrl: './login-modal.html',
  styleUrl: './login-modal.css',
})
export class LoginModal {

  show = false;
  username = '';
  password = '';
  errorMessage = '';

  constructor(private http: HttpClient) {}

  open() { this.show = true; }
  close() { this.show = false; }

  login() {
    // Call backend API
        this.http.post('/api/admin/login', { username: this.username, password: this.password })
      .subscribe({
        next: () => alert('Login successful!'),
        error: () => this.errorMessage = 'Invalid credentials'
      });
    console.log('Logging in with', this.username, this.password);
    this.close();
  }

}
