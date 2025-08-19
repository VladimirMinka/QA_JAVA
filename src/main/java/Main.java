import square.Circle;
import square.Rectangle;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle("круг", 20);
        System.out.println("Площадь круга " + circle.square());
        System.out.println();

        Rectangle rectangle = new Rectangle(10, 20);
        System.out.println("Площадь прямоугольника " + rectangle.square());
    }
}