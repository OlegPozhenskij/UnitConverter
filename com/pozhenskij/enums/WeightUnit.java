package pozhenskij.enums;

import pozhenskij.exceptions.ConversionException;

public enum WeightUnit {
    KILOGRAM(1.0, "kilogram", "kg"),
    POUND(0.453592, "pound", "lb"),
    OUNCE(0.0283495, "ounce", "oz");

    private final double toKilogramFactor;
    private final String[] names;

    WeightUnit(double toKilogramFactor, String... names) {
        this.toKilogramFactor = toKilogramFactor;
        this.names = names;
    }

    public double getToKilogramFactor() {
        return toKilogramFactor;
    }

    public static WeightUnit fromString(String unitStr) {
        for (WeightUnit unit : values()) {
            for (String name : unit.names) {
                if (name.equalsIgnoreCase(unitStr)) {
                    return unit;
                }
            }
        }
        throw new ConversionException("Неизвестная единица массы: " + unitStr);
    }
}
