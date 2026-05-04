package com.starter.solana.html;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HtmlSaver {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            System.out.println("Wklej kod HTML i nacinij Enter. Aby zakoczy, wpisz 'koniec' i nacinij Enter.");

            String line;
            while (true) {
                StringBuilder htmlBuilder = new StringBuilder();
                while ((line = reader.readLine()) != null) {
                    if (line.equalsIgnoreCase("koniec")) {
                        System.out.println("Program zakoczony.");
                        return;
                    }
                    htmlBuilder.append(line).append("\n");
                    if (reader.ready()) {
                        continue;
                    }
                    break;
                }

                String html = htmlBuilder.toString();

                Path resourcesPath = Paths.get("src", "main", "resources", "html-scraped", "top-traders");

                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
                String fileName = "html_" + timestamp + ".html";

                Path filePath = resourcesPath.resolve(fileName);

                Files.writeString(filePath, html, StandardCharsets.UTF_8);

                System.out.println("Kod HTML zosta zapisany w pliku: " + filePath);
                System.out.println("Wklej kolejny kod HTML i nacinij Enter. Aby zakoczy, wpisz 'koniec' i nacinij Enter.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}