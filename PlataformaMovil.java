import greenfoot.*;  

/**
 * PlataformaMovil: Bloque de suelo que se desplaza automáticamente en 
 * bucle, añadiendo un desafío de saltos precisos.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class PlataformaMovil extends Plataforma {
    private int velocidad = 2;
    private int distanciaRecorrida = 0;
    private int limiteDistancia = 120; // Píxeles que se desplaza antes de dar la vuelta

    // Constructor que recibe el ancho y alto y se los pasa a la clase padre
    public PlataformaMovil(int ancho, int alto) {
        super(ancho, alto);
    } 
    
    public void act() {
        // Mueve la plataforma horizontalmente
        move(velocidad);
        distanciaRecorrida += Math.abs(velocidad);
        
        // Cuando llega al límite, invierte la dirección
        if (distanciaRecorrida >= limiteDistancia) {
            velocidad = -velocidad;
            distanciaRecorrida = 0;
        }
    }
}
