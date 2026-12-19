
package golfito_logic;


public class Jugador {
    private String nombre;
    private int puntos;
    private String modoJuego;

    public Jugador() {
    }

    public Jugador(String nombre, int puntos, String modoJuego) {
        this.nombre = nombre;
        this.puntos = puntos;
        this.modoJuego = modoJuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public String getModoJuego() {
        return modoJuego;
    }

    public void setModoJuego(String modoJuego) {
        this.modoJuego = modoJuego;
    }

    

    
    
    
}
