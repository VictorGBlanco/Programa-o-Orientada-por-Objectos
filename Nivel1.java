import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Nivel1: Primer escenario del juego. Los jugadores deben cooperar para superar 
 * las plataformas, esquivar fantasmas y encontrar la llave que abre la Puerta.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Nivel1 extends World {
    
    private Zig zig;
    private Zag zag;

    public Nivel1() {
        // Crea un mundo de 800x600 píxeles
        super(800, 600, 1);
    
        // Cargar la imagen de la selva
        GreenfootImage fondo = new GreenfootImage("fondo.png");

        // Ajustar la imagen al tamaño del escenario
        fondo.scale(getWidth(), getHeight());

        // Establecer el fondo
        setBackground(fondo);
        
        // Preparamos el nivel con las plataformas y los jugadores
        prepararNivel();
    }

    private void prepararNivel() {
        //Suelo principal en la parte inferior (ancho: 800px, alto: 40px)
        Plataforma suelo = new Plataforma(800, 40);
        addObject(suelo, 400, 580); // X: centro de la pantalla, Y: cerca del fondo

        //Algunas plataformas flotantes para probar saltos
        Plataforma plat1 = new Plataforma(200, 20);
        addObject(plat1, 200, 420);

        Plataforma plat2 = new Plataforma(200, 20);
        addObject(plat2, 600, 420);

        Plataforma plat3 = new Plataforma(150, 20);
        addObject(plat3, 400, 280);
        
        Plataforma platMov1 = new PlataformaMovil(150,20);
        addObject(platMov1, 100, 280);
        
        Plataforma platMov2 = new PlataformaMovil(150,20);
        addObject(platMov2, 600, 280);
        
        // Añadimos enemigos
        Inimigo fantasma1 = new Fantasma();
        addObject(fantasma1, 140, 390);
        
        Inimigo fantasma2 = new Fantasma();
        addObject(fantasma2, 540, 390);
        
        // Monedas sobre las plataformas
        addObject(new Moneda(), 160, 390);
        addObject(new Moneda(), 240, 390);
        addObject(new Moneda(), 560, 390);
        addObject(new Moneda(), 640, 390);
        addObject(new Moneda(), 400, 250);
        
        // Llave en la plataforma central alta
        addObject(new Llave(), 700, 235);
        
        // Estrella
        addObject(new Estrella(), 100, 240);
        
        // Puerta de salida en el suelo, a la derecha
        addObject(new Puerta(), 750, 520);
        
        // Añadimos a Zig y Zag en el suelo para que empiecen a jugar
        zig = new Zig();
        addObject(zig, 150, 535); // Aparece a la izquierda

        zag = new Zag();
        addObject(zag, 650, 535); // Aparece a la derecha
    }
    
    // Se ejecuta una vez por frame
    public void act() {
        actualizarMarcador();
    }

    // Muestra vidas, monedas y llave de cada jugador arriba en pantalla
    private void actualizarMarcador() {
        showText("ZIG  Vidas: " + zig.getVidas() + (zig.getTieneLlave() ? "  [Llave]" : ""), 150, 15);
        showText("Monedas: " + zig.getMonedas() + "  Derrotados: " + zig.getEnemigosDerrotados(), 150, 35);

        showText("ZAG  Vidas: " + zag.getVidas() + (zag.getTieneLlave() ? "  [Llave]" : ""), 650, 15);
        showText("Monedas: " + zag.getMonedas() + "  Derrotados: " + zag.getEnemigosDerrotados(), 650, 35);
    }
}
