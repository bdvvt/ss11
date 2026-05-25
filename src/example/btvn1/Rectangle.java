package example.btvn1;

public class Rectangle extends Shape implements Drawable {
    double width;
    double height;

    public Rectangle(String name, double height, double width) {
        super(name);
        this.height = height;
        this.width = width;
    }

    @Override
    double getArea() {
        return width * height;
    }

    @Override
    double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Vẽ hình chữ nhật");
    }
}
