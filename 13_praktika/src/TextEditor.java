// Интерфейс Text
interface Text {
    void display();
}

// Базовый класс для простого текста
class SimpleText implements Text {
    private String content;

    public SimpleText(String content) {
        this.content = content;
    }

    @Override
    public void display() {
        System.out.print(content);
    }
}

// Абстрактный декоратор
abstract class TextDecorator implements Text {
    protected Text decoratedText;

    public TextDecorator(Text decoratedText) {
        this.decoratedText = decoratedText;
    }

    @Override
    public void display() {
        decoratedText.display();
    }
}

// Декоратор для жирного текста
class BoldTextDecorator extends TextDecorator {
    public BoldTextDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public void display() {
        System.out.print("**");
        super.display();
        System.out.print("**");
    }
}

// Декоратор для курсивного текста
class ItalicTextDecorator extends TextDecorator {
    public ItalicTextDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public void display() {
        System.out.print("*");
        super.display();
        System.out.print("*");
    }
}

// Декоратор для подчёркнутого текста
class UnderlineTextDecorator extends TextDecorator {
    public UnderlineTextDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public void display() {
        System.out.print("_");
        super.display();
        System.out.print("_");
    }
}
