package com.java.Strings;

import java.util.Scanner;

public class Palendrome {
    public boolean isPalendrome(String str) {
        for (int i = 0; i < str.length() / 2; i++) {
            int n = str.length();
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                return false;
            }

        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.next();
        Palendrome p = new Palendrome();
        System.out.println(p.isPalendrome(str));

    }
}
