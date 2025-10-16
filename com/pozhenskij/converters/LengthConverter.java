package pozhenskij.converters;

import pozhenskij.enums.LengthUnit;
import pozhenskij.exceptions.ConversionException;

public class LengthConverter extends BaseConverter<LengthUnit> {
    @Override
    public double convert(double value, LengthUnit fromUnit, LengthUnit toUnit) {
        if (value < 0) throw new ConversionException("Длина не может быть отрицательной: " + value);

        double meters = value * fromUnit.getToMeterFactor();
        return meters / toUnit.getToMeterFactor();
    }

    @Override
    public LengthUnit parseUnit(String unitStr) {
        return LengthUnit.fromString(unitStr);
    }
}
