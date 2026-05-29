package com.example;

import java.util.Scanner;

public class Util {
    private static final Scanner S = new Scanner(System.in);

    public static int lInt() {
        try {
            return S.nextInt();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler INTEGER: " + e.getMessage());
        }
    }
}
