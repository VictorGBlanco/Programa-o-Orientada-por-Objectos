import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Coleccionable (Abstracta): Clase base para todos los objetos estáticos 
 * que los jugadores pueden recoger del mapa al interactuar con ellos.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Clase base de todo lo que se puede recoger (monedas, llaves, estrellas...)
public abstract class Coleccionable extends Actor {

    // Recibe el nombre de la imagen y el tamaño al que se escala
    public Coleccionable(String nombreImagen, int ancho, int alto) {
        GreenfootImage imagen = new GreenfootImage(nombreImagen);
        imagen.scale(ancho, alto);   
        setImage(imagen);
    }
    
    // Se ejecuta una vez por frame
    public void act() {
        Jugador jugador = (Jugador) getOneIntersectingObject(Jugador.class);
        if (jugador != null) {
            alRecogerse(jugador);          // cada tipo hace lo suyo
            getWorld().removeObject(this); // y desaparece del mundo
        }
    }

    // Cada hijo decide qué efecto tiene sobre el jugador que lo recoge
    protected abstract void alRecogerse(Jugador jugador);
}
