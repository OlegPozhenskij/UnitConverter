package pozhenskij.converters;

public abstract class BaseConverter<T> {
    public abstract double convert(double value, T fromUnit, T toUnit);
    public abstract T parseUnit(String unitStr);
}
