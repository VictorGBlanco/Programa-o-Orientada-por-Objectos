import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * PantallaInicio: Mundo inicial del juego. Muestra el título y espera a que los 
 * jugadores pulsen [ENTER] para leer las instrucciones.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class PantallaInicio extends World {

    public PantallaInicio() {    
        //Creamos el mundo con la misma resolución que tu juego (ej. 800x600 o el que uséis)
        super(800, 600, 1); 
        
        //Cargamos la imagen de la pantalla de inicio
        GreenfootImage fondo = new GreenfootImage("pantalla_inicio.png");
        
        //Esto fuerza a la imagen a adaptarse a los 800x600 píxeles por si acaso
        fondo.scale(getWidth(), getHeight());
        
        //La ponemos de fondo
        setBackground(fondo);
    }
    
    public void act() {
        // Si el usuario pulsa Enter o hace clic con el ratón, se inicia el nivel 1
        if (Greenfoot.isKeyDown("enter") || Greenfoot.mouseClicked(null)) {
                Greenfoot.setWorld(new Instrucciones());
        }
    }
}