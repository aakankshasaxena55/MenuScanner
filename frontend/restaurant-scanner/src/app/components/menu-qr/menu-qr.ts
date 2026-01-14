import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-menu-qr',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './menu-qr.html',
  styleUrl: './menu-qr.css',
})
export class MenuQRComponent {
  qrUrl: string = 'http://localhost:8080/api/qrcode/menu';
}
