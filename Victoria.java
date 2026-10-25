import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
public class Victoria extends World {

    public Victoria() {    
        // Creamos el mundo del mismo tamaño que vuestros niveles (ej: 800x600 o el vuestro)
        super(800, 600, 1); 
        
        // Cargamos la pantalla de victoria
        GreenfootImage fondo = new GreenfootImage("victoria_final.png");
        fondo.scale(getWidth(), getHeight());
        setBackground(fondo);
    }

    public void act() {
        // Si el jugador pulsa la 'R', reiniciamos el juego llevándolo al Nivel 1 (o la pantalla de inicio)
        if (Greenfoot.isKeyDown("enter")) {
            // Reemplaza 'Nivel1' por el nombre de vuestra clase del primer nivel
            Greenfoot.setWorld(new PantallaInicio()); 
        }
    }
}
