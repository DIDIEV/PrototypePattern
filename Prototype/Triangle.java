package Prototype;

public class Triangle implements ShapePrototype {

    private String color;
    private double size;
    private int x;
    private int y;

    public Triangle(String color, double size, int x, int y) {

        this.color = color;
        this.size = size;
        this.x = x;
        this.y = y;
    
    }

    public Triangle(Triangle triangulo) {
        
        this.color = triangulo.color;
        this.size = triangulo.size;
        this.x = triangulo.x;
        this.y = triangulo.y;
    
    }

    @Override
    public ShapePrototype cloneShape() {
        return new Triangle(this);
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

    public void setPosition(int x, int y) {
        this.x = x; 
        this.y = y; 
    }

    public String showInfo() {
        return "Triangulo de color:'" + color + "', con tamaño:" + size + ", y posición x:" + x + ", y:" + y;
    }
}
