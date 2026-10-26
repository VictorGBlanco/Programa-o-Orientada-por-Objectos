import greenfoot.*;

/**
 * Entidade (Abstracta): Superclase de todos los actores con vida en el juego. 
 * Gestiona el sistema de físicas, las vidas y el método universal de recibirImpacto().
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public abstract class Entidade extends Actor {

    //SISTEMA DE VIDA UNIVERSAL
    protected int vidas; 

    public void recibirImpacto() {
        vidas--;
        if (vidas <= 0) {
            morir();
        }
    }

    // Obliga a Jugador e Inimigo a definir qué pasa cuando mueren
    protected abstract void morir();

    //FÍSICAS 
    protected int velocidadVertical = 0;

    protected boolean estaEnElSuelo() {
        int mitadAltura = getImage().getHeight() / 2;
        Actor suelo = getOneObjectAtOffset(0, mitadAltura + 1, Plataforma.class);
        return suelo != null;
    }

    protected boolean tocaTecho() {
        int mitadAltura = getImage().getHeight() / 2;
        Actor techo = getOneObjectAtOffset(0, - mitadAltura - 1, Plataforma.class);
        return techo != null;
    }

    protected void aplicarGravedad() {
        velocidadVertical = velocidadVertical + 1;
        if (velocidadVertical > 12) velocidadVertical = 12;

        int sentido = 1;
        if (velocidadVertical < 0) sentido = -1;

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