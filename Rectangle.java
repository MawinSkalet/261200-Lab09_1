package oop.ocp;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Rectangle(double width, double height) {
        this.setHeight(height);
        this.setWidth(width);
    }

    @Override
    public double calculateArea() {
        return this.width * height;
    }
}
