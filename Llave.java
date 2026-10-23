import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Llave here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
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
