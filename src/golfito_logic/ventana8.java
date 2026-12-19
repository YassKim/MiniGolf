/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package golfito_logic;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Random;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class ventana8 extends javax.swing.JFrame {
    int partidasGanadas1=0, puntosA=0,puntosB=0,partidasGanadas2=0;
    String jugador1="";
    String jugador2="";
    String ganador="";

    /**
     * Creates new form ventana8
     */
    public ventana8() {
        initComponents();
                
            this.setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Reultados de juego modo: 1vs1");
        
        
           // Agregar un WindowListener a la ventana para detectar cuando se ha abierto
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent evt) {
                ventana5WindowOpened(evt);
            }
        });
    }

  
    void asignarCant(int puntojugador1, String nombre){
        puntosA=puntojugador1;
        jugador1=nombre;
        if(puntojugador1!=0)
        partidasGanadas1=puntojugador1/30;
    }
    
        void asignarCant2(int puntojugador2, String nombre2){
        puntosB=puntojugador2;
        jugador2=nombre2;
        if(puntojugador2!=0)
        partidasGanadas2=puntojugador2/30;
    }
        void ganadorQuien(String ganadorcito){
            ganador=ganadorcito;
        }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel11 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        play1 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        puntos1 = new javax.swing.JLabel();
        puntos2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        play2 = new javax.swing.JLabel();
        volverJugarButton = new javax.swing.JButton();
        inicioVolverButton = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        ganadorLabel = new javax.swing.JLabel();
        resultadoLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 102, 204));
        jLabel11.setText("Jugador1:");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, 40));

        jLabel2.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 102, 255));
        jLabel2.setText("Puntos totales:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, -1, -1));

        play1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        play1.setText("jLabel3");
        getContentPane().add(play1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, -1, -1));

        jLabel12.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 102, 204));
        jLabel12.setText("Jugador2:");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 40, -1, 40));

        puntos1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        puntos1.setText("jLabel5");
        getContentPane().add(puntos1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 150, -1, -1));

        puntos2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        puntos2.setText("jLabel5");
        getContentPane().add(puntos2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 140, -1, -1));

        jLabel4.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 102, 255));
        jLabel4.setText("Puntos totales:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 120, -1, -1));

        play2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        play2.setText("jLabel3");
        getContentPane().add(play2, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 60, -1, -1));

        volverJugarButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/volverJugar.png"))); // NOI18N
        volverJugarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverJugarButtonActionPerformed(evt);
            }
        });
        getContentPane().add(volverJugarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 230, 40));

        inicioVolverButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/inicio.png"))); // NOI18N
        inicioVolverButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inicioVolverButtonActionPerformed(evt);
            }
        });
        getContentPane().add(inicioVolverButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 410, 170, 40));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 255, 0));
        jLabel1.setText("GANADOR: ");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 260, -1, -1));

        ganadorLabel.setFont(new java.awt.Font("SansSerif", 3, 24)); // NOI18N
        ganadorLabel.setForeground(new java.awt.Color(51, 204, 0));
        ganadorLabel.setText("jLabel3");
        getContentPane().add(ganadorLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 300, -1, -1));

        resultadoLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/winH1,3.gif"))); // NOI18N
        getContentPane().add(resultadoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 0, 790, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverJugarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverJugarButtonActionPerformed
        ventana6 vent6 = new ventana6();
        vent6.setVisible(true);
        this.setVisible(false);

    }//GEN-LAST:event_volverJugarButtonActionPerformed

    private void inicioVolverButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inicioVolverButtonActionPerformed
        ventana1 vent1= new ventana1();
        vent1.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_inicioVolverButtonActionPerformed
private void ventana5WindowOpened(java.awt.event.WindowEvent evt) {  //configuramos para que desde el inicio cuando se abre la ventana ya se muestre esto                     
       play1.setText(jugador1);
       puntos1.setText(""+puntosB);
       ganadorLabel.setText(ganador);

       
       play2.setText(jugador2);
       puntos2.setText(""+puntosA);
       ganadorLabel.setText(ganador);
}
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ganadorLabel;
    private javax.swing.JButton inicioVolverButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel play1;
    private javax.swing.JLabel play2;
    private javax.swing.JLabel puntos1;
    private javax.swing.JLabel puntos2;
    private javax.swing.JLabel resultadoLabel;
    private javax.swing.JButton volverJugarButton;
    // End of variables declaration//GEN-END:variables
}
