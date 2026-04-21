package graphics;

public interface Figure {
    double area();
}
package graphics;

public class Rectangle implements Figure {
    double length, breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double area() {
        return length * breadth;
    }
}
package graphics;

public class Triangle implements Figure {
    double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double area() {
        return 0.5 * base * height;
    }
}
package graphics;

public class Square implements Figure {
    double side;

    public Square(double side) {
        this.side = side;
    }

    public double area() {
        return side * side;
    }
}
package graphics;

public class Circle implements Figure {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}
import graphics.*;

public class TestGraphics {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(5, 3);
        Triangle t = new Triangle(4, 6);
        Square s = new Square(4);
        Circle c = new Circle(3);

        System.out.println("Area of Rectangle: " + r.area());
        System.out.println("Area of Triangle: " + t.area());
        System.out.println("Area of Square: " + s.area());
        System.out.println("Area of Circle: " + c.area());
    }
}
