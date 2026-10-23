import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Estrella here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
// Estrella.java
public class Estrella extends Coleccionable {
    public Estrella() {
        super("estrella.png", 30, 30);
    }

    @Override
    protected void alRecogerse(Jugador jugador) {
        jugador.sumarEstrella();
    }
}
