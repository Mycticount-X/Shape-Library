package master;

import java.util.ArrayList;

public class Library {
    private ArrayList<Circle> circles;
    private ArrayList<Rectangle> rectangles;

    public Library() {
        circles = new ArrayList<>();
        rectangles = new ArrayList<>();
    }

    public int circleCount() {
        return circles.size();
    }

    public int rectangleCount() {
        return rectangles.size();
    }

    public void addCircle(Circle circle) {
        circles.add(circle);
    }

    public void addRectangle(Rectangle rectangle) {
        rectangles.add(rectangle);
    }

    public boolean removeCircle(String circleName) {
        return circles.removeIf(circle -> circle.getName().equals(circleName));
    }

    public boolean removeRectangle(String rectangleName) {
        return rectangles.removeIf(rectangle -> rectangle.getName().equals(rectangleName));
    }

    public Circle findCircle(String circleName) {
        for (Circle circle : circles) {
            if (circle.getName().equals(circleName)) {
                return circle;
            }
        }
        return null;
    }

    public Rectangle findRectangle(String rectangleName) {
        for (Rectangle rectangle : rectangles) {
            if (rectangle.getName().equals(rectangleName)) {
                return rectangle;
            }
        }
        return null;
    }

    public void viewCircles() {
        if (circles.isEmpty()) {
            System.out.println("(!) No circles in the library.");
            return;
        }

        System.out.println("Circles Library");
        System.out.println("======================================================");
        System.out.println("| Name                      | Radius    | Area       |");
        System.out.println("======================================================");
        for (Circle circle : circles) {
            System.out.printf("| %-25s | %-9.2f | %-10.2f |\n", circle.getName(), circle.getRadius(), circle.area());
        }
        System.out.println("======================================================");
    }

    public void viewRectangles() {
        if (rectangles.isEmpty()) {
            System.out.println("(!) No rectangles in the library.");
            return;
        }

        System.out.println("Rectangles Library");
        System.out.println("==================================================================");
        System.out.println("| Name                      | Width     | Height    | Area       |");
        System.out.println("==================================================================");
        for (Rectangle rectangle : rectangles) {
            System.out.printf("| %-25s | %-9.2f | %-9.2f | %-10.2f |\n", rectangle.getName(), rectangle.getWidth(), rectangle.getHeight(), rectangle.area());
        }
        System.out.println("==================================================================");
    }

}
