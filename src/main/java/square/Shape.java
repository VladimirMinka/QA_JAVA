package square;
 abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract double  square();
}


/*
Создайте базовый класс square.Shape, представляющий геометрическую фигуру, с полем для имени фигуры и
методом для расчета площади. Затем создайте подклассы, представляющие разные геометрические фигуры
 (например, Circle, Rectangle) с методами для переопределения расчета площади.
 Создайте объекты этих подклассов и выведите их площади.
 */