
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


public class ventana5 extends javax.swing.JFrame {

    int partidasGanadas=0, puntosA=0;
    String jugador="";
    public ventana5() {
        initComponents();
        
            this.setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Reultados de juego modo: Campaña");
        
        
           // Agregar un WindowListener a la ventana para detectar cuando se ha abierto
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent evt) {
                ventana5WindowOpened(evt);
            }
        });
        
        
    }

    void asignarCant(int puntos, String nombre){
        puntosA=puntos;
        jugador=nombre;
        if(puntos!=0)
        partidasGanadas=puntos/30;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu1 = new javax.swing.JMenu();
        jPanel1 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jugadorLabel = new javax.swing.JLabel();
        winLabel = new javax.swing.JLabel();
        puntosTLabel = new javax.swing.JLabel();
        volverJugarButton = new javax.swing.JButton();
        inicioVolverButton = new javax.swing.JButton();
        resultadoLabel = new javax.swing.JLabel();

        jMenu1.setText("jMenu1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 102, 204));
        jLabel11.setText("Jugador:");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 40, -1, 40));

        jLabel1.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 255));
        jLabel1.setText("Partidas ganadas:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 80, -1, -1));

        jLabel2.setFont(new java.awt.Font("Poor Richard", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 102, 255));
        jLabel2.setText("Puntos totales:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 120, -1, -1));

        jugadorLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        jugadorLabel.setText("jLabel3");
        jPanel1.add(jugadorLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 60, -1, -1));

        winLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        winLabel.setText("jLabel4");
        jPanel1.add(winLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 100, -1, -1));

        puntosTLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        puntosTLabel.setText("jLabel5");
        jPanel1.add(puntosTLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 140, -1, -1));

        volverJugarButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/volverJugar.png"))); // NOI18N
        volverJugarButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                volverJugarButtonActionPerformed(evt);
            }
        });
        jPanel1.add(volverJugarButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 230, 40));

        inicioVolverButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/inicio.png"))); // NOI18N
        inicioVolverButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inicioVolverButtonActionPerformed(evt);
            }
        });
        jPanel1.add(inicioVolverButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 410, 170, 40));

        resultadoLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/winH1,3.gif"))); // NOI18N
        jPanel1.add(resultadoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 0, 790, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 487, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void volverJugarButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_volverJugarButtonActionPerformed
       ventana2 vent2 = new ventana2();
       vent2.setVisible(true);
       this.setVisible(false);
       
    }//GEN-LAST:event_volverJugarButtonActionPerformed

    private void inicioVolverButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inicioVolverButtonActionPerformed
       ventana1 vent1= new ventana1();
       vent1.setVisible(true);
       this.setVisible(false);
    }//GEN-LAST:event_inicioVolverButtonActionPerformed

private void ventana5WindowOpened(java.awt.event.WindowEvent evt) {  //configuramos para que desde el inicio cuando se abre la ventana ya se muestre esto                     
        jugadorLabel.setText(jugador);
       puntosTLabel.setText(""+puntosA);
       winLabel.setText(""+partidasGanadas);
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton inicioVolverButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel jugadorLabel;
    private javax.swing.JLabel puntosTLabel;
    private javax.swing.JLabel resultadoLabel;
    private javax.swing.JButton volverJugarButton;
    private javax.swing.JLabel winLabel;
    // End of variables declaration//GEN-END:variables
}
