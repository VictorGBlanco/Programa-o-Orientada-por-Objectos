import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Coleccionable here.
 * 
 * @author Víctor González, Pau Altemir y Tania Vieira 
 * @version 
 */
// Clase base de todo lo que se puede recoger (monedas, llaves, estrellas...)
public abstract class Coleccionable extends Actor {

    // Recibe el nombre de la imagen y el tamaño al que se escala
    public Coleccionable(String nombreImagen, int ancho, int alto) {
        GreenfootImage imagen = new GreenfootImage(nombreImagen);
        imagen.scale(ancho, alto);   // las imágenes originales son enormes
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
