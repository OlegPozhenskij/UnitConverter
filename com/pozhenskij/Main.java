package pozhenskij;

import pozhenskij.converters.BaseConverter;
import pozhenskij.exceptions.ConversionException;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printWelcomeMessage();

        while (true) {
            try {
                System.out.print("\nВведите команду (или 'exit' для выхода): ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) break;
                if (input.isEmpty()) continue;

                processCommand(input);

            } catch (ConversionException e) {
                System.out.println("Ошибка конвертации" + e.getMessage());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }

    private static void processCommand(String input) {
        String[] parts = input.split("\\s+");

        if (parts.length != 4) throw new ConversionException("Неверный формат.");

        String category = parts[0];
        double value = parseDouble(parts[1]);
        String fromUnitStr = parts[2];
        String toUnitStr = parts[3];

        BaseConverter<?> converter = ConverterFactory.createConverter(category);
        Object fromUnit = converter.parseUnit(fromUnitStr);
        Object toUnit = converter.parseUnit(toUnitStr);

        double result = invokeConvert(converter, value, fromUnit, toUnit);

        System.out.printf("%.2f %s = %.2f %s%n",
                value, fromUnit.toString().toUpperCase(),
                result, toUnit.toString().toUpperCase());
    }

    private static double invokeConvert(BaseConverter<?> converter, double value,
                                        Object fromUnit, Object toUnit) {
        try {
            var method = converter.getClass().getMethod("convert",
                    double.class, fromUnit.getClass(), toUnit.getClass());
            return (double) method.invoke(converter, value, fromUnit, toUnit);
        } catch (Exception e) {
            throw new ConversionException("Ошибка конвертации: " + e.getCause().getMessage());
        }
    }

    private static double parseDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            throw new ConversionException("Неверный числовой формат: " + str);
        }
    }

    private static void printWelcomeMessage() {
        System.out.println("Доступные категории: length, temperature, weight");
        System.out.println("Формат: category value from_unit to_unit");
        System.out.println("Пример: length 5 mile kilometer");
    }
}
