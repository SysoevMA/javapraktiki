public class TestTextEditor {
    public static void main(String[] args) {
        Text simpleText = new SimpleText("Hello, World!");

        Text boldText = new BoldTextDecorator(simpleText);
        Text italicText = new ItalicTextDecorator(boldText);
        Text underlineText = new UnderlineTextDecorator(italicText);

        System.out.println("Обычный текст:");
        simpleText.display();

        System.out.println("\nЖирный текст:");
        boldText.display();

        System.out.println("\nКурсивный жирный текст:");
        italicText.display();

        System.out.println("\nПодчеркнутый курсивный жирный текст:");
        underlineText.display();
    }
}
