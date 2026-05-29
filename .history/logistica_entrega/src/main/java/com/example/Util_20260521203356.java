package com.example;

import java.util.Scanner;

public class Util {
    private static final Scanner S = new Scanner(System.in);

    public static void lInt() {
        try {
            return S.nextInt();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
