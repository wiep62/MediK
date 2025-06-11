package com.example.springexample;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

            // Укажите путь к вашему PDF-файлу
            String pdfFilePath = "pdf.pdf";
            // Укажите путь, куда сохранить текстовый файл
            String txtFilePath = "file.txt";

            try {
                // Загружаем PDF-документ
                PDDocument document = PDDocument.load(new File(pdfFilePath));
                // Используем PDFTextStripper для извлечения текста
                PDFTextStripper pdfStripper = new PDFTextStripper();
                String text = pdfStripper.getText(document);
                // Сохраняем текст в файл
                java.nio.file.Files.write(java.nio.file.Paths.get(txtFilePath), text.getBytes());
                // Закрываем документ
                document.close();
                System.out.println("Текст успешно извлечен и сохранен в " + txtFilePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
}