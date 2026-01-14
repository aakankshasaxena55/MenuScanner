package com.example.restaurant.controller;

import com.example.restaurant.util.QRCodeGenerator;
import com.google.zxing.WriterException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.IOException;

public class QRCodeController {

    @GetMapping(value = "/menu/{id}", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getMenuQRCode(@PathVariable Long id) throws WriterException, IOException {
        // Example: QR code contains menu URL
        String menuUrl = "http://localhost:4200/menu/" + id;
        byte[] qrImage = QRCodeGenerator.generateQRCodeImage(menuUrl, 250, 250);
        return ResponseEntity.ok(qrImage);
    }

    @GetMapping(value = "/menu", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getAllMenuQRCode() throws WriterException, IOException {
        // URL that Angular frontend will handle
        String menuUrl = "http://localhost:4200/menu";
        byte[] qrImage = QRCodeGenerator.generateQRCodeImage(menuUrl, 300, 300);
        return ResponseEntity.ok(qrImage);
    }


}
