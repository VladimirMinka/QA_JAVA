package square;

public class Triangle extends Shape {
    private double length;
    private double width;

    public Triangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;

    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return width * 2 * length * 2;
    }

    @Override
    public String getColor() {
        return color;
    }
}
