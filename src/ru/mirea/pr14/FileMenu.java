package ru.mirea.pr14;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class FileMenu {
    public static void main(String[] args) {
        Path file = Path.of(args.length == 0 ? "notes.txt" : args[0]);
        System.out.println("Файл: " + file.toAbsolutePath());
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                System.out.println("\n1 — создать файл и записать строку");
                System.out.println("2 — вывести содержимое");
                System.out.println("3 — заменить содержимое строкой");
                System.out.println("4 — добавить строку в конец");
                System.out.println("0 — выйти");
                if (!input.hasNextLine()) return;
                String choice = input.nextLine().trim();
                try {
                    switch (choice) {
                        case "0" -> { return; }
                        case "2" -> System.out.print(Files.readString(file));
                        case "1", "3", "4" -> {
                            System.out.print("Введите текст: ");
                            if (!input.hasNextLine()) return;
                            String line = input.nextLine() + System.lineSeparator();
                            switch (choice) {
                                case "1" -> Files.writeString(file, line, StandardOpenOption.CREATE_NEW);
                                case "3" -> Files.writeString(file, line, StandardOpenOption.WRITE,
                                        StandardOpenOption.TRUNCATE_EXISTING);
                                case "4" -> Files.writeString(file, line, StandardOpenOption.APPEND);
                            }
                            System.out.println("Строка записана.");
                        }
                        default -> System.out.println("Введите номер от 0 до 4.");
                    }
                } catch (java.nio.file.FileAlreadyExistsException e) {
                    System.out.println("Файл уже существует. Для замены выберите 3.");
                } catch (java.nio.file.NoSuchFileException e) {
                    System.out.println("Файл или папка не найдены: " + e.getFile());
                } catch (IOException e) {
                    System.out.println("Ошибка работы с файлом: " + e.getMessage());
                }
            }
        }
    }
}
