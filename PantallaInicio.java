import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class PantallaInicio extends World {

    public PantallaInicio() {    
        // 1. Creamos el mundo con la misma resolución que tu juego (ej. 800x600 o el que uséis)
        super(800, 600, 1); 
        
        // 2. Cargamos la imagen de la pantalla de inicio
        GreenfootImage fondo = new GreenfootImage("pantalla_inicio.png");
        
        // Opcional: Esto fuerza a la imagen a adaptarse a los 800x600 píxeles por si acaso
        fondo.scale(getWidth(), getHeight());
        
        // 3. La ponemos de fondo
        setBackground(fondo);
    }
    
    public void act() {
        // Si el usuario pulsa Enter o hace clic con el ratón, se inicia el nivel 1
        if (Greenfoot.isKeyDown("enter") || Greenfoot.mouseClicked(null)) {
            Greenfoot.setWorld(new Nivel1());
        }
    }
}