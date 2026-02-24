import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        MyStackSequel<String> strings = new MyStackSequel<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Введите 5 строк: ");
        for (int i = 0; i < 5; i++) strings.push(input.nextLine());

        while(!strings.isEmpty()) {
            System.out.println(strings.pop());
        }

        //------------------------------------
        MyStack<String> stringsNew = new MyStack<>();
        for (int i = 0; i < 5; i++) stringsNew.push(String.valueOf(i));

        MyStack<String> stringsClone = stringsNew.clone();

        while(!stringsClone.isEmpty()) {
            System.out.println(stringsClone.pop());
        }
    }
}
