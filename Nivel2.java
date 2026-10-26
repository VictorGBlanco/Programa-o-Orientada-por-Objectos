import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Nivel2: Escenario final y guarida del Espía Maldito. Los jugadores deben 
 * sobrevivir a sus ataques, esquivar los rayos y alcanzar la Estrella para ganar.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Nivel2 extends World {
    
    private Zig zig;
    private Zag zag;

        public Nivel2() {
        // Mantenemos la resolución original de 800x600[cite: 15]
        super(800, 600, 1);
    
        // Cargamos la nueva ilustración del castillo
        GreenfootImage fondo = new GreenfootImage("fondo2.png");
        
        // La forzamos a ajustarse a los 800x600 px del juego
        fondo.scale(getWidth(), getHeight());
        
        // La establecemos de fondo
        setBackground(fondo);
        
        prepararNivel();
    }

    private void prepararNivel() {
        //EL PUENTE CENTRAL 
        // Cubre casi toda la pantalla, dejando un abismo debajo mortal
        Plataforma puente = new Plataforma(440, 25);
        addObject(puente, 210, 420); // X: 325, Y: 450

        //EL PEDESTAL DEL "HACHA" Y LA SALIDA
        // Plataforma separada al fondo a la derecha (hay que saltar para llegar)
        Plataforma pedestal = new Plataforma(320, 25);
        addObject(pedestal, 700, 420);

        //LOS MUROS DEL CASTILLO (Para dar el ambiente cerrado y agobiante)
        Plataforma muroIzq = new Plataforma(20, 600);
        addObject(muroIzq, 10, 300);
        
        Plataforma techo = new Plataforma(800, 50);
        addObject(techo, 400, 25);
        
        Plataforma platFlotanteIzq = new Plataforma(100, 25);
        addObject(platFlotanteIzq, 320, 285); 
        
        //Plataforma flotante derecha (Más alta y encajada en el arco de la derecha)
        Plataforma platFlotanteDer = new Plataforma(100, 25);
        addObject(platFlotanteDer, 640, 250);
        
        // Plataforma nueva sobre el hueco del puente: abre una ruta alta hacia la derecha
        Plataforma platCentro = new Plataforma(100, 25);
        addObject(platCentro, 485, 330);

        // Plataforma nueva arriba a la izquierda: sitio para esquivar el rayo en vertical
        Plataforma platAltaIzq = new Plataforma(100, 25);
        addObject(platAltaIzq, 120, 250);

        addObject(new Moneda(), 485, 300);
        addObject(new Moneda(), 120, 220);
        
        addObject(new Moneda(), 320, 255);
        addObject(new Moneda(), 640, 220);
        
        addObject(new Estrella(), 750, 360);
        
        BossFinal BaronSombra = new BossFinal();
        addObject(BaronSombra, 650, 360);

        //LOS JUGADORES (Empiezan acorralados a la izquierda)
        zig = new Zig();
        addObject(zig, 100, 370); // Zig con su imagen azul

        zag = new Zag();
        addObject(zag, 180, 370); // Zag con su imagen roja
    }
    
    public void act() {
        actualizarMarcador();
    }

    private void actualizarMarcador() {
        // Bajamos el marcador a la altura (80) para que no se superponga con el techo negro
        showText("ZIG  Vidas: " + zig.getVidas() + (zig.getTieneLlave() ? "  [Llave]" : ""), 150, 80);
        showText("Monedas: " + zig.getMonedas() + "  Derrotados: " + zig.getEnemigosDerrotados(), 150, 100);

        showText("ZAG  Vidas: " + zag.getVidas() + (zag.getTieneLlave() ? "  [Llave]" : ""), 650, 80);
        showText("Monedas: " + zag.getMonedas() + "  Derrotados: " + zag.getEnemigosDerrotados(), 650, 100);
    }
}
