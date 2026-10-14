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

    // Constructor: recibe las teclas y el color del personaje
    public Jugador(String teclaIzquierda, String teclaDerecha, String teclaSaltar, Color color) {
        this.teclaIzquierda = teclaIzquierda;
        this.teclaDerecha = teclaDerecha;
        this.teclaSaltar = teclaSaltar;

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
    vidas--; // Esto resta 1 vida al jugador

    // Un pequeño mensaje en consola para comprobar que funciona cuando choques
    System.out.println("¡Me han dado! Vidas restantes: " + vidas); 
}
}
