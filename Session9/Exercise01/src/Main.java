public class Main {
    public static void main(String[] args) {

        Rectangle rect = new Rectangle(5, 3);

        double area = rect.getArea();
        double perimeter = rect.getPerimeter();

        System.out.println("Diện tích: " + area);
        System.out.println("Chu vi: " + perimeter);

        rect.printInfo();
    }
}