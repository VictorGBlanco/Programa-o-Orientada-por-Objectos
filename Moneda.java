import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Moneda: Objeto recolectable que incrementa la puntuación y el contador 
 * en la interfaz del jugador que la recoja.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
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
