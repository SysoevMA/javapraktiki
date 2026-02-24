public class Restaurant {
    public static void main(String[] args) {
        Order order1 = new Order.OrderBuilder()
                .setMainDish("Стейк")
                .setSideDish("Картофель фри")
                .setDrink("Вино")
                .setDessert("Тирамису")
                .build();

        Order order2 = new Order.OrderBuilder()
                .setMainDish("Салат Цезарь")
                .setDrink("Лимонад")
                .setDessert("Мороженое")
                .build();

        System.out.println(order1);
        System.out.println(order2);
    }
}