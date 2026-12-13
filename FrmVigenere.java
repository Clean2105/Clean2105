/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.example.BAITHso1;
import javax.swing.JOptionPane;
/**
 *
 * @author AD-PC
 */
public class FrmVigenere extends javax.swing.JFrame {
    int vig [][];
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmVigenere.class.getName());

    public FrmVigenere() {
        initComponents();
        vig = new int [26][26];
        for (int i=0; i<26; i++)
            for(int j=0; j<26; j++)
                vig [i][j] = (i+j)%26;
        // Tạo 1 ma trận size 26x26 chứa với 26x26 số.
    }

    // Phương thức Mã hóa Vigenere dùng ma trận vig[][]
    private String maHoaVigenere(String vanBan, String khoa) {
        StringBuilder banMa = new StringBuilder();
        khoa = khoa.toUpperCase().replaceAll("[^A-Z]", ""); // Chỉ giữ lại chữ cái trong khóa
        if (khoa.isEmpty()) return vanBan;

        int keyIndex = 0;
        for (int i = 0; i < vanBan.length(); i++) {
            char c = vanBan.charAt(i);
            if (Character.isLetter(c)) {
                int k = khoa.charAt(keyIndex % khoa.length()) - 'A';
                if (Character.isUpperCase(c)) {
                    int p = c - 'A';
                    banMa.append((char) (vig[p][k] + 'A'));
                } else {
                    int p = c - 'a';
                    banMa.append((char) (vig[p][k] + 'a'));
                }
                keyIndex++; // Chỉ tăng vị trí khóa khi gặp ký tự chữ cái
            } else {
                banMa.append(c); // Giữ nguyên khoảng trắng, số, dấu câu
            }
        }
        return banMa.toString();
    }
    
    // Phương thức Giải mã Vigenere dùng ma trận vig[][]
    private String giaiMaVigenere(String banMa, String khoa) {
        StringBuilder vanBan = new StringBuilder();
        khoa = khoa.toUpperCase().replaceAll("[^A-Z]", "");
        if (khoa.isEmpty()) return banMa;

        int keyIndex = 0;
        for (int i = 0; i < banMa.length(); i++) {
            char c = banMa.charAt(i);
            if (Character.isLetter(c)) {
                int k = khoa.charAt(keyIndex % khoa.length()) - 'A';
                int cipherVal = Character.toUpperCase(c) - 'A';
                
                // Tra hàng k trong ma trận vig để tìm cột có giá trị bằng cipherVal
                int plainVal = 0;
                for (int j = 0; j < 26; j++) {
                    if (vig[k][j] == cipherVal) {
                        plainVal = j;
                        break;
                    }
                }
                
                if (Character.isUpperCase(c)) {
                    vanBan.append((char) (plainVal + 'A'));
                } else {
                    vanBan.append((char) (plainVal + 'a'));
                }
                keyIndex++;
            } else {
                vanBan.append(c);
            }
        }
        return vanBan.toString();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextPane3 = new javax.swing.JTextPane();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Chương trình mã hóa Vigenere");

        jLabel2.setText("Văn Bản:");

        jScrollPane1.setViewportView(jTextPane1);

        jLabel3.setText("Khóa:");

        jScrollPane2.setViewportView(jTextPane2);

        jLabel4.setText("Bản mã:");

        jScrollPane3.setViewportView(jTextPane3);

        jButton1.setText("Mã Hóa");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Giải mã");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(83, 83, 83)
                                .addComponent(jButton2))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 263, Short.MAX_VALUE)
                                .addComponent(jScrollPane2)
                                .addComponent(jScrollPane3)))))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String vanBan = jTextPane1.getText();
        String khoa = jTextPane2.getText().trim();
        
        if (khoa.replaceAll("[^a-zA-Z]", "").isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập khóa chứa ít nhất 1 chữ cái (A-Z)!", "Lỗi nhập khóa", JOptionPane.WARNING_MESSAGE);
            jTextPane2.requestFocus();
            return;
        }
        
        String ketQua = maHoaVigenere(vanBan, khoa);
        jTextPane3.setText(ketQua);
    }//GEN-LAST:event_jButton1ActionPerformed
    
    // Sự kiện nút Giải mã
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String banMa = jTextPane3.getText();
        String khoa = jTextPane2.getText().trim();
        
        if (khoa.replaceAll("[^a-zA-Z]", "").isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập khóa chứa ít nhất 1 chữ cái (A-Z)!", "Lỗi nhập khóa", JOptionPane.WARNING_MESSAGE);
            jTextPane2.requestFocus();
            return;
        }
        
        String ketQua = giaiMaVigenere(banMa, khoa);
        jTextPane1.setText(ketQua);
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
        java.awt.EventQueue.invokeLater(() -> new FrmVigenere().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane2;
    private javax.swing.JTextPane jTextPane3;
    // End of variables declaration//GEN-END:variables
}
