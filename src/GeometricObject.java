public abstract class GeometricObject {

    protected String color;
    protected double weight;

    // Default constructor
    protected GeometricObject() {
        color = "white";
        weight = 1.0;
    }

    // Constructor with color and weight
    protected GeometricObject(String color, double weight) {
        this.color = color;
        this.weight = weight;
    }

    // Getter for color
    public String getColor() {
        return color;
    }

    // Setter for color
    public void setColor(String color) {
        this.color = color;
    }

    // Getter for weight
    public double getWeight() {
        return weight;
    }

    // Setter for weight
    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Abstract method for calculating area
    public abstract double findArea();

    // Abstract method for calculating perimeter
    public abstract double findPerimeter();
}