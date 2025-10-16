package pozhenskij.converters;

import pozhenskij.enums.WeightUnit;
import pozhenskij.exceptions.ConversionException;

public class WeightConverter extends BaseConverter<WeightUnit> {
    @Override
    public double convert(double value, WeightUnit fromUnit, WeightUnit toUnit) {
        if (value < 0) throw new ConversionException("Масса не может быть отрицательной: " + value);

        double kilograms = value * fromUnit.getToKilogramFactor();
        return kilograms / toUnit.getToKilogramFactor();
    }

    @Override
    public WeightUnit parseUnit(String unitStr) {
        return WeightUnit.fromString(unitStr);
    }
}
