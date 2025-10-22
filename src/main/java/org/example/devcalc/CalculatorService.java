package org.example.devcalc;

public class CalculatorService {

    public static double add(double a, double b) {
        validarNumeros(a, b);
        return a + b;
    }

    public static double subtract(double a, double b) {
        validarNumeros(a, b);
        return a - b;
    }

    public static double multiply(double a, double b) {
        validarNumeros(a, b);
        return a * b;
    }

    public static double divide(double a, double b) {
        validarNumeros(a, b);
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida.");
        }
        return a / b;
    }

    private static void validarNumeros(double a, double b) {
        if (Double.isNaN(a) || Double.isNaN(b)) {
            throw new IllegalArgumentException("Os valores não podem ser NaN (não numéricos).");
        }
    }
}
