//Завдання 5
//
//Використовуючи IDEA, створіть проєкт із пакетом. Потрібно: Створити клас з ім'ям Address. У тілі класу потрібно
//створити поля: index, country, city, street, house, apartment. Для кожного поля створити метод з двома методами
//доступу (get, set) Створити екземпляр класу Address. У поля екземпляра записати інформацію про поштову адресу.
//Виведіть на екран значення полів, що описують адресу.
public class Main005 {
    public static void main(String[] args) {
        Address address = new Address(07100, "Ucraine", "Slavutych", "Festivalna", (short) 14, (short) 708);

        System.out.println(address.toString());
    }
}
