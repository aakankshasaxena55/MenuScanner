import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MenuItem, MenuService } from '../../services/menu';
import { Router } from '@angular/router';
import { ZXingScannerModule } from '@zxing/ngx-scanner';

@Component({
  selector: 'app-menu',
  standalone: true,
  imports: [ CommonModule, MatIconModule, ZXingScannerModule  ],
  templateUrl: './menu.html',
  styleUrl: './menu.css',
})
export class MenuComponent {

  constructor(private menuService: MenuService, private router: Router) {}

  scannerEnabled = false;
scannedItem: MenuItem | null = null;

scanQrCode() {
  this.scannerEnabled = true;
  console.log("Scan QR button clicked");
}

onQrCodeResult(result: any) {
  const value = typeof result === 'string' ? result : result?.text;
  console.log("Scanned QR:", value);
  this.menuService.getMenuItemByQr(result).subscribe({
    next: (item: MenuItem | null) => {
      this.scannedItem = item;
      this.scannerEnabled = false;
    },
    error: (err: any) => {
      console.error("Item not found", err);
      this.scannerEnabled = false;
    }
  });

  // Navigate directly to detail page
  this.router.navigate(['/menu/item', result]);
}
}
