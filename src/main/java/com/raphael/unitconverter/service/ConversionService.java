package com.raphael.unitconverter.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ConversionService {
    private final Map<String, Double> lengthFactors = Map.of(
            "millimeter", 0.001,
            "centimeter", 0.01,
            "meter", 1.0,
            "kilometer", 1000.0,
            "inch", 0.0254,
            "foot", 0.3048,
            "yard", 0.9144,
            "mile", 1609.34
    );

    private final Map<String, Double> weightFactors = Map.of(
            "milligram", 0.000001,
            "gram", 0.001,
            "kilogram", 1.0,
            "ounce", 0.0283495,
            "pound", 0.453592
    );

    public double convertLength(double value, String fromUnit, String toUnit) {

        // Convert input to meters
        double valueInMeters = value * lengthFactors.get(fromUnit);

        // Convert meters to target unit
        return valueInMeters / lengthFactors.get(toUnit);
    }
    public double convertWeight(double value, String fromUnit, String toUnit) {

        double valueInKg = value * weightFactors.get(fromUnit);

        return valueInKg / weightFactors.get(toUnit);
    }

    public double convertTemperature(double value, String fromUnit, String toUnit) {

        double celsius;

        // Convert FROM input → Celsius
        switch (fromUnit) {
            case "celsius":
                celsius = value;
                break;

            case "fahrenheit":
                celsius = (value - 32) * 5.0 / 9.0;
                break;

            case "kelvin":
                celsius = value - 273.15;
                break;

            default:
                throw new IllegalArgumentException("Invalid fromUnit: " + fromUnit);
        }

        // Convert Celsius → target unit
        switch (toUnit) {
            case "celsius":
                return celsius;

            case "fahrenheit":
                return (celsius * 9.0 / 5.0) + 32;

            case "kelvin":
                return celsius + 273.15;

            default:
                throw new IllegalArgumentException("Invalid toUnit: " + toUnit);
        }
    }
}
