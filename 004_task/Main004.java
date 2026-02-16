//Використовуючи IDEA, створіть проєкт із пакетом. Створити клас Computer, створити масив об'єктів Computers розміром 5.
//Далі руками створити 5 екземплярів цього класу та записати на комп'ютер (використовуючи loop).
public class Main004 {
    public static void main(String[] args) {
        Computer[] computers = new Computer[5];
        Computer computer1 = new Computer("HP EliteBook 840 G8");
        Computer computer2 = new Computer("Dell Latitude 5420");
        Computer computer3 = new Computer("Lenovo ThinkPad T14");
        Computer computer4 = new Computer("Acer Extensa 15");
        Computer computer5 = new Computer("ASUS VivoBook");

        Computer[] temp = {computer1, computer2, computer3, computer4, computer5};

        for (int i = 0; i < computers.length; i++) {
            computers[i] = temp[i];
        }

        for (Computer pc : computers) {
            System.out.println(pc);
        }
    }
}
