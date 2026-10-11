//import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
//
///**
// * Write a description of class Plataforma here.
// * 
// * @author (your name) 
// * @version (a version number or a date)
// */
//public class Plataforma extends Actor {

//    // Constructor: se llama al crear la plataforma y le da su tamaño
//    public Plataforma(int ancho, int alto) {
//        GreenfootImage imagen = new GreenfootImage(ancho, alto);
//        imagen.setColor(Color.DARK_GRAY);
//        imagen.fill();   // rellena todo el rectángulo de gris
//        setImage(imagen);
//    }
//}
//import greenfoot.*;

///**
// * Clase Plataforma
// * Representa el suelo y las plataformas del juego.
// */
public class Plataforma extends Actor {

    // Constructor de la plataforma
    public Plataforma(int ancho, int alto) {

        // Seleccionar la imagen según las dimensiones
        if (ancho == 800 && alto == 40) {
            setImage("suelo.png");
        }
        else if (ancho == 150 && alto == 20) {
            setImage("plataforma_150x20.png");
        }
        else if (ancho == 200 && alto == 20) {
            setImage("plataforma_200x20.png");
        }
        else {
            // Para dimensiones diferentes
            GreenfootImage imagen = new GreenfootImage(ancho, alto);
            imagen.setColor(Color.DARK_GRAY);
            imagen.fill();
            setImage(imagen);
        }
    }
}
