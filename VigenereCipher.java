/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.BAITHso1;

/**
 *
 * @author AD-PC
 */
public class VigenereCipher {
    static String generatedKey(String text, String keyword){
        int textLength = text.length();
        for(int i = 0; ; i++){
            if(textLength == i)
               i = 0;
            if (keyword.length() == textLength)
                break;
            keyword += (keyword.charAt(i));
        }
        return keyword;
    }
    
    static String encryptedText(String text, String keyword){
        String ciphertext = "";
        for (int i = 0; i < text.length(); i++){
            int x = (text.charAt(i) + keyword.charAt(i)) % 26;
            x += 'A';
            ciphertext += (char)(x);
        }
        return ciphertext;
    }
    
    static String decryptedText(String ciphertext, String keyword){
        String originalText = "";
        for(int i = 0; i < ciphertext.length() && i < keyword.length(); i++){
            int x = (ciphertext.charAt(i) - keyword.charAt(i) + 26) % 26;
            x += 'A';
            originalText += (char)(x);
        }
        return originalText;
    }
    
    public static void main(String[] args){
        String message = "I learn Rusian";
        String keyword = "Good";
        
        String text = message.toUpperCase();
        String key = message.toUpperCase();
        
        String generatedKey = generatedKey(text, key);
        String encryptedText = encryptedText(text, generatedKey);
        
        System.out.println("The Encrypted text: " + encryptedText);
        System.out.println("The Original/ Decrypted text: " + decryptedText(encryptedText, generatedKey));
    }
}
