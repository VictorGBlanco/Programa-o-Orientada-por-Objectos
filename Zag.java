import greenfoot.*;

/**
 * Zag: Espía Rojo (Jugador 2). Se controla mediante las Flechas de Dirección 
 * Izquierda/Derecha (moverse), Arriba (saltar) y Abajo (lanzar piedra para aturdir).
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Segundo espía: se mueve con las flechas y salta con la flecha arriba
public class Zag extends Jugador {
    public Zag() {
        super("left", "right", "up","down", Color.RED);
        setImage("rojo_50x70.png"); //imagem del presonaje rojo
    }
}
