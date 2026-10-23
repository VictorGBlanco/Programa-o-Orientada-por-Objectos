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

    // Dibuja la puerta: marrón si está cerrada, verde si está abierta
    private void dibujar() {
        GreenfootImage imagen = new GreenfootImage(50, 80);
        if (abierta) {
            imagen.setColor(new Color(40, 160, 60));
        } else {
            imagen.setColor(new Color(120, 70, 20));
        }
        imagen.fill();
        imagen.setColor(Color.BLACK);
        imagen.drawRect(0, 0, 49, 79);      // borde
        if (!abierta) {
            imagen.setColor(Color.YELLOW);
            imagen.fillOval(36, 38, 8, 8);  // pomo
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

    // De momento termina el juego; luego aquí se pasará al Nivel2
    private void abrir() {
        abierta = true;
        dibujar();
        getWorld().showText("¡Nivel completado!", 400, 300);
        Greenfoot.stop();
        // Cuando exista Nivel2: Greenfoot.setWorld(new Nivel2());
    }
}
