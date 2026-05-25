package example.btvn1;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle("Rectangle", 5, 3),
                new Circle("Circle", 4)
        };

        for (Shape s: shapes) {
            s.displayInfo();
            System.out.println("Diện tích: " + s.getArea());
            System.out.println("Chu vi: " + s.getPerimeter());
            Drawable d = (Drawable) s;
            d.draw();
        }
    }
}
