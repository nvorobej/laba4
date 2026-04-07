import task1.ParkingLot;
import task2.BracketChecker;
import task3.MusicManagerMenu;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №4");
        System.out.println("=========================================");
        System.out.println("1. Задание 1: Автостоянка (массивы)");
        System.out.println("2. Задание 2: Проверка скобок (Stack)");
        System.out.println("3. Задание 3: Музыкальная коллекция");
        System.out.println("0. Выход");
        System.out.print("Выберите задание: ");

        int choice = Integer.parseInt(SCANNER.nextLine());

        if (choice == 1) {
            runParkingLot();
        } else if (choice == 2) {
            runBracketChecker();
        } else if (choice == 3) {
            MusicManagerMenu.main(new String[0]);
        } else if (choice == 0) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Неверный выбор!");
        }
    }

    private static void runParkingLot() {
        System.out.print("Введите количество мест на стоянке: ");
        int size = Integer.parseInt(SCANNER.nextLine());
        ParkingLot parking = new ParkingLot(size);

        while (true) {
            System.out.println("\n=== АВТОСТОЯНКА ===");
            System.out.println("1. Приезд машины");
            System.out.println("2. Отъезд (по номеру)");
            System.out.println("3. Отъезд (по месту)");
            System.out.println("4. Показать состояние");
            System.out.println("5. Выход");
            System.out.print("Выбор: ");

            int choice = Integer.parseInt(SCANNER.nextLine());

            if (choice == 1) {
                System.out.print("Номер машины: ");
                String car = SCANNER.nextLine();
                System.out.print("Желаемое место (0-" + (size - 1) + "): ");
                int place = Integer.parseInt(SCANNER.nextLine());
                parking.arrive(car, place);
            } else if (choice == 2) {
                System.out.print("Номер машины: ");
                parking.leave(SCANNER.nextLine());
            } else if (choice == 3) {
                System.out.print("Номер места: ");
                parking.leaveByPlace(Integer.parseInt(SCANNER.nextLine()));
            } else if (choice == 4) {
                parking.showStatus();
                System.out.println("Свободно: " + parking.getFreeSpaces());
            } else if (choice == 5) {
                break;
            } else {
                System.out.println("Неверный выбор!");
            }
        }
    }

    private static void runBracketChecker() {
        while (true) {
            System.out.println("\n=== ПРОВЕРКА СКОБОК ===");
            System.out.println("1. Ввести строку");
            System.out.println("2. Демонстрация");
            System.out.println("3. Выход");
            System.out.print("Выбор: ");

            int choice = Integer.parseInt(SCANNER.nextLine());

            if (choice == 1) {
                System.out.print("Введите строку со скобками: ");
                String input = SCANNER.nextLine();
                boolean result = BracketChecker.checkBrackets(input);
                System.out.println("Результат: " + (result ? "ВЕРНО" : "НЕВЕРНО"));
            } else if (choice == 2) {
                BracketChecker.demo();
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Неверный выбор!");
            }
        }
    }
}