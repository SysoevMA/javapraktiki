import java.util.Scanner;

public class zadanie2 {
    public static void main(String[] args) {
        final double ROUBLES_PER_YUAN = 11.91;
        int yuan;
        double roubles;
        int digit;

        Scanner input = new Scanner(System.in);

        System.out.print("Введите сумму в юанях: ");
        yuan = input.nextInt();

        roubles = ROUBLES_PER_YUAN * yuan;
        digit = yuan % 10;

        if (digit == 1) {
            System.out.println(yuan + " китайский юань = " + roubles + " рублей.");
        } else if (digit == 2 || digit == 3 || digit == 4) {
            System.out.println(yuan + " китайских юаня = " + roubles + " рублей.");
        } else {
            System.out.println(yuan + " китайских юаней = " + roubles + " рублей.");
        }

    }
}