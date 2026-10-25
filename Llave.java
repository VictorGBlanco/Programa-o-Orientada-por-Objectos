import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
// Llave.java
public class Llave extends Coleccionable {
    public Llave() {
        super("llave.png", 20, 36);   // mantiene la proporción de la imagen
    }

    @Override
    protected void alRecogerse(Jugador jugador) {
        jugador.recogerLlave();
    }
}
