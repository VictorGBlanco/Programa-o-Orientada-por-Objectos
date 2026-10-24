import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Puerta here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
// Puerta de salida: solo se abre si el jugador que la toca tiene la llave
public class Puerta extends Actor {

    private boolean abierta = false;

    public Puerta() {
        dibujar();
    }

// Dibuja la puerta con el nuevo sprite de transición
    private void dibujar() {
        GreenfootImage imagen = new GreenfootImage("puerta_castillo.png");
        
        // La escalamos para que tenga un tamaño chulo en el escenario (ej. 75x100 o vuestras medidas)
        imagen.scale(75, 100); 
        
        if (abierta) {
            // Si está abierta, la ponemos a mitad de opacidad para que los jugadores vean que se puede pasar
            imagen.setTransparency(100); 
        } else {
            // Si está cerrada, se ve al 100%
            imagen.setTransparency(255);
        }
        
        setImage(imagen);
    }

    public void act() {
        World mundo = getWorld();
        Jugador jugador = (Jugador) getOneIntersectingObject(Jugador.class);

        // Nadie la toca: borramos el mensaje
        if (jugador == null) {
            mundo.showText("", getX(), getY() - 60);
            return;
        }

        if (jugador.getTieneLlave()) {
            abrir();
        } else {
            mundo.showText("Necesitas la llave", getX(), getY() - 60);
        }
    }

    // Transición real al siguiente nivel
    private void abrir() {
        abierta = true;
        dibujar();
        
        World mundoActual = getWorld();
        
        // Comprobamos en qué nivel estamos para saber a cuál saltar
        if (mundoActual instanceof Nivel1) {
            // Si estamos en el Nivel 1, cargamos el Nivel 2 (El castillo)
            Greenfoot.setWorld(new Nivel2());
        } else {
            // Si ya estamos en el Nivel 2, ¡hemos ganado!
            mundoActual.showText("¡HAS GANADO EL JUEGO!", 400, 300);
            Greenfoot.stop(); // Aquí sí paramos el juego porque es el final
        }
    }
}
