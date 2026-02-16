// Завдання 2
//Використовуючи IDEA, створіть проект із пакетом. Потрібно: Створити клас із ім'ям Rectangle. У тілі класу створити два
//поля, що описують довжини сторін double side1, double side2. Створити два методи, що обчислюють площу прямокутника -
//double areaCalculator (double side1, double side2) і периметр прямокутника - double perimeterCalculator (double side1, double side2).
//Написати програму, яка приймає від користувача довжини двох сторін прямокутника і виводить на екран периметр та площу.
import java.util.Scanner;

public class Main002 {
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
