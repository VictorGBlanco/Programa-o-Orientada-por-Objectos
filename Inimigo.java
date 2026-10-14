import greenfoot.*;  

public class Inimigo extends Entidade {
    protected int velocidad = 2;
    private int distanciaRecorrida = 0;
    private int limitePatrulla = 150; // Píxeles que camina a un lado antes de dar la vuelta

    public Inimigo() {
        // Constructor por defecto del enemigo

    }

    public void act() {
        patrullar();
        atacarJugador();
    }

    // Método para que el enemigo se mueva de izquierda a derecha de forma autónoma
    private void patrullar() {
        move(velocidad);
        distanciaRecorrida += Math.abs(velocidad);
        
        // Si alcanza el límite de distancia, invierte su dirección
        if (distanciaRecorrida >= limitePatrulla) {
            velocidad = -velocidad;
            distanciaRecorrida = 0;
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
            
            // Empuja al enemigo un poco hacia atrás para evitar que le quite 
            // todas las vidas de golpe en un solo fotograma
            setLocation(getX() - (velocidad * 15), getY());
        }
    }
}