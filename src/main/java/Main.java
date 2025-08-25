import square.Triangle;

public class Main {
    public static void main(String[] args) {
        Triangle triangle = new Triangle("red", 10, 10);
        System.out.println("цвет " + triangle.getColor());
        System.out.println("площадь равна " + triangle.getArea());
        System.out.println("периметр равен " + triangle.getPerimeter());


    }
}