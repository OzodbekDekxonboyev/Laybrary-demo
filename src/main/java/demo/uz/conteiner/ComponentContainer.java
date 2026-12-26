package demo.uz.conteiner;


import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import org.springframework.stereotype.Component;

@Component
public class ComponentContainer {

    private final Scanner scanner = new Scanner(System.in);

    public Scanner getScannerNumber() {
        return scanner;
    }

    public Scanner getScannerTxt() {
        return scanner;
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Kiritish tugadi.");
        }
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Butun son kiriting.");
            }
        }
    }

    public LocalDate readDate(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException e) {
                System.out.println("Sanani yyyy-MM-dd formatida kiriting.");
            }
        }
    }
}
