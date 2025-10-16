package pozhenskij.enums;

import pozhenskij.exceptions.ConversionException;

public enum LengthUnit {
    METER(1.0, "meter", "m"),
    KILOMETER(1000.0, "kilometer", "km"),
    MILE(1609.34, "mile", "mi");

    private final double toMeterFactor;
    private final String[] names;

    LengthUnit(double toMeterFactor, String... names) {
        this.toMeterFactor = toMeterFactor;
        this.names = names;
    }

    public double getToMeterFactor() {
        return toMeterFactor;
    }

    public static LengthUnit fromString(String unitStr) {
        for (LengthUnit unit : values()) {
            for (String name : unit.names) {
                if (name.equalsIgnoreCase(unitStr)) {
                    return unit;
                }
            }
        }
        throw new ConversionException("Неизвестная единица длины: " + unitStr);
    }
}
