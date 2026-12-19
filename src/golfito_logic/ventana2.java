/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package golfito_logic;

import javax.swing.JOptionPane;


public class ventana2 extends javax.swing.JFrame {

    /**
     * Creates new form ventana2
     */
    public ventana2() {
        initComponents();
        this.setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Nombre del jugador");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jugador1Txt = new javax.swing.JTextField();
        continuaButton = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(null);
        jPanel1.add(jLabel1);
        jLabel1.setBounds(109, 79, 0, 0);

        jugador1Txt.setBackground(new java.awt.Color(102, 255, 102));
        jugador1Txt.setFont(new java.awt.Font("Monospaced", 1, 18)); // NOI18N
        jugador1Txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jugador1TxtActionPerformed(evt);
            }
        });
        jPanel1.add(jugador1Txt);
        jugador1Txt.setBounds(250, 300, 150, 31);

        continuaButton.setBackground(new java.awt.Color(153, 204, 255));
        continuaButton.setForeground(new java.awt.Color(0, 102, 0));
        continuaButton.setText("Iniciar juego");
        continuaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                continuaButtonActionPerformed(evt);
            }
        });
        jPanel1.add(continuaButton);
        continuaButton.setBounds(270, 350, 120, 23);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/jugadorCampania.png"))); // NOI18N
        jPanel1.add(jLabel2);
        jLabel2.setBounds(0, 0, 704, 400);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 705, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 397, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jugador1TxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jugador1TxtActionPerformed
       enter();
    }//GEN-LAST:event_jugador1TxtActionPerformed

    private void continuaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_continuaButtonActionPerformed
  enter();
    }//GEN-LAST:event_continuaButtonActionPerformed
void enter(){
           if(jugador1Txt.getText().length()<1){
           JOptionPane.showMessageDialog(null,"No se ha ingresado el nombre del jugador","Advertencia",JOptionPane.WARNING_MESSAGE);
       }else{
           ventana4 ven4= new ventana4();
         ven4.setVisible(true);
         this.setVisible(false);
         String nombrePlayer1=jugador1Txt.getText();
       
         ven4.nombresJugador(nombrePlayer1);
       }
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton continuaButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jugador1Txt;
    // End of variables declaration//GEN-END:variables
}
