import greenfoot.*;  

/**
 * Jugador (Abstracta): Hereda de Entidade. Contiene la lógica común de los espías: 
 * movimiento horizontal, saltos, recolección de objetos, invulnerabilidad temporal 
 * al recibir daño y el pisotón sobre enemigos.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Jugador extends Entidade {
    
    private String teclaIzquierda;
    private String teclaDerecha;
    private String teclaSaltar;
    private boolean mirandoDerecha = true;
    
    private int tiempoInvulnerable = 0;   
    private int monedas = 0;
    private int estrellas = 0;
    private boolean tieneLlave = false;
    private String teclaDisparar;
    private int tiempoRecarga = 0;   
    private boolean quemandose = false;
    private int origenX;               
    private int origenY;               
    private boolean origenGuardado = false;
    private int enemigosDerrotados = 0;
    
    public Jugador(String teclaIzquierda, String teclaDerecha, String teclaSaltar, String teclaDisparar, Color color) {
        this.teclaIzquierda = teclaIzquierda;
        this.teclaDerecha = teclaDerecha;
        this.teclaSaltar = teclaSaltar;
        this.teclaDisparar = teclaDisparar;
        
        vidas = 3; // Heredado de Entidade

        GreenfootImage imagen = new GreenfootImage(30, 50);
        imagen.setColor(color);
        imagen.fill();
        setImage(imagen);
    }

    public void act() {
        if (!origenGuardado) {
            origenX = getX();
            origenY = getY();
            origenGuardado = true;
        }

        if (quemandose) {
            animacionQuemar();
            return; 
        }
        
        moverseALosLados();
        saltar();
        aplicarGravedad();
        gestionarInvulnerabilidad();
        lanzarObjeto();
        comprobarCaidaLava();
        comprobarDanioEnemigos();
    }

    private void moverseALosLados() {
        if (Greenfoot.isKeyDown(teclaIzquierda)) {
            setLocation(getX() - 3, getY());
            if (mirandoDerecha) {
                getImage().mirrorHorizontally();
                mirandoDerecha = false;
            }
        }
        if (Greenfoot.isKeyDown(teclaDerecha)) {
            setLocation(getX() + 3, getY());
            if (!mirandoDerecha) {
                getImage().mirrorHorizontally();
                mirandoDerecha = true;
            }
        }
    }

    private void saltar() {
        if (estaEnElSuelo() && Greenfoot.isKeyDown(teclaSaltar)) {
            velocidadVertical = -20;   
        }
    }
    
    //Sobrescribimos el impacto para añadir la invulnerabilidad
    @Override
    public void recibirImpacto() {
        if (tiempoInvulnerable > 0) return; // Ignora el daño si es invulnerable
        
        tiempoInvulnerable = 90; 
        super.recibirImpacto(); // Llama al método del padre que resta la vida y comprueba si muere
    }

    //Lo que hace el jugador al morir
    @Override
    protected void morir() {
        Greenfoot.setWorld(new GameOver());
    }

    private void gestionarInvulnerabilidad() {
        if (tiempoInvulnerable > 0) {
            tiempoInvulnerable--;
            if ((tiempoInvulnerable / 5) % 2 == 0) {
                getImage().setTransparency(80);    
            } else {
                getImage().setTransparency(255);   
            }
        } else {
            getImage().setTransparency(255);
        }
    }
    
    public void sumarMoneda() { monedas++; }
    public void sumarEstrella() { estrellas++; }
    public void recogerLlave() { tieneLlave = true; }
    
    private void lanzarObjeto() {
        if (tiempoRecarga > 0) tiempoRecarga--;

        if (tiempoRecarga == 0 && Greenfoot.isKeyDown(teclaDisparar)) {
            int direccion = mirandoDerecha ? 1 : -1;
            getWorld().addObject(new Piedra(direccion), getX() + direccion * 30, getY());
            tiempoRecarga = 45;   // algo menos de un segundo entre lanzamientos
        }
    }
    
    private void comprobarCaidaLava() {
        if (getY() >= getWorld().getHeight() - 15 && !quemandose) {
            quemandose = true; 
            vidas--; 
            if (vidas <= 0) morir();
        }
    }

    private void animacionQuemar() {
        GreenfootImage imagen = getImage();
        int transparencia = imagen.getTransparency();
        
        if (transparencia > 10) {
            imagen.setTransparency(transparencia - 10);
            setLocation(getX(), getY() + 1); 
        } else {
            if (vidas > 0) {
                setLocation(origenX, origenY);
                imagen.setTransparency(255);
                quemandose = false;
                tiempoInvulnerable = 90; 
            } else {
                morir();
            }
        }
    }
    
    private void comprobarDanioEnemigos() {
        if (quemandose) return;

        // 1. ¿Estamos cayendo sobre la cabeza de algún enemigo? Entonces lo pisamos
        for (Inimigo enemigo : getIntersectingObjects(Inimigo.class)) {
            if (pisaA(enemigo) && enemigo.serPisado()) {
                enemigosDerrotados++;
                velocidadVertical = -12;    // rebote
                tiempoInvulnerable = 20;    // instantes sin daño, por si hay otro enemigo pegado
                return;
            }
        }

        // 2. Si no, un enemigo activo o un rayo nos hace daño
        if (tiempoInvulnerable > 0) return;

        if (tocaEnemigoActivo() || isTouching(RayoBoss.class)) {
            vidas--;
            if (vidas > 0) {
                setLocation(origenX, origenY);
                tiempoInvulnerable = 90;
            } else {
                morir();
            }
        }
    }
    
    // Solo cuenta como peligro un enemigo que NO esté aturdido
    private boolean tocaEnemigoActivo() {
        for (Inimigo enemigo : getIntersectingObjects(Inimigo.class)) {
            if (!enemigo.estaAturdido()) {
                return true;
            }
        }
        return false;
    }
    
    // Dice si este jugador está cayendo sobre la cabeza del enemigo
    public boolean pisaA(Inimigo enemigo) {
        int pies = getY() + getImage().getHeight() / 2;
        return velocidadVertical > 0 && pies <= enemigo.getY();
    }

    public int getMonedas() { return monedas; }
    public int getEstrellas() { return estrellas; }
    public boolean getTieneLlave() { return tieneLlave; }
    public int getVidas() { return vidas; }
    public int getEnemigosDerrotados() { return enemigosDerrotados; }
}