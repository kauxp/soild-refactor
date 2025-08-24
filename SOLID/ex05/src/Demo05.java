public class Demo05 {
    static int areaAfterResize(Resizable shape, int width, int height) {
        shape.setWidth(width);
        shape.setHeight(height);
        if (shape instanceof IShape) {
            return ((IShape) shape).calculateArea();
        }
        throw new IllegalArgumentException("Shape must implement IShape");
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        Square square = new Square();

        System.out.println(areaAfterResize(rectangle, 5, 4)); 
        System.out.println(areaAfterResize(square, 4, 4));    
    }
}
