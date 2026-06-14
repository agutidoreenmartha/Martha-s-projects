public class ShapesDemo {

    public static void printAreas(Shape[] shapes) {
        System.out.println("===== AREAS =====");
        for (Shape shape : shapes) {
            System.out.println(shape.toString() + " => Area: " + String.format("%.2f", shape.getArea()));
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            if (shape.getArea() > largest.getArea()) {
                largest = shape;
            }
        }
        return largest;
    }

    // main method
    public static void main(String[] args) {

        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5, "red", true);
        shapes[1] = new Rectangle(4, 6, "blue", false);
        shapes[2] = new Triangle(3, 4, 5, "green", true);

        printAreas(shapes);

        System.out.println("\n===== LARGEST SHAPE =====");
        Shape big = largest(shapes);
        System.out.println("Largest: " + big);

        System.out.println("\n===== AFTER RESIZE (factor=2) =====");
        shapes[0].resize(2);
        shapes[1].resize(2);
        shapes[2].resize(2);
        printAreas(shapes);

        System.out.println(
            "\n===== INVALID SHAPE TEST =====");
        try {
            Triangle invalid = new Triangle(1, 2, 10);
        } catch (InvalidShapeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }
}
