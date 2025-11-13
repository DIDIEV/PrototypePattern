import Prototype.*;

public class Main {
    public static void main(String[] args) {
        
        Circle circuloPrototipo = new Circle("rojo", 10.0, 0, 0);
        Square cuadradoPrototipo = new Square("azul", 5.0, 10, 10);
        Triangle trianguloPrototipo = new Triangle("verde", 7.0, 20, 5);

        Circle circuloClon1 = (Circle) circuloPrototipo.cloneShape();
        circuloClon1.setColor("amarillo");

        Circle circuloClon2 = (Circle) circuloPrototipo.cloneShape();
        circuloClon2.setSize(15.5);

        Square cuadradoClon = (Square) cuadradoPrototipo.cloneShape();
        cuadradoClon.setColor("blanco");

        Square cuadradoClon2 = (Square) cuadradoPrototipo.cloneShape();
        cuadradoClon2.setSize(8.0);

        Triangle trianguloClon1 = (Triangle) trianguloPrototipo.cloneShape();
        trianguloClon1.setColor("cyan");

        Triangle trianguloClon2 = (Triangle) trianguloPrototipo.cloneShape();
        trianguloClon2.setPosition(10, 15);

        System.out.println("Prototipos:");
        System.out.println(circuloPrototipo.showInfo());
        System.out.println(cuadradoPrototipo.showInfo());
        System.out.println(trianguloPrototipo.showInfo());

        System.out.println("\nClones modificados:");
        System.out.println(circuloClon1.showInfo());
        System.out.println(circuloClon2.showInfo());
        System.out.println(cuadradoClon.showInfo());
        System.out.println(cuadradoClon2.showInfo());
        System.out.println(trianguloClon1.showInfo());
        System.out.println(trianguloClon2.showInfo());
    }
}