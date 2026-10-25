import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
// Bola de energía que lanzan los espías para destruir enemigos
public class Proyectil extends Actor {

    private int direccion;      // 1 = derecha, -1 = izquierda
    private int velocidad = 8;

    public Proyectil(int direccion) {
        this.direccion = direccion;

        GreenfootImage imagen = new GreenfootImage(14, 14);
        imagen.setColor(Color.YELLOW);
        imagen.fillOval(0, 0, 14, 14);
        imagen.setColor(Color.ORANGE);
        imagen.drawOval(0, 0, 13, 13);
        setImage(imagen);
    }

    public void act() {
        setLocation(getX() + direccion * velocidad, getY());

        // Si toca un enemigo, le hace daño y desaparece
        Inimigo enemigo = (Inimigo) getOneIntersectingObject(Inimigo.class);
        if (enemigo != null) {
            enemigo.recibirImpacto();
            getWorld().removeObject(this);
            return;
        }

        // Si choca con una plataforma o sale por un lado, desaparece
        if (isTouching(Plataforma.class) || getX() <= 0 || getX() >= getWorld().getWidth() - 1) {
            getWorld().removeObject(this);
        }
    }
}
