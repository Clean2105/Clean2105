/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.BAITHso1;

/**
 *
 * @author AD-PC
 */
public class thuattoanCaesar {

    public static StringBuffer encrypt(String text, int s) {
        StringBuffer result = new StringBuffer();
        
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            
            if (Character.isUpperCase(currentChar)) {
                char ch = (char) (((int) currentChar + s - 65) % 26 + 65);
                result.append(ch);
            } else if (Character.isLowerCase(currentChar)) {
                char ch = (char) (((int) currentChar + s - 97) % 26 + 97);
                result.append(ch);
            } else {
                result.append(currentChar);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        String text = "ILEARNRUSSIAN";
        int s = 3;
        System.out.println("Text : " + text);
        System.out.println("Shift : " + s);
        System.out.println("Cipher : " + encrypt(text, s));
    }
}
