import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Zag here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import greenfoot.*;

// Segundo espía: se mueve con las flechas y salta con la flecha arriba
public class Zag extends Jugador {
    public Zag() {
        super("left", "right", "up", Color.RED);
        setImage("rojo_50x70.png"); //imagem del presonaje rojo
    }
}
