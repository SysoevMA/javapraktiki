import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] months = {"Январь", "Февраль", "Март", "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};
        int[] daysOfMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Введите число:");

            if (scanner.hasNextInt()) {
                int month = scanner.nextInt();

                try {
                    if (month == 2) {
                        System.out.println("Вы выбрали февраль. Укажите год: ");
                        if (scanner.hasNextInt()) {
                            int year = scanner.nextInt();
                            if (isLeapYear(year)) {
                                System.out.println("Месяц: " + months[month - 1]);
                                System.out.println("Дней: 29 (Високосный год)");
                            } else {
                                System.out.println("Месяц: " + months[month - 1]);
                                System.out.println("Дней: 28 (Не високосный год)");
                            }
                        } else {
                            System.out.println("Неверный ввод");
                            scanner.next();
                        }
                    } else {
                        System.out.println("Месяц: " + months[month - 1]);
                        System.out.println("Дней: " + daysOfMonth[month - 1]);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Неверное число");
                }
            } else {
                System.out.println("Неверный ввод");
                scanner.next();
            }
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
    }
}