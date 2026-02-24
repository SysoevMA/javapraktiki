import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();

        StackOnQueue<Integer> intStack = new StackOnQueue<>();

        intStack.push(rand.nextInt(100));
        intStack.push(rand.nextInt(100));

        System.out.println("Первый элемент стека: " + intStack.top());
        System.out.println("Удаление первого элемента: " + intStack.pop());

        if (intStack.empty()) System.out.println("\nСтек пустой!\n");
        else System.out.println("\nСтек не пустой!\n");

        System.out.println("Находится в стеке: " + intStack.toString());
    }
}
