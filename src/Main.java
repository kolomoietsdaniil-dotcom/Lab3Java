import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n================ ГОЛОВНЕ МЕНЮ ================");
            System.out.println("1. Завдання 1 (Клас Goods)");
            System.out.println("2. Завдання 2 (Клас Cone)");
            System.out.println("3. Завдання 3 (Обробка матриці)");
            System.out.println("0. Вихід з програми");
            System.out.print("Оберіть номер завдання: ");


            if (!scanner.hasNextInt()) {
                System.out.println("Будь ласка, введіть число!");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // task1(scanner);
                    break;
                case 2:
                    //  task2(scanner);
                    break;
                case 3:
                    // task3(scanner);
                    break;
                case 0:
                    System.out.println("Роботу програми завершено.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний пункт меню! Спробуйте ще раз.");
            }
        }
    }

    void task1() {

    }

}

