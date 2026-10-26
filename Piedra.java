import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Piedra: Objeto arrojadizo lanzado por los jugadores. Al impactar contra un 
 * fantasma, lo vuelve semitransparente e inofensivo durante 3 segundos.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Objeto que lanzan los espías para aturdir a los enemigos (no los mata)
public class Piedra extends Actor {

    private int direccion;                    // 1 = derecha, -1 = izquierda
    private double velocidadVertical = -6;    // empieza subiendo

    public Piedra(int direccion) {
        this.direccion = direccion;

        GreenfootImage imagen = new GreenfootImage(14, 14);
        imagen.setColor(Color.GRAY);
        imagen.fillOval(0, 0, 14, 14);
        imagen.setColor(Color.DARK_GRAY);
        imagen.drawOval(0, 0, 13, 13);
        setImage(imagen);
    }

    public void act() {
        // La gravedad va curvando el lanzamiento
        velocidadVertical = velocidadVertical + 0.4;
        setLocation(getX() + direccion * 6, getY() + (int) velocidadVertical);

        // Si toca un enemigo, lo aturde y desaparece
        Inimigo enemigo = (Inimigo) getOneIntersectingObject(Inimigo.class);
        if (enemigo != null) {
            enemigo.aturdir();
            getWorld().removeObject(this);
            return;
        }

        // Si choca con una plataforma o sale de la pantalla, desaparece
        if (isTouching(Plataforma.class) || getX() <= 0 || getX() >= getWorld().getWidth() - 1
                || getY() >= getWorld().getHeight() - 1) {
            getWorld().removeObject(this);
        }
    }
}
