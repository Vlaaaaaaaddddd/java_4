package Third;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            printMenu();
            System.out.print("Выберите пункт: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Введите целое число от 1 до 4\n");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    Person person = createPersonFromInput(scanner);
                    if (person != null) {
                        printResults(person);
                    }
                }
                case 2 -> showAbout();
                case 3 -> showAuthor();
                case 4 -> System.out.println("Выход из программы");
                default -> System.out.println("Такого пункта нет в меню\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nМЕНЮ");
        System.out.println("1. Выполнить расчёт ИМТ");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
    }

    private static void showAbout() {
        System.out.println("\nПрограмма для расчёта индекса массы тела (ИМТ) с учётом возраста и уровня активности");
    }

    private static void showAuthor() {
        System.out.println("\nРазработчик: Худяков Влад Александрович" +
                            "\nГруппа: РИ-250932");
    }

    private static Person createPersonFromInput(Scanner scanner) {
        System.out.println("\nВыберите категорию:");
        System.out.println("1. Взрослый");
        System.out.println("2. Ребёнок");
        int type = readValidatedInt(scanner, "Ваш выбор: ");
        scanner.nextLine();

        System.out.print("Введите имя: ");
        String name = scanner.nextLine().trim();
        double weight = readValidatedDouble(scanner, "Введите вес в кг: ");
        double height = readValidatedDouble(scanner, "Введите рост в метрах: ");

        if (height > 10){
            height /= 100;
            System.out.println("Надеюсь, ты просто указал рост в см ;)");
        }

        try {
            if (type == 1) {
                scanner.nextLine();
                System.out.print("Введите уровень активности (низкий / средний / высокий): ");
                String activity = scanner.nextLine().trim();
                return new Adult(name, weight, height, activity);
            } else if (type == 2) {
                int age = readValidatedInt(scanner, "Введите возраст ребёнка (1–17 лет): ");
                return new Child(name, weight, height, age);
            } else {
                System.out.println("Ошибка: неизвестный тип профиля");
                return null;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания профиля: " + e.getMessage());
            return null;
        }
    }

    private static void printResults(Person person) {
        System.out.println("\nРезультаты расчёта:");
        System.out.println(person);
        System.out.println("Категория: " + person.getCategory()); // Полиморфный вызов
    }

    private static double readValidatedDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            if (!scanner.hasNextDouble()) {
                System.out.println("Введите корректное число");
                scanner.next();
                continue;
            }
            double val = scanner.nextDouble();
            if (val <= 0) {
                System.out.println("Значение должно быть строго больше нуля");
                continue;
            }
            return val;
        }
    }

    private static int readValidatedInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            if (!scanner.hasNextInt()) {
                System.out.println("Введите целое число");
                scanner.next();
                continue;
            }
            return scanner.nextInt();
        }
    }
}