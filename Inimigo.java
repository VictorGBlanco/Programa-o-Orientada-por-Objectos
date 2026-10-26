import greenfoot.*;  

/**
 * Inimigo (Abstracta): Hereda de Entidade. Define el comportamiento base de 
 * los enemigos, como el movimiento de patrulla y la detección de bordes.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Inimigo extends Entidade {
    protected int velocidad = 2;
    private int limitePatrulla = 150;
    private int xInicial;
    private int tiempoAturdido = 0;   // frames que le quedan aturdido
    
    public Inimigo() {
        vidas = 2; // Usamos la variable heredada del padre
    }

    public void act() {
        // Aturdido: se queda quieto, apagado y sin hacer daño
        if (tiempoAturdido > 0) {
            tiempoAturdido--;
            getImage().setTransparency(110);
            if (tiempoAturdido == 0) {
                getImage().setTransparency(255);
            }
            return;
        }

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
            if (jugador != null && !jugador.pisaA(this)) {
            jugador.recibirImpacto(); 
        }
    }

    //Cómo muere un enemigo normal
    @Override
    protected void morir() {
        getWorld().removeObject(this);
    }
    
    // Lo llama la Piedra al acertar: el enemigo queda quieto e inofensivo un rato
    public void aturdir() {
        tiempoAturdido = 180;   // unos 3 segundos
    }

    public boolean estaAturdido() {
        return tiempoAturdido > 0;
    }
    
    // Lo llama el Jugador al caer sobre su cabeza. Devuelve true si el pisotón lo derrota
    public boolean serPisado() {
        morir();
        return true;
    }
}