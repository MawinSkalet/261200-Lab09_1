package oop.ocp;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        
        // Create different shapes
        Rectangle rectangle = new Rectangle(5.0, 3.0);
        Circle circle = new Circle(7.0);
        Ellipse ellipse = new Ellipse(6.0, 4.0);

        System.out.println("Calculating areas using AreaCalculator:");
        System.out.println("Rectangle area: " + calculator.calculateArea(rectangle));
        System.out.println("Circle area: " + calculator.calculateArea(circle));
        System.out.println("Ellipse area: " + calculator.calculateArea(ellipse));
    }
}