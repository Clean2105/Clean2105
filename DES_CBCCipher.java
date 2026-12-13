package com.example.BAITHso1;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class DES_CBCCipher {

    public static String encrypt(String text, String key, String iv) throws Exception {
        Key secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "DES");
        IvParameterSpec ivSpec = new IvParameterSpec(iv.getBytes(StandardCharsets.UTF_8));
        
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);
        
        byte[] encryptedText = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
        
        StringBuilder hexString = new StringBuilder();
        for (byte b : encryptedText) {
            hexString.append(String.format("%02X", b));
        }
        return hexString.toString();
    }

    public static void main(String[] args) {
        try {
            String text = "HelloRussian";
            String key = "abcdefgh"; 
            String iv = "12345678";  

            String encryptedText = encrypt(text, key, iv);
            System.out.println("Chuoi da duoc ma hoa: " + encryptedText);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
