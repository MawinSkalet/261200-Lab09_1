package oop.ocp;

public class Ellipse extends Shape {
    private double majorAxis;
    private double minorAxis;

    public double getMajorAxis() {
        return majorAxis;
    }

    public void setMajorAxis(double majorAxis) {
        this.majorAxis = majorAxis;
    }

    public double getMinorAxis() {
        return minorAxis;
    }

    public void setMinorAxis(double minorAxis) {
        this.minorAxis = minorAxis;
    }

    public Ellipse(double majorAxis, double minorAxis) {
      this.setMajorAxis(majorAxis);
      this.setMinorAxis(minorAxis);
    }

    @Override
    public double calculateArea() {
        return Math.PI * majorAxis * minorAxis;
    }
}
