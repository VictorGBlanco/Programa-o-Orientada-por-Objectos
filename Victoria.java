import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Victoria: Pantalla de celebración. Se activa cuando los jugadores tocan la 
 * Estrella en el Nivel 2, confirmando que han sobrevivido y completado el juego.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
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
