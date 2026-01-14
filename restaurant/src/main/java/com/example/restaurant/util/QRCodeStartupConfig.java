package com.example.restaurant.util;

import com.google.zxing.WriterException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileOutputStream;
import java.io.IOException;

@Configuration
public class QRCodeStartupConfig {

    @Bean
    public CommandLineRunner generateMenuQRCode() {
        return args -> {
            try {
                // URL that Angular frontend handles
                String menuUrl = "http://localhost:4200/menu";
                byte[] qrImage = QRCodeGenerator.generateQRCodeImage(menuUrl, 300, 300);

                // Save PNG file locally
                try (FileOutputStream fos = new FileOutputStream("menu_qr.png")) {
                    fos.write(qrImage);
                }

                System.out.println("✅ QR Code generated: menu_qr.png");
            } catch (WriterException | IOException e) {
                e.printStackTrace();
            }
        };
    }

}
