package mainapp;

import shapes.Circle;
import shapes.Rectangle;

public class MainApp {
    public static void main(String[] args) {
        Circle circle = new Circle(6);
        Rectangle rectangle = new Rectangle(4, 6);

        System.out.println("Area of the circle: " + circle.getArea());
        System.out.println("Area of the rectangle: " + rectangle.getArea());
    }
}