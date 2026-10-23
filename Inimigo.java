import greenfoot.*;  

public class Inimigo extends Entidade {
    protected int velocidad = 2;
    private int limitePatrulla = 150; // Píxeles que camina a un lado antes de dar la vuelta
    private int xInicial;   // dónde empieza el enemigo
    protected int vidas = 2;   // impactos que aguanta antes de morir
    
    public Inimigo() {
        // Constructor por defecto del enemigo

    }

    public void act() {
        patrullar();
        atacarJugador();
    }

    // Greenfoot lo llama automáticamente cuando el actor entra al mundo
    @Override
    public void addedToWorld(World mundo) {
        xInicial = getX();
    }

    // Patrulla entre xInicial y xInicial + limitePatrulla
    private void patrullar() {
        move(velocidad);

        if (getX() >= xInicial + limitePatrulla) {
            velocidad = -Math.abs(velocidad);   // da la vuelta hacia la izquierda
        }
        if (getX() <= xInicial) {
            velocidad = Math.abs(velocidad);    // da la vuelta hacia la derecha
        }
    }

    // Método para comprobar si colisiona con el jugador y quitarle vida
    protected void atacarJugador() {
        //Con casting vemos si el enemigo esta tocando al jugador
        Jugador jugador = (Jugador) getOneIntersectingObject(Jugador.class);
        
        //si toca recibe daño
        if (jugador != null) {
            // Llama al método de recibir daño que tiene el jugador
            jugador.recibirDano();
            
                    }
    }
    // Lo llama el Proyectil cuando acierta al enemigo
    public void recibirImpacto() {
        vidas--;
        if (vidas <= 0) {
            getWorld().removeObject(this);
        }
    }
    
}