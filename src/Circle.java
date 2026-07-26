public class Circle extends GeometricObject {

    private double radius;

    // Constructor with radius only
    public Circle(double radius) {

        // Calls the default constructor of GeometricObject
        super();

        this.radius = radius;
    }

    // Constructor with radius, color and weight
    public Circle(double radius, String color, double weight) {

        // Calls the parameterized constructor of GeometricObject
        super(color, weight);

        this.radius = radius;
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius
    public void setRadius(double radius) {

        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be greater than zero.");
        }
    }

    // Calculates the area of the circle
    @Override
    public double findArea() {
        return Math.PI * radius * radius;
    }

    // Calculates the perimeter of the circle
    @Override
    public double findPerimeter() {
        return 2 * Math.PI * radius;
    }

    // Returns the Circle object as a String
    @Override
    public String toString() {
        return "Circle Details\n"
                + "--------------\n"
                + "Radius    : " + radius + "\n"
                + "Color     : " + color + "\n"
                + "Weight    : " + weight + "\n"
                + "Area      : " + findArea() + "\n"
                + "Perimeter : " + findPerimeter();
    }
}