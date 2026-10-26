import greenfoot.*;

/**
 * Write a description of class Entidade here.
 * 
 * @author Víctor González,Tania Vieira y Pau Altemir. 
 * @version 1.0
 */
public class BossFinal extends Inimigo {
    
    private int temporizador = 0;
    private int estado = 0; 
    
    // Variables para el movimiento flotante aleatorio
    private int yInicial;
    private int targetY;

    public BossFinal() {
        vidas = 15; 
        
        // Cargamos tu nuevo e imponente sprite
        GreenfootImage img = new GreenfootImage("espia_maldito.png");
        
        // Lo escalamos a un tamaño perfecto para el combate
        img.scale(110, 120); 
        
        setImage(img);
    }

    // Se ejecuta automáticamente al poner el Boss en el mapa
    @Override
    public void addedToWorld(World mundo) {
        super.addedToWorld(mundo);
        yInicial = getY(); // Memoriza su altura de spawn
        targetY = yInicial;
    }

    public void act() {
        temporizador++;
        
        // 1. Efecto de levitación hacia la nueva Y
        if (getY() < targetY) {
            setLocation(getX(), getY() + 1);
        } else if (getY() > targetY) {
            setLocation(getX(), getY() - 1);
        }

        // 2. Máquina de estados de los ataques
        if (estado == 0 && temporizador >= 180) elegirAtaque();
        else if (estado == 1 && temporizador >= 60) dispararRayo();
        else if (estado == 2 && temporizador >= 30) volverAEsperar();
    }

    private void elegirAtaque() {
        temporizador = 0;
        
        // 1. Contamos cuántos fantasmas hay actualmente en el mundo
        int fantasmasVivos = getWorld().getObjects(Fantasma.class).size();
        
        // 2. Si ya hay 3 o más fantasmas vivos, el jefe hace el rayo SÍ o SÍ para no agobiar.
        if (fantasmasVivos >= 4) {
            prepararRayo();
        } 
        // 3. Si hay pocos fantasmas, volvemos a tirar la moneda (50% de probabilidad)
        else {
            if (Greenfoot.getRandomNumber(2) == 0) {
                invocarFantasmas();
            } else {
                prepararRayo();
            }
        }
            }
    
    private void invocarFantasmas() {
        // Un solo esbirro por invocación, en la zona donde se puede pisar
        int x = Greenfoot.getRandomNumber(350) + 250;   // entre 250 y 600
        int y = Greenfoot.getRandomNumber(80) + 260;    // entre 260 y 340

        getWorld().addObject(new Fantasma(), x, y);

        // Nueva altura aleatoria para que el jefe flote hacia ella
        targetY = yInicial + Greenfoot.getRandomNumber(300) - 150;
    }

    private void prepararRayo() {
        estado = 1;
        getWorld().showText("¡PELIGRO: RAYO!", getX() - 150, getY() - 60);
    }

    private void dispararRayo() {
        estado = 2;
        temporizador = 0;
        getWorld().showText("", getX() - 150, getY() - 60); 
        // El rayo sale un poco más abajo para alinearse visualmente con el monóculo
        getWorld().addObject(new RayoBoss(), getX() - 400, getY() - 10);
    }
    
    private void volverAEsperar() {
        estado = 0;
        temporizador = 0;
        // Al terminar el rayo, también cambia de altura aleatoria
        targetY = yInicial + Greenfoot.getRandomNumber(300) - 150;
    }

    @Override
    protected void morir() {
        getWorld().showText("", getX() - 150, getY() - 60); // Borramos el texto por si acaso
        
        //cargamos el nuevo mundo de Victoria
        Greenfoot.setWorld(new Victoria());
    }
    
    // El jefe es inmune a ser aturdido
    @Override
    public void aturdir() {
        // no hace nada
    }
    
    // El jefe no se puede derrotar de un pisotón
    @Override
    public boolean serPisado() {
        return false;
    }
}