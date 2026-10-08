import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version (a version number or a date)
 */
import greenfoot.*;

// Clase base de los personajes que se mueven y les afecta la gravedad
public abstract class Entidade extends Actor {

    // Velocidad vertical: positiva = cayendo, negativa = subiendo
    protected int velocidadVertical = 0;

    // Dice si hay una plataforma justo debajo de los pies
    protected boolean estaEnElSuelo() {
        int mitadAltura = getImage().getHeight() / 2;
        Actor suelo = getOneObjectAtOffset(0, mitadAltura + 1, Plataforma.class);
        return suelo != null;
    }

    // Dice si hay una plataforma justo encima de la cabeza
    protected boolean tocaTecho() {
        int mitadAltura = getImage().getHeight() / 2;
        Actor techo = getOneObjectAtOffset(0, - mitadAltura - 1, Plataforma.class);
        return techo != null;
    }

    // Aplica la gravedad en cada frame
    protected void aplicarGravedad() {
        velocidadVertical = velocidadVertical + 1;   // la gravedad acelera la caída
        if (velocidadVertical > 12) {
            velocidadVertical = 12;                  // límite de velocidad de caída
        }

        // sentido: 1 si baja, -1 si sube
        int sentido = 1;
        if (velocidadVertical < 0) {
            sentido = -1;
        }

        // Nos movemos de pixel en pixel, parando si chocamos
        int pasos = Math.abs(velocidadVertical);
        for (int i = 0; i < pasos; i++) {
            if (sentido == 1 && estaEnElSuelo()) {
                velocidadVertical = 0;
                return;
            }
            if (sentido == -1 && tocaTecho()) {
                velocidadVertical = 0;
                return;
            }
            setLocation(getX(), getY() + sentido);
        }
    }
}
