import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * GameOver: Pantalla de derrota. Se muestra cuando un jugador pierde todas sus 
 * vidas. Permite reiniciar la partida pulsando [ENTER].
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class GameOver extends World {

    public GameOver() {    
        // 1. Creamos el mundo con la misma resolución que tu juego (800x600)
        super(800, 600, 1); 
        
        // 2. Cargamos y aplicamos la imagen de Game Over
        GreenfootImage fondo = new GreenfootImage("game_over.png");
        fondo.scale(getWidth(), getHeight());
        setBackground(fondo);
    }
    
    public void act() {
        // Si pulsan Enter o hacen clic, volvemos a empezar en el Nivel 1
        if (Greenfoot.isKeyDown("enter") || Greenfoot.mouseClicked(null)) {
            Greenfoot.setWorld(new Nivel1());
        }
    }
}