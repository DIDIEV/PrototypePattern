package Prototype;

public class Square implements ShapePrototype {

    private String color;
    private double size;
    private int x;
    private int y;

    public Square(String color, double size, int x, int y) {

        this.color = color;
        this.size = size;
        this.x = x;
        this.y = y;
    
    }

    public Square(Square cuadrado) {
        
        this.color = cuadrado.color;
        this.size = cuadrado.size;
        this.x = cuadrado.x;
        this.y = cuadrado.y;

    }

    @Override
    public ShapePrototype cloneShape() {
        return new Square(this);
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
        return "Cuadrado de color:'" + color + "', con tamaño:" + size + ", y posición x:" + x + ", y:" + y;
    }
}
