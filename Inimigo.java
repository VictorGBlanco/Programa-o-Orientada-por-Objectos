import greenfoot.*;  

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
public class Inimigo extends Entidade {
    protected int velocidad = 2;
    private int limitePatrulla = 150;
    private int xInicial;
    
    public Inimigo() {
        vidas = 2; // Usamos la variable heredada del padre
    }

    public void act() {
        patrullar();
        atacarJugador();
    }

    @Override
    public void addedToWorld(World mundo) {
        xInicial = getX();
    }

    private void patrullar() {
        move(velocidad);
        if (getX() >= xInicial + limitePatrulla) velocidad = -Math.abs(velocidad);
        if (getX() <= xInicial) velocidad = Math.abs(velocidad);
    }

    protected void atacarJugador() {
        Jugador jugador = (Jugador) getOneIntersectingObject(Jugador.class);
        if (jugador != null) {
            jugador.recibirImpacto(); 
        }
    }

    //Cómo muere un enemigo normal
    @Override
    protected void morir() {
        getWorld().removeObject(this);
    }
}