import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Zig: Espía Azul (Jugador 1). Se controla mediante las teclas A, D (moverse), 
 * W (saltar) y S (lanzar piedra para aturdir).
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Primer espía: se mueve con A, D y salta con W
public class Zig extends Jugador {
    public Zig() {
        super("a", "d", "w","s", Color.BLUE);
        setImage("azul_57x70.png"); //imagen del personaje azul
    }
}
