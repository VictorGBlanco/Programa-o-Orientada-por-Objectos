import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version (a version number or a date)
 */

// Personaje controlado por un jugador con el teclado
public class Jugador extends Entidade {
    

    // Teclas de este jugador (privadas: solo se usan dentro de esta clase)
    private String teclaIzquierda;
    private String teclaDerecha;
    private String teclaSaltar;
    private boolean mirandoDerecha = true;
    private int vidas = 3;
    private int tiempoInvulnerable = 0;   // frames que le quedan sin poder recibir daño
    private int monedas = 0;
    private int estrellas = 0;
    private boolean tieneLlave = false;
    private String teclaDisparar;
    private int tiempoRecarga = 0;   // frames hasta poder volver a disparar

    // Constructor: recibe las teclas y el color del personaje
    public Jugador(String teclaIzquierda, String teclaDerecha, String teclaSaltar,String teclaDisparar, Color color) {
        this.teclaIzquierda = teclaIzquierda;
        this.teclaDerecha = teclaDerecha;
        this.teclaSaltar = teclaSaltar;
        this.teclaDisparar = teclaDisparar;

        // De momento es un rectángulo de color (luego se cambia por una imagen)
        GreenfootImage imagen = new GreenfootImage(30, 50);
        imagen.setColor(color);
        imagen.fill();
        setImage(imagen);
    }

    // Se ejecuta una vez por frame
    public void act() {
        moverseALosLados();
        saltar();
        aplicarGravedad();
        gestionarInvulnerabilidad();
        disparar();
    }

    // Mueve al personaje a izquierda o derecha según la tecla pulsada
    private void moverseALosLados() {
        if (Greenfoot.isKeyDown(teclaIzquierda)) {
            setLocation(getX() - 3, getY());
            if (mirandoDerecha) {
                getImage().mirrorHorizontally();
                mirandoDerecha = false;
            }
        }
        if (Greenfoot.isKeyDown(teclaDerecha)) {
            setLocation(getX() + 3, getY());
            if (!mirandoDerecha) {
                getImage().mirrorHorizontally();
                mirandoDerecha = true;
            }
        }
    }

    // Salta solo si está apoyado en el suelo (así no se puede saltar en el aire)
    private void saltar() {
        if (estaEnElSuelo() && Greenfoot.isKeyDown(teclaSaltar)) {
            velocidadVertical = -20;   // negativo = hacia arriba
        }
    }
    
    public void recibirDano() {
        // Si acaba de recibir un golpe, ignoramos este
        if (tiempoInvulnerable > 0) {
            return;
        }

        vidas--;
        tiempoInvulnerable = 90;   // unos 2 segundos de invulnerabilidad

        // Sin vidas: se acaba la partida
        // Sin vidas: se acaba la partida y saltamos a la nueva pantalla
        if (vidas <= 0) {
            Greenfoot.setWorld(new GameOver()); // <-- ¡Esto cambia! Cambia de pantalla
    }
}
        // Parpadeo y cuenta atrás de la invulnerabilidad
    private void gestionarInvulnerabilidad() {
        if (tiempoInvulnerable > 0) {
            tiempoInvulnerable--;
            if ((tiempoInvulnerable / 5) % 2 == 0) {
                getImage().setTransparency(80);    // casi transparente
            } else {
                getImage().setTransparency(255);   // normal
            }
        } else {
            getImage().setTransparency(255);
        }
    }
    
 // Métodos que llaman los coleccionables al ser recogidos
    public void sumarMoneda() {
        monedas++;
        System.out.println("Monedas: " + monedas);
    }

    public void sumarEstrella() {
        estrellas++;
        System.out.println("Estrellas: " + estrellas);
    }

    public void recogerLlave() {
        tieneLlave = true;
        System.out.println("¡Llave conseguida!");
    }
    
        // Lanza un proyectil hacia donde mira el personaje (con tiempo de recarga)
    private void disparar() {
        if (tiempoRecarga > 0) {
            tiempoRecarga--;
        }
        if (tiempoRecarga == 0 && Greenfoot.isKeyDown(teclaDisparar)) {
            int direccion = mirandoDerecha ? 1 : -1;
            getWorld().addObject(new Proyectil(direccion), getX() + direccion * 30, getY());
            tiempoRecarga = 30;   // algo menos de un segundo entre disparos
        }
    }

    // Getters: los usaremos luego para el marcador y para abrir la puerta
    public int getMonedas() { return monedas; }
    public int getEstrellas() { return estrellas; }
    public boolean getTieneLlave() { return tieneLlave; }
    public int getVidas() { return vidas; }
    
    
}
