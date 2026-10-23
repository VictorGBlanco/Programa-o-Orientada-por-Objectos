import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Moneda here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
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
