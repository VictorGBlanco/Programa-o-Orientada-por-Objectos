import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Estrella: Objeto de victoria final ubicado estratégicamente en el Nivel 2. 
 * Tocarla desencadena el final del juego.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Estrella.java
public class Estrella extends Coleccionable {
    public Estrella() {
        super("estrella.png", 30, 30);
    }

    @Override
    protected void alRecogerse(Jugador jugador) {
        jugador.sumarEstrella();

        // En el Nivel 2 la estrella es la meta: ganamos la partida
        if (getWorld() instanceof Nivel2) {
            Greenfoot.setWorld(new Victoria());
        }
    }
}
