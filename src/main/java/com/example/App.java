package com.example;

import java.util.Locale;

/**
 * Точка входа CLI-калькулятора.
 *
 * <pre>
 * java -jar java-app-1.0.0.jar add 2 3
 * </pre>
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            printUsage();
            System.exit(2);
        }

        String operation = args[0].toLowerCase(Locale.ROOT);
        try {
            double a = Double.parseDouble(args[1]);
            double b = Double.parseDouble(args[2]);
            double result = switch (operation) {
                case "add", "+" -> Calc.add(a, b);
                case "sub", "-" -> Calc.subtract(a, b);
                case "mul", "*" -> Calc.multiply(a, b);
                case "div", "/" -> Calc.divide(a, b);
                default -> throw new IllegalArgumentException("неизвестная операция: " + args[0]);
            };
            System.out.printf(Locale.ROOT, "%.4f %s %.4f = %.4f%n", a, symbol(operation), b, result);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: аргументы должны быть числами");
            System.exit(1);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }

    private static String symbol(String operation) {
        return switch (operation) {
            case "add", "+" -> "+";
            case "sub", "-" -> "-";
            case "mul", "*" -> "*";
            case "div", "/" -> "/";
            default -> "?";
        };
    }

    private static void printUsage() {
        System.out.println("Использование: java -jar java-app-1.0.0.jar <операция> <a> <b>");
        System.out.println("Операции: add (+), sub (-), mul (*), div (/)");
        System.out.println("Пример: java -jar java-app-1.0.0.jar add 2 3");
    }
}
