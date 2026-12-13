/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.example.BAITHso1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

public class FrmDES extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDES.class.getName());

    private static final String DIR = "G:\\MALWARE1\\BAITHso1\\";
    private static final String PLAIN_FILE   = DIR + "Des.txt";
    private static final String CIPHER_FILE  = DIR + "EnDes.txt";
    private static final String DECRYPT_FILE = DIR + "DeDes.txt";

    private boolean cipherHidden = false;
    
    public FrmDES() {
        initComponents();
        setLocationRelativeTo(null);
        bindEvents();
    }
    
    private void bindEvents() {
        jButton1.addActionListener(this::btnmahoaActionPerformed);   
        jButton2.addActionListener(this::btnhienthiActionPerformed); 
        jButton3.addActionListener(this::btnghifileActionPerformed); 
        jButton4.addActionListener(this::btngiaimaActionPerformed);  
        jButton5.addActionListener(this::btnallshowActionPerformed); 
    }
    
    private static void doCopy (InputStream is, OutputStream os) throws IOException{
        byte[] bytes = new byte[64];
        int numBytes;
        while ((numBytes = is.read(bytes)) != -1){
            os.write(bytes, 0, numBytes);
        }
        os.flush();
        os.close();
        is.close();
    }
    
    public static void encrypt(String key, InputStream is, OutputStream os) throws Throwable {
        encryptOrDecrypt(key, Cipher.ENCRYPT_MODE, is, os);
    }

    public static void decrypt(String key, InputStream is, OutputStream os) throws Throwable {
        encryptOrDecrypt(key, Cipher.DECRYPT_MODE, is, os);
    }
   
    public static void encryptOrDecrypt(String key, int mode, InputStream is, OutputStream os) throws Throwable {
        DESKeySpec dks = new DESKeySpec(key.getBytes(StandardCharsets.UTF_8));
        SecretKeyFactory skf = SecretKeyFactory.getInstance("DES");
        SecretKey desKey = skf.generateSecret(dks);
        Cipher cipher = Cipher.getInstance("DES");

        if (mode == Cipher.ENCRYPT_MODE) {
            cipher.init(Cipher.ENCRYPT_MODE, desKey);
            CipherInputStream cis = new CipherInputStream(is, cipher);
            doCopy(cis, os);
        } else if (mode == Cipher.DECRYPT_MODE) {
            cipher.init(Cipher.DECRYPT_MODE, desKey);
            CipherOutputStream cos = new CipherOutputStream(os, cipher);
            doCopy(is, cos);
        }
    }
    private static byte[] readBytes(String path) throws IOException {
        return Files.readAllBytes(Paths.get(path));
    }

    private void writePlainFile() throws IOException {
        Files.createDirectories(Paths.get(DIR));
        Files.write(Paths.get(PLAIN_FILE),
                jTextArea1.getText().getBytes(StandardCharsets.UTF_8));
    }
    private boolean checkKey(String key) {
        if (key.getBytes(StandardCharsets.UTF_8).length < 8) {
            JOptionPane.showMessageDialog(this, "Key phải có ít nhất 8 ký tự!");
            return false;
        }
        return true;
    }
    private void setCipherHidden(boolean hidden) {
        cipherHidden = hidden;
        jButton2.setText(hidden ? "Show" : "Hide");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Mật mã DES");

        jLabel2.setText("Input Key:");

        jScrollPane1.setViewportView(jTextPane1);

        jButton1.setText("Encrypt");

        jButton2.setText("Hide");

        jButton3.setText("Write");

        jLabel3.setText("PlainText:");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        jLabel4.setText("CipherText:");

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane3.setViewportView(jTextArea2);

        jButton4.setText("Decrypt");

        jButton5.setText("All Show");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(224, 224, 224)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 65, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(70, 70, 70)
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                                .addComponent(jButton3)
                                .addGap(15, 15, 15))
                            .addComponent(jScrollPane2)
                            .addComponent(jScrollPane3)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jButton4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton5)
                                .addGap(67, 67, 67)))))
                .addContainerGap(60, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(54, 54, 54)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4)
                    .addComponent(jButton5))
                .addContainerGap(36, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnghifileActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            writePlainFile();
            JOptionPane.showMessageDialog(this, "Đã ghi file!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi ghi file: " + ex.getMessage());
        }
    }
    
    private void btnmahoaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String key = jTextPane1.getText().trim();
            if (!checkKey(key)) return;
            if (jTextArea1.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Hãy nhập PlainText trước!");
                return;
            }

            writePlainFile();
            encrypt(key, new FileInputStream(PLAIN_FILE), new FileOutputStream(CIPHER_FILE));

            setCipherHidden(false);
            jTextArea2.setText(Base64.getEncoder().encodeToString(readBytes(CIPHER_FILE)));
            JOptionPane.showMessageDialog(this, "Đã mã hóa văn bản!");
        } catch (Throwable e) {
            JOptionPane.showMessageDialog(this, "Lỗi mã hóa: " + e.getMessage());
        }
    }
    
    private void btnhienthiActionPerformed(java.awt.event.ActionEvent evt) {
        if (!cipherHidden) {
            jTextArea2.setText("");
            setCipherHidden(true);
        } else {
            try {
                jTextArea2.setText(Base64.getEncoder().encodeToString(readBytes(CIPHER_FILE)));
                setCipherHidden(false);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Lỗi đọc file (hãy Encrypt trước): " + ex.getMessage());
            }
        }
    }
    
    private void btngiaimaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String key = jTextPane1.getText().trim();
            if (!checkKey(key)) return;

            decrypt(key, new FileInputStream(CIPHER_FILE), new FileOutputStream(DECRYPT_FILE));

            jTextArea1.setText(new String(readBytes(DECRYPT_FILE), StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(this, "Đã giải mã thành công!");
        } catch (Throwable ex) {
            JOptionPane.showMessageDialog(this, "Lỗi giải mã (sai key hoặc chưa Encrypt?): " + ex.getMessage());
        }
    }
    
    private void btnallshowActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            jTextArea1.setText(new String(readBytes(PLAIN_FILE), StandardCharsets.UTF_8));
            jTextArea2.setText(Base64.getEncoder().encodeToString(readBytes(CIPHER_FILE)));
            setCipherHidden(false);
            JOptionPane.showMessageDialog(this, "Đã hiển thị toàn bộ dữ liệu!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi đọc file: " + ex.getMessage());
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new FrmDES().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextPane jTextPane1;
    // End of variables declaration//GEN-END:variables
}
