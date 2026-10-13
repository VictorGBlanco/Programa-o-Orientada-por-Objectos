import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version (a version number or a date)
 */
public class Plataforma extends Actor {

    // Constructor: se llama al crear la plataforma y le da su tamaño
    public Plataforma(int ancho, int alto) {
        GreenfootImage imagen = new GreenfootImage(ancho, alto);
        imagen.setColor(Color.DARK_GRAY);
        imagen.fill();   // rellena todo el rectángulo de gris
        setImage(imagen);
    }
}
