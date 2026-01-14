import { Component, signal } from '@angular/core';
import { LoginModal } from './components/login-modal/login-modal';
import { SignupModal } from './components/signup-modal/signup-modal';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    LoginModal,
    SignupModal,
    CommonModule,
    FormsModule
  ],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('restaurant-scanner');
}
