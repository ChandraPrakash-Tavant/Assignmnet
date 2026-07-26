public class CircleTest {

    public static void main(String[] args) {

        // Testing constructor with radius only
        Circle circle1 = new Circle(5.0);

        System.out.println("CIRCLE 1");
        System.out.println(circle1);

        System.out.println();

        // Testing constructor with radius, color and weight
        Circle circle2 = new Circle(
                10.0,
                "Blue",
                2.5
        );

        System.out.println("CIRCLE 2");
        System.out.println(circle2);

        System.out.println();

        // Testing getter methods
        System.out.println("TESTING GETTER METHODS");
        System.out.println("----------------------");
        System.out.println("Circle 2 radius: " + circle2.getRadius());
        System.out.println("Circle 2 color : " + circle2.getColor());
        System.out.println("Circle 2 weight: " + circle2.getWeight());

        System.out.println();

        // Testing setter methods
        circle2.setRadius(7.0);
        circle2.setColor("Red");
        circle2.setWeight(3.0);

        System.out.println("CIRCLE 2 AFTER MODIFICATION");
        System.out.println(circle2);

        System.out.println();

        // Testing area and perimeter methods separately
        System.out.println("TESTING CALCULATION METHODS");
        System.out.println("---------------------------");
        System.out.println("Area      : " + circle2.findArea());
        System.out.println("Perimeter : " + circle2.findPerimeter());
    }
}