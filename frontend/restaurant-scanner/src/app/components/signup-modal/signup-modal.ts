import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-signup-modal',
  imports: [FormsModule, CommonModule],
  templateUrl: './signup-modal.html',
  styleUrl: './signup-modal.css',
})
export class SignupModal {

  show = false;
  mobileNumber = '';
  username = '';
  password = '';
  email = '';

  constructor(private http: HttpClient) {}

  open() { this.show = true; }
  close() { this.show = false; }

  signup() {

    const admin = {
      mobileNumber: this.mobileNumber,
      username: this.username,
      password: this.password,
      email: this.email
    };

    // Call backend API
    this.http.post('/api/admin/signup', admin).subscribe({
      next: () => alert('Sign up successful!'),
      error: () => alert('Error during sign up')
    });
    console.log('Signing up with', this.username, this.email, this.mobileNumber);
    this.close();
  }


}
