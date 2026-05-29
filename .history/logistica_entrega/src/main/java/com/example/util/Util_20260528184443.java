package com.example.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Util {
    private static final Scanner S = new Scanner(System.in);

    public static LocalDateTime lLocalDT(String message) {
        try {
            System.out.println(message);
            System.out.print("➤ ");

            String data = S.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            
            LocalDateTime localDateTime = LocalDateTime.parse(data, formatter);

            return localDateTime;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static int lInt(String message) {
        try {
            System.out.println(message);
            System.out.print("➤ ");

            int num = S.nextInt();

            next();

            return num;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    
    }

    public static double lDouble(String message) {
        try {
            System.out.println(message);
            System.out.print("➤ ");

            double num = S.nextDouble();

            next();

            return num;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        
    }

    public static String lString(String message) {
        try {
            System.out.println(message);
            System.out.print("➤ ");

            String string = S.nextLine();

            return string;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
        
    }

    public static void cls(int quantityLines) {
        if (quantityLines <= 0) {
            return;
        }

        for (int i = 0; i <= quantityLines; i++) {
            System.out.println();
        }
    }

    public static void cls() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public static void next() {
        S.nextLine();
    }
}
