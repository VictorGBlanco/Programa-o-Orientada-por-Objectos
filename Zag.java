import greenfoot.*;

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
// Segundo espía: se mueve con las flechas y salta con la flecha arriba
public class Zag extends Jugador {
    public Zag() {
        super("left", "right", "up","down", Color.RED);
        setImage("rojo_50x70.png"); //imagem del presonaje rojo
    }
}
