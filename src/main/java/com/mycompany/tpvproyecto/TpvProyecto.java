/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tpvproyecto;

/**
 *
 * @author 010515
 */
public class TpvProyecto {

    public static void main(String[] args) {
        // --- AÑADIR ESTAS 4 LÍNEAS ---
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(TpvProyecto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        // --- FIN DEL CÓDIGO AÑADIDO --- Mejoras visuales botones y scrolls una tonteria
        NewJFrame jf = new NewJFrame();
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}
