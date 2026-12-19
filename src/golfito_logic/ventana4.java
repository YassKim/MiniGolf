
package golfito_logic;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.JOptionPane;
import javax.swing.Timer;


public class ventana4 extends javax.swing.JFrame {
    int golpe=0, aux=0,div, cont=0,puntos1=0,puntosTotales1=0,puntos2=0,puntosTotales2=0, inicial=0, random=0;
    int x=0,xB=0,ancho=100, distancia=0, hoyoD;
    int y=0, yB=0,alto=100;
    int nuevaX;
    boolean winner=false, visto=true, visto2=true,inicio=false;
    String nPlayer1,nPlayer2;
    int randomNum;
    
    public ventana4() {
         
        initComponents();
    
        this.setLocationRelativeTo(null);
        setResizable(false);
        setTitle("Modo: Campaña");
        
        
           // Agregamos un WindowListener a la ventana para detectar cuando se ha abierto
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent evt) {
                ventana4WindowOpened(evt);
            }
        });
        
        
       
        System.out.println("Bandera en x: "+banderaLabel.getX());
    }
    void nombresJugador(String player1){
        nPlayer1=player1;
   
    }
private void ventana4WindowOpened(java.awt.event.WindowEvent evt) {                              
    Random rand = new Random();
    int randomNum = rand.nextInt((950 - 220) + 1) + 220;
    playerLabel.setText(nPlayer1);
    puntosLabel.setText(""+puntos1);//cambiar esto
    System.out.println("Random: "+randomNum);
    banderaLabel.setLocation(randomNum, banderaLabel.getY());
    hoyoLabel.setLocation(randomNum+100, hoyoLabel.getY());
    
    // Animar la banderaLabel
    Timer timer = new Timer(1, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int x = banderaLabel.getX();
            int newX = randomNum;
          
            banderaLabel.setLocation(newX, banderaLabel.getY());
            hoyoLabel.setLocation(newX+100, hoyoLabel.getY());
            if (banderaLabel.getX() == randomNum) {
    ((Timer)e.getSource()).stop();
}
        }
    });
    timer.start();
    System.out.println("posicion: "+banderaLabel.getX());

}

void cambioPosicion(){//aquí se mueve la bandera y el hoyo según un random y la pelota vuelve al punto de inicio
    golpeTxt.setText("");
    pelotaLabel.setLocation(200, pelotaLabel.getY());
    System.out.println("pelota "+pelotaLabel.getX());
    pelotaLabel.setVisible(true);
    Random rand = new Random();
    int randomNum = rand.nextInt((950 - 220) + 1) + 220;
    playerLabel.setText(nPlayer1);
    puntosLabel.setText(""+puntos1);
    System.out.println("Random: "+randomNum);
    banderaLabel.setLocation(randomNum, banderaLabel.getY());
    hoyoLabel.setLocation(randomNum+100, hoyoLabel.getY());
    
    // Movemos nuestra banderaLabel con random
    Timer timer = new Timer(1, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int x = banderaLabel.getX();
            int newX = randomNum;
          
            banderaLabel.setLocation(newX, banderaLabel.getY());
            hoyoLabel.setLocation(newX+100, hoyoLabel.getY());
            if (banderaLabel.getX() == randomNum) {
    ((Timer)e.getSource()).stop();
}
        }
    });
    timer.start();
    System.out.println("posicion: "+banderaLabel.getX());
}

void enter(){
     System.out.println("Ha ingresado");
     moverPelota();
}

