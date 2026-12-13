package com.example.BAITHso1;

import java.util.Arrays;

public class RailFenceCipher {

    public static String encryptMessage(String plaintext, int rails) {
        if (rails <= 1 || plaintext.isEmpty()) return plaintext;
        char[][] railMatrix = new char[rails][plaintext.length()];
        for (int i = 0; i < rails; i++) {
            Arrays.fill(railMatrix[i], '\n');
        }
        boolean dirDown = false;
        int row = 0, col = 0;

        for (int i = 0; i < plaintext.length(); i++) {
            if (row == 0 || row == rails - 1) {
                dirDown = !dirDown;
            }
            railMatrix[row][col++] = plaintext.charAt(i);
            
            if (dirDown) {
                row++;
            } else {
                row--;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < plaintext.length(); j++) {
                if (railMatrix[i][j] != '\n') {
                    result.append(railMatrix[i][j]); 
                }
            }
        }
        return result.toString(); 
    }

    public static String decryptMessage(String cipher, int rails) {
        if (rails <= 1 || cipher.isEmpty()) return cipher;

        char[][] railMatrix = new char[rails][cipher.length()];
        for (int i = 0; i < rails; i++) {
            Arrays.fill(railMatrix[i], '\n');
        }

        boolean dirDown = true;
        int row = 0, col = 0;
        for (int i = 0; i < cipher.length(); i++) {
            if (row == 0) dirDown = true;
            if (row == rails - 1) dirDown = false;

            railMatrix[row][col++] = '*';

            if (dirDown) row++;
            else row--;
        }
        int index = 0;
        for (int i = 0; i < rails; i++) {
            for (int j = 0; j < cipher.length(); j++) {
                if (railMatrix[i][j] == '*' && index < cipher.length()) {
                    railMatrix[i][j] = cipher.charAt(index++);
                }
            }
        }

        StringBuilder result = new StringBuilder();
        row = 0;
        col = 0;
        for (int i = 0; i < cipher.length(); i++) {
            if (row == 0) dirDown = true;
            if (row == rails - 1) dirDown = false;

            if (railMatrix[row][col] != '*') {
                result.append(railMatrix[row][col++]);
            }

            if (dirDown) row++;
            else row--;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("The Encrypted Messages: ");
        System.out.println(encryptMessage("Hello Russia", 4));
        System.out.println("\nThe Decrypted Messages: ");
        System.out.println(decryptMessage("HloRiasles", 4));
    }
}
