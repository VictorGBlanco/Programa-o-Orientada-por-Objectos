import greenfoot.*;  

public class Fantasma extends Inimigo {

    // Constructor del Fantasma
    public Fantasma() {
        super(); // Llama al constructor de la clase Inimigo
        
        // Cargamos la imagen de tu fantasma y la escalamos para que no mida 1280px
        GreenfootImage imagenFantasma = new GreenfootImage("fantasma.png");
        imagenFantasma.scale(100, 100); // Cambia el tamaño si lo ves muy grande o pequeño
        setImage(imagenFantasma);
    }

    // SOBRESCRITURA: El fantasma asusta y empuja al espía hacia atrás
    @Override
    protected void atacarJugador() {
        Actor jugadorTocando = getOneIntersectingObject(Jugador.class);
        
        if (jugadorTocando != null) {
            Jugador miJugador = (Jugador) jugadorTocando;
            
            // 1. Le quita la vida
            miJugador.recibirDano();
            
            // 2. Mensaje en consola del susto
            System.out.println("¡¡BUUUH!! El fantasma ha asustado al espía.");
            
            // 3. Empujar al ESPÍA (calculamos hacia qué lado mandarlo)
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
