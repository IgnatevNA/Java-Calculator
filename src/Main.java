import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Считываем первый операнд
        System.out.print("Введите первое число: ");
        double operand1 = scanner.nextDouble();

        // 2. Считываем операцию (первый символ строки)
        System.out.print("Введите операцию (+, -, *, /): ");
        char operation = scanner.next().charAt(0);

        // 3. Считываем второй операнд
        System.out.print("Введите второе число: ");
        double operand2 = scanner.nextDouble();

        // Переменная для хранения результата.
        // Инициализируем первым операндом — это гарантирует,
        // что при делении на ноль результат "не изменится".
        double result = operand1;

        // 4. Выполняем операцию через switch
        switch (operation) {
            case '+':
                result = operand1 + operand2;
                System.out.println("Результат: " + result);
                break;
            case '-':
                result = operand1 - operand2;
                System.out.println("Результат: " + result);
                break;
            case '*':
                result = operand1 * operand2;
                System.out.println("Результат: " + result);
                break;
            case '/':
                if (operand2 == 0) {
                    System.out.println("Ошибка: деление на ноль!");
                } else {
                    result = operand1 / operand2;
                    System.out.println("Результат: " + result);
                }
                break;
            default:
                System.out.println("Ошибка: неизвестная операция '" + operation + "'");
        }

        scanner.close();
    }
}