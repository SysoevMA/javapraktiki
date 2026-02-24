import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleHttpServer {
    public static void main(String[] args) throws IOException {
        // сервер на порту 44
        HttpServer server = HttpServer.create(new InetSocketAddress(44), 0);
        server.createContext("/calculate", new CalculateHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Сервер запущен на порту 44");
    }

    static class CalculateHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // параметры запроса
            String query = exchange.getRequestURI().getQuery();
            String[] params = query.split("&");
            Integer a = null;
            Integer b = null;
            String op = null;

            // Парсим параметры
            for (String param : params) {
                String[] pair = param.split("=");

                switch (pair[0]) {
                    case "a":
                        a = Integer.parseInt(pair[1]);
                        break;
                    case "b":
                        b = Integer.parseInt(pair[1]);
                        break;
                    case "op":
                        op = pair[1];
                        break;
                }
            }

            // Проверяем параметры
            if (a == null || b == null || op == null) {
                sendResponse(exchange, "Ошибка: Неверные параметры", 400);
                return;
            }

            int result;
            try {
                result = calculate(a, b, op);
            } catch (ArithmeticException ex) {
                sendResponse(exchange, "Ошибка: " + ex.getMessage(), 400);
                return;
            }

            // Возвращаем ответ клиенту
            sendResponse(exchange, String.valueOf(result), 200);
        }

        // Метод для выполнения операций
        private int calculate(int a, int b, String op) {
            switch (op) {
                case "+":
                    return a + b;
                case "-":
                    return a - b;
                case "*":
                    return a * b;
                case "/":
                    if (b == 0) throw new ArithmeticException("Деление на ноль");
                    return a / b;
                default:
                    throw new IllegalArgumentException("Неподдерживаемая операция");
            }
        }

        // Метод для отправки ответа
        private void sendResponse(HttpExchange exchange, String response, int statusCode) throws IOException {
            exchange.sendResponseHeaders(statusCode, response.getBytes().length);
            OutputStream outputStream = exchange.getResponseBody();
            outputStream.write(response.getBytes());
            outputStream.close();
        }
    }
}