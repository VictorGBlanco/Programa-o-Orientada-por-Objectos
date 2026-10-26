import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Instrucciones: Pantalla intermedia que explica los controles, mecánicas 
 * (pisotón, aturdimiento) y el objetivo antes de comenzar el Nivel 1.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
// Pantalla con las instrucciones básicas, antes de empezar a jugar
public class Instrucciones extends World {

    private int espera = 20;   // frames sin responder, para que no se salte sola con el Enter anterior

    public Instrucciones() {
        super(800, 600, 1);

        // Mismo fondo que la pantalla de inicio, oscurecido para que se lea el texto
        GreenfootImage fondo = new GreenfootImage("pantalla_inicio.png");
        fondo.scale(getWidth(), getHeight());
        fondo.setColor(new Color(0, 0, 0, 215));
        fondo.fillRect(0, 0, getWidth(), getHeight());

        // Título
        fondo.setFont(new Font("Arial", true, false, 36));
        fondo.setColor(Color.YELLOW);
        fondo.drawString("CÓMO JUGAR", 280, 80);

        // Controles
        subtitulo(fondo, "CONTROLES", 140);
        linea(fondo, "ZIG (azul): A / D para moverse, W para saltar", 175);
        linea(fondo, "ZAG (rojo): flechas izq. / der. para moverse, flecha arriba para saltar", 205);

        // Objetivo
        subtitulo(fondo, "OBJETIVO", 260);
        linea(fondo, "Nivel 1: coged la llave y llegad a la puerta.", 295);
        linea(fondo, "Nivel 2: esquivad al jefe y alcanzad la estrella.", 325);

        // Peligros
        subtitulo(fondo, "CUIDADO", 380);
        linea(fondo, "Cada uno tiene 3 vidas. Los fantasmas y el jefe os quitan una.", 415);
        linea(fondo, "Si caéis a la lava, volvéis al inicio y perdéis una vida.", 445);
        linea(fondo, "Si uno de los dos se queda sin vidas, se acaba la partida.", 475);
        linea(fondo, "S / flecha abajo: lanzar objeto, aturde a los fantasmas un rato.", 505);
        linea(fondo, "Saltar sobre la cabeza de un fantasma lo derrota.", 535);
        // Aviso final
        fondo.setFont(new Font("Arial", true, false, 24));
        fondo.setColor(Color.YELLOW);
        fondo.drawString("Haz clic o pulsa ENTER para empezar", 190, 575);

        setBackground(fondo);
    }

    // Escribe un encabezado de sección
    private void subtitulo(GreenfootImage fondo, String texto, int y) {
        fondo.setFont(new Font("Arial", true, false, 24));
        fondo.setColor(Color.CYAN);
        fondo.drawString(texto, 60, y);
    }

    // Escribe una línea normal
    private void linea(GreenfootImage fondo, String texto, int y) {
        fondo.setFont(new Font("Arial", false, false, 20));
        fondo.setColor(Color.WHITE);
        fondo.drawString(texto, 60, y);
    }

    public void act() {
        if (espera > 0) {
            espera--;
            return;
        }
        if (Greenfoot.isKeyDown("enter") || Greenfoot.mouseClicked(null)) {
            Greenfoot.setWorld(new Nivel1());
        }
    }
}
