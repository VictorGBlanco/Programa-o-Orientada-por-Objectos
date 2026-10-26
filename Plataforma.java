import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Plataforma: Bloque de suelo sólido básico sobre el que las Entidades 
 * pueden caminar, saltar y colisionar.
 * 
 * @author Víctor González, Tania Vieira, Pau Altemir
 * @version 1.0
 */
public class Plataforma extends Actor {

    // Constructor de la plataforma
    public Plataforma(int ancho, int alto) {

        
        if (ancho == 800 && alto == 40) {
            setImage("suelo.png");
        }
        else if (ancho == 150 && alto == 20) {
            setImage("plataforma_150x20.png");
        }
        else if (ancho == 200 && alto == 20) {
            setImage("plataforma_200x20.png");
        }
        //Si las medidas de la plataforma son de los tamaños del Nivel 2
        else if ((ancho == 100 && alto == 25) ||
                 (ancho == 440 && alto == 25) || //puente
                 (ancho == 320 && alto == 25) || // El pedestal de la estrella
                 (ancho == 20 && alto == 600) || // El muro de la izquierda
                 (ancho == 800 && alto == 50))   // El techo
        {
            // Cargamos la nueva skin de ladrillos de calabozo
            GreenfootImage textura = new GreenfootImage("ladrillo.png");
            
            // Escalamos un poquito la textura original para que el patrón no quede ni gigante ni microscópico (ej: 40x40 px)
            textura.scale(40, 40); 
            
            // Creamos el bloque con las dimensiones del objeto
            GreenfootImage imagenPlat = new GreenfootImage(ancho, alto);
            
            // Rellenamos la plataforma repitiendo la imagen sin deformarla
            int texAncho = textura.getWidth();
            int texAlto = textura.getHeight();
            for (int x = 0; x < ancho; x += texAncho) {
                for (int y = 0; y < alto; y += texAlto) {
                    imagenPlat.drawImage(textura, x, y);
                }
            }
            setImage(imagenPlat);
        }
        else {
            // Para cualquier otra dimensión diferente que no sea de vuestro Nivel 2
            GreenfootImage imagen = new GreenfootImage(ancho, alto);
            imagen.setColor(Color.DARK_GRAY);
            imagen.fill();
            setImage(imagen);
        }
    }
}
