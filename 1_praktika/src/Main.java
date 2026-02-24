import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final int SMS_PER_METER = 100;  // 1 метр содержит 100 см
        double weight, height, bmi;
        Scanner input = new Scanner(System.in);

        System.out.print("Введите вес в килограммах: ");
        weight = input.nextDouble();

        System.out.print("Введите рост в сантиметрах: ");
        height = input.nextDouble();

        bmi = weight / (height/ SMS_PER_METER) / (height/ SMS_PER_METER);
        bmi = Math.round(bmi * 100.0) / 100.0;

        System.out.println("BMI равен " + bmi);
        if (bmi < 18.5)
            System.out.println("Недостаточный вес");
        else if (bmi < 25)
            System.out.println("Норма");
        else if (bmi < 30)
            System.out.println("Избыточный вес");
        else
            System.out.println("Ожирение");
    }
}

