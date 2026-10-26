import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Llave: Objeto único y necesario para activar la Puerta de salida del Nivel 1.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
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
