public class RectangleDemo {
    public static void main(String[]args) {
        double length = 10.5;
        double width = 10.5;

        double area = length * width;
        double perimeter = 2 * (length + width);

        boolean isSquare = (length==width);

        System.out.println("Length :" + length);
        System.out.println("Width :" + width );
        System.out.println("Area :" + area);
        System.out.println("Perimeter :" + perimeter);
        System.out.println("Condition:" + isSquare);
    }
}