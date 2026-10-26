import greenfoot.*;

/**
 * RayoBoss: Láser oscuro de energía disparado por el Boss Final. Ocupa gran 
 * parte del mapa y desaparece tras unos instantes.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class RayoBoss extends Actor {
    
    private int tiempoVida = 30; // Lo que dura el láser en pantalla (medio segundo)

    public RayoBoss() {
        // Dibuja un láser morado muy largo y fino
        GreenfootImage img = new GreenfootImage(800, 15);
        img.setColor(new Color(128, 0, 128));
        img.fill();
        
        // Le añadimos un núcleo negro para que parezca energía concentrada
        img.setColor(Color.BLACK);
        img.fillRect(0, 3, 800, 9);
        
        setImage(img);
    }

    public void act() {
        // Desaparece solo tras unos pocos frames
        tiempoVida--;
        if (tiempoVida <= 0) {
            getWorld().removeObject(this);
        }
    }
}