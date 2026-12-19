
package golfito_logic;

import javax.swing.JOptionPane;

public class ventana1 extends javax.swing.JFrame {

    /**
     * Creates new form ventana1
     */
    public ventana1() {
        initComponents();
        this.setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Modo de juego");
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        juegoVS = new javax.swing.JButton();
        juegoCampania = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        juegoVS.setText("1 Vs 1");
        juegoVS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                juegoVSActionPerformed(evt);
            }
        });
        jPanel1.add(juegoVS, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 240, -1, -1));

        juegoCampania.setText("Campaña");
        juegoCampania.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                juegoCampaniaActionPerformed(evt);
            }
        });
        jPanel1.add(juegoCampania, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 360, -1, -1));

        jLabel2.setBackground(new java.awt.Color(0, 0, 204));
        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 36)); // NOI18N
        jLabel2.setText("MODO DE JUEGO");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondo, selccicon.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 430));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 665, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void juegoVSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_juegoVSActionPerformed
         ventana6 ven3= new ventana6();
         ven3.setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_juegoVSActionPerformed

    private void juegoCampaniaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_juegoCampaniaActionPerformed
         ventana2 ven2= new ventana2();
         ven2.setVisible(true);
         this.setVisible(false);
    }//GEN-LAST:event_juegoCampaniaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton juegoCampania;
    private javax.swing.JButton juegoVS;
    // End of variables declaration//GEN-END:variables
}
