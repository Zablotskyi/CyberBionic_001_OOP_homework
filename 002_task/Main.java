import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Введіть першу сторону трикутника: ");
        rectangle.setSide1(scanner.nextDouble());
        System.out.println("Введіть другу сторону трикутника: ");
        rectangle.setSide2(scanner.nextDouble());
        System.out.println("Введіть кут між ними: ");
        rectangle.setAngleBetweenTwoSidesOfTreangle(scanner.nextInt());

        System.out.println("Площа трикутника: " + rectangle.areaCalculator(rectangle.getSide1(), rectangle.getSide2()));
        System.out.println("Периметр трикутника: " + rectangle.perimeterCalculator(rectangle.getSide1(), rectangle.getSide2()));
    }
}