void moverPelota(){
      // Animamos la pelotita para que se mueva con un timer
      winner=false;
      golpe=Integer.parseInt(golpeTxt.getText())*17;
      distancia=(golpe+200)-(hoyoLabel.getX());
    System.out.println("mover");
    Timer timer2 = new Timer(10, new ActionListener() {
        int inicioX2 = 1;
        @Override
        public void actionPerformed(ActionEvent e) {
            int x2 = pelotaLabel.getX();
            System.out.println("x2 "+x2);
            int newX2 = x2 + inicioX2;
            System.out.println("new x "+newX2);
            if ((newX2 < 0 || newX2 > jLabel2.getWidth())&&visto2) {//aguí es para cuando la pelota se salga de la ventana simula como si se fue fuera de los limites
                System.out.println("SE PASOOOOOOO<<<<<<<: "+pelotaLabel.getX());
             visto2=false;
               ventana4 vent4=new ventana4();
               ventana7 vent7= new ventana7(vent4, true);
               vent7.setLocationRelativeTo(null);
               vent7.setVisible(true);
               
            }
            //HACER PRUEBAS SI LA ADECUADA DISTANCIA ESTÁ ENTRE EL INTERVALO (-38,38)
            pelotaLabel.setLocation( newX2, pelotaLabel.getY());
            if(distancia<38&&distancia>-38){//doble if porque el primero es para ver pues al inicio si el golpe elegido es el correcto o casi en un intervalo de (-10,10)y ya cheque la pelota espere hasta llegar al hoyo sino no
            if (pelotaLabel.getX() == golpe+200) {
                pelotaLabel.setVisible(false); // Ocultar la pelotaLabel si es así, pues llegó a la meta, yeii!! xd llamada de ganador
                System.out.println("winner");
                winner=true;
                JOptionPane.showMessageDialog(null, "\n     WIN!!!", "Jugador: "+nPlayer1, JOptionPane.INFORMATION_MESSAGE);
                winnerOrLoser();
                puntos1=puntos1+30;
               puntosLabel.setText(""+puntos1);
               cambioPosicion();
               
            ((Timer)e.getSource()).stop();}}
            else{
                if (pelotaLabel.getX() == golpe+200) {
                    ((Timer)e.getSource()).stop();//agregar menú de perdedor
                    System.out.println("loser");
                    winner=true;
                    JOptionPane.showMessageDialog(null, "\n     LOSER!!! \n\n  Hazlo mejor", "Jugador: "+nPlayer1, JOptionPane.WARNING_MESSAGE);
                    winnerOrLoser();
                    cambioPosicion();
                }
            }
            System.out.println("distancia: "+distancia);
        }   
    });
    timer2.start();//empieza a correr

}

void winnerOrLoser(){
    if(cont==3){
    // Creamos un Timer con retraso de 2 seg para que después de las 3 partidas ya se muestren los resultados
Timer timer = new Timer(2000, new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        // Aquí abres la ventana que quieres mostrar después del retraso
        ventana5 vent5= new ventana5();
           vent5.asignarCant(puntos1,nPlayer1);
           vent5.setVisible(true);
       
    }
});
timer.setRepeats(false); // EstableceMOS que el Timer solo se ejecute una vez
timer.start(); // Iniciamos el Timer
    this.setVisible(false);
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pelotaLabel = new javax.swing.JLabel();
        golpeTxt = new javax.swing.JTextField();
        jugadorLabel = new javax.swing.JLabel();
        playerLabel = new javax.swing.JLabel();
        hoyoLabel = new javax.swing.JLabel();
        banderaLabel = new javax.swing.JLabel();
        puntosLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Century Gothic", 3, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("GOLPE :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 640, -1, -1));

        pelotaLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/pelotaGolf1.png"))); // NOI18N
        jPanel1.add(pelotaLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 580, 30, 30));

        golpeTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                golpeTxtActionPerformed(evt);
            }
        });
        golpeTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                golpeTxtKeyTyped(evt);
            }
        });
        jPanel1.add(golpeTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 640, 80, -1));

        jugadorLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imaplayer1.png"))); // NOI18N
        jPanel1.add(jugadorLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 410, 180, 210));

        playerLabel.setFont(new java.awt.Font("Monospaced", 1, 24)); // NOI18N
        jPanel1.add(playerLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 50, 170, 40));

        hoyoLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hoyo.png"))); // NOI18N
        jPanel1.add(hoyoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 590, -1, -1));

        banderaLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/banderaGolf.png"))); // NOI18N
        jPanel1.add(banderaLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 410, 170, 250));

        puntosLabel.setFont(new java.awt.Font("Monospaced", 1, 24)); // NOI18N
        jPanel1.add(puntosLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 50, 170, 40));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/medida.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 560, -1, 150));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("60 ");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1220, 540, 80, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondoJuego.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1360, 710));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void golpeTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_golpeTxtActionPerformed
       
        enter();//para que si ya sea que haya elegido presionar enter o darle en el boton igual terminen llegando a la misma llamada de funciones
        cont++;
  
    }//GEN-LAST:event_golpeTxtActionPerformed

    private void golpeTxtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_golpeTxtKeyTyped
       //para validar solo números, no letras
       char validar=evt.getKeyChar();
       if(Character.isLetter(validar)){
           getToolkit().beep();
           evt.consume();
           
           JOptionPane.showMessageDialog(null, " Solo se permiten números", "Jugador: "+nPlayer1, JOptionPane.ERROR_MESSAGE);
       }
        
    }//GEN-LAST:event_golpeTxtKeyTyped



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel banderaLabel;
    private javax.swing.JTextField golpeTxt;
    private javax.swing.JLabel hoyoLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel jugadorLabel;
    private javax.swing.JLabel pelotaLabel;
    private javax.swing.JLabel playerLabel;
    private javax.swing.JLabel puntosLabel;
    // End of variables declaration//GEN-END:variables
}
