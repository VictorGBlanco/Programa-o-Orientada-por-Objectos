import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Nivel1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Nivel1 extends World {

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
        // 1. Suelo principal en la parte inferior (ancho: 800px, alto: 40px)
        Plataforma suelo = new Plataforma(800, 40);
        addObject(suelo, 400, 580); // X: centro de la pantalla, Y: cerca del fondo

        // 2. Algunas plataformas flotantes para probar saltos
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

        // 3. Añadimos a Zig y Zag en el suelo para que empiecen a jugar
        Zig zig = new Zig();
        addObject(zig, 150, 535); // Aparece a la izquierda

        Zag zag = new Zag();
        addObject(zag, 650, 535); // Aparece a la derecha
    }
}
