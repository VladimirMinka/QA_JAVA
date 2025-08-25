package square;

abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    abstract double getArea();

    abstract double getPerimeter();

    abstract String getColor();
}