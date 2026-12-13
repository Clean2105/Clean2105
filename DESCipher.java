/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.BAITHso1;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
public class DESCipher {
    public static String encrypt(String text, String key) throws Exception{
        Key secretKey = new SecretKeySpec(key.getBytes(), "DES");
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedText = cipher.doFinal(text.getBytes());
        
        StringBuilder hexString = new StringBuilder();
        for (byte b : encryptedText){
            hexString.append(String.format("%02X", b));
        }
        return hexString.toString();
    }
    
    public static void main(String[] args){
        try{
            String text = "HelloRussian";
            String key = "abcdefgh";
            
            String encryptedText = encrypt(text, key);
            System.out.println("Chuoi da duoc ma hoa: " + encryptedText);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
