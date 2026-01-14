import { Component } from '@angular/core';
import { ZXingScannerModule  } from '@zxing/ngx-scanner';
import { BarcodeFormat } from '@zxing/library';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-qr-scanner',
  standalone: true,
  imports: [
    CommonModule,
    ZXingScannerModule ],
  templateUrl: './qr-scanner.html',
  styleUrl: './qr-scanner.css',
})
export class QrScannerComponent {

  show = false;

  open() { this.show = true; }
  close() { this.show = false; }

  BarcodeFormat = BarcodeFormat;  

  scannedResult: string | null = null;

  onCodeResult(resultString: string) {
    this.scannedResult = resultString;
    console.log('Scanned QR Code:', resultString);

    // Example: If QR contains a menu URL, redirect
    if (resultString.startsWith('http')) {
      window.location.href = resultString;
    }
    console.log('Scanned QR:', resultString);
    alert('QR Code scanned: ' + resultString);
    this.close();

  }

}
