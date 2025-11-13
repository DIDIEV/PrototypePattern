package Prototype;

public class Circle implements ShapePrototype {

    private String color;
    private double size;
    private int x;
    private int y;

    public Circle(String color, double size, int x, int y) {

        this.color = color;
        this.size = size;
        this.x = x;
        this.y = y;

    }

    public Circle(Circle circulo) {

        this.color = circulo.color;
        this.size = circulo.size;
        this.x = circulo.x;
        this.y = circulo.y;

    }

    @Override
    public ShapePrototype cloneShape() {

        return new Circle(this);

    }

    public String getColor() {
        return color; 
    }

    public void setColor(String color) {
        this.color = color; 
    }

    public double getSize() { 
        return size; 
    }

    public void setSize(double size) { 
        this.size = size; 
    }

    public int getX() {
        return x; 
    }
    
    public int getY() {
        return y; 
    }

    public void setPosition(int x, int y) {
        this.x = x; 
        this.y = y; 
    }

    public String showInfo() {
        return "Circulo de color:'" + color + "', con tamaño:" + size + ", y posición x:" + x + ", y:" + y;
    }
}
