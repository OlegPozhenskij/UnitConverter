package pozhenskij;

import pozhenskij.converters.*;
import pozhenskij.exceptions.ConversionException;

public class ConverterFactory {
    public static BaseConverter<?> createConverter(String category) {
        return switch (category.toLowerCase()) {
            case "length" -> new LengthConverter();
            case "temperature" -> new TemperatureConverter();
            case "weight" -> new WeightConverter();
            default -> throw new ConversionException("Неизвестная категория: " + category);
        };
    }
}
