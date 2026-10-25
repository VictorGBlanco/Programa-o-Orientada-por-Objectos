import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
// Moneda.java
public class Moneda extends Coleccionable {
    public Moneda() {
        super("moneda.png", 25, 25);
    }

    @Override
    protected void alRecogerse(Jugador jugador) {
        jugador.sumarMoneda();
    }
}
