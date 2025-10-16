package pozhenskij.converters;

import pozhenskij.enums.TemperatureUnit;

public class TemperatureConverter extends BaseConverter<TemperatureUnit> {
    @Override
    public double convert(double value, TemperatureUnit fromUnit, TemperatureUnit toUnit) {
        if (fromUnit == toUnit) return value;

        double celsius = toCelsius(value, fromUnit);
        return fromCelsius(celsius, toUnit);
    }

    private double toCelsius(double value, TemperatureUnit fromUnit) {
        return switch (fromUnit) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32) * 5 / 9;
            case KELVIN -> value - 273.15;
        };
    }

    private double fromCelsius(double celsius, TemperatureUnit toUnit) {
        return switch (toUnit) {
            case CELSIUS -> celsius;
            case FAHRENHEIT -> celsius * 9 / 5 + 32;
            case KELVIN -> celsius + 273.15;
        };
    }

    @Override
    public TemperatureUnit parseUnit(String unitStr) {
        return TemperatureUnit.fromString(unitStr);
    }
}
