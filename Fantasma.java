import greenfoot.*;  

/**
 * Fantasma: Enemigo estándar que patrulla plataformas. Hace daño al contacto, 
 * pero puede ser aturdido con piedras o derrotado saltando sobre él.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Fantasma extends Inimigo {

    // Constructor del Fantasma
    public Fantasma() {
        super(); // Llama al constructor de la clase Inimigo
        
        // Cargamos la imagen de tu fantasma y la escalamos
        GreenfootImage imagenFantasma = new GreenfootImage("fantasma.png");
        imagenFantasma.scale(100, 100); 
        setImage(imagenFantasma);
    }

    // SOBRESCRITURA: El fantasma asusta y empuja al espía hacia atrás
    @Override
    protected void atacarJugador() {
        Actor jugadorTocando = getOneIntersectingObject(Jugador.class);
        
        if (jugadorTocando != null) {
            Jugador miJugador = (Jugador) jugadorTocando;
            // Si el espía nos está pisando, no le hacemos daño
            if (miJugador.pisaA(this)) {
                return;
            }
            
            //Le quita la vida 
            miJugador.recibirImpacto();
            
            //Empujar al ESPÍA 
            int fuerzaEmpuje = 45; // Los píxeles que retrocede el espía
            
            if (miJugador.getX() < getX()) {
                // Si el espía está a la izquierda del fantasma, lo empujamos más a la izquierda
                miJugador.setLocation(miJugador.getX() - fuerzaEmpuje, miJugador.getY());
            } else {
                // Si el espía está a la derecha, lo empujamos más a la derecha
                miJugador.setLocation(miJugador.getX() + fuerzaEmpuje, miJugador.getY());
            }
            
            // El fantasma da media vuelta para seguir patrullando
            velocidad = -velocidad;
        }
    }
}