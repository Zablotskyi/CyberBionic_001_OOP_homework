//Завдання 3
//Використовуючи IDEA, створіть проект із пакетом. Потрібно: Створити клас Book (Main). Створити класи Title, Author та
//Content, кожен з яких повинен містити одне рядкове поле та метод void show(). Реалізуйте можливість додавання до книги
//назви книги, імені автора та змісту. Виведіть на екран за допомогою методу show() назву книги, ім'я автора та Зміст.
public class Main003 {
    public static void main(String[] args) {
        Title title = new Title("Head First Java");
        Author author = new Author("Кеті Сьєра");
        Content content = new Content("Ця книга про програмування на Java");
        Book book = new Book(title, author, content);

        book.show();
    }
}
