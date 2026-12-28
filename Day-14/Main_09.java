class Shape {
    double calculateArea() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
        return area;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
        return area;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
        return area;
    }
}

public class Main_09 {
    public static void main(String[] args) {
        Circle c = new Circle(7.14);
        Rectangle r = new Rectangle(12.2, 14.4);
        Triangle t = new Triangle(2.3, 6.0);

        double circleArea = c.calculateArea();
        double rectArea = r.calculateArea();
        double triArea = t.calculateArea();

        if (circleArea > rectArea && circleArea > triArea) {
            System.out.println("Largest: Circle");
        } else if (rectArea > circleArea && rectArea > triArea) {
            System.out.println("Largest: Rectangle");
        } else {
            System.out.println("Largest: Triangle");
        }
    }
}
