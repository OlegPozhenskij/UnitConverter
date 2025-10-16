package pozhenskij.enums;

import pozhenskij.exceptions.ConversionException;

public enum TemperatureUnit {
    CELSIUS("celsius", "c"),
    FAHRENHEIT("fahrenheit", "f"),
    KELVIN("kelvin", "k");

    private final String[] names;

    TemperatureUnit(String... names) {
        this.names = names;
    }

    public static TemperatureUnit fromString(String unitStr) {
        for (TemperatureUnit unit : values()) {
            for (String name : unit.names) {
                if (name.equalsIgnoreCase(unitStr)) {
                    return unit;
                }
            }
        }
        throw new ConversionException("Неизвестная единица температуры: " + unitStr);
    }
}
