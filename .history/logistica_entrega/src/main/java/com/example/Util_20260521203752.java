package com.example;

import java.util.Scanner;

public class Util {
    private static final Scanner S = new Scanner(System.in);

    public static int lInt() {
        int num = S.nextInt();

        next();

        return num;
    }

    public static double lDouble() {
        double num = S.nextDouble();

        next();

        return num;
    }

    public static int lString() {
        int num = S.nextInt();

        next();

        return num;
    }

    public static void next() {
        S.nextLine();
    }
}
