package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalcTest {

    @Test
    @DisplayName("Сложение положительных чисел")
    void addsNumbers() {
        assertEquals(5.0, Calc.add(2, 3), 1e-9);
    }

    @Test
    @DisplayName("Вычитание")
    void subtractsNumbers() {
        assertEquals(-1.0, Calc.subtract(2, 3), 1e-9);
    }

    @Test
    @DisplayName("Умножение")
    void multipliesNumbers() {
        assertEquals(6.0, Calc.multiply(2, 3), 1e-9);
    }

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({"6, 3, 2", "-9, 3, -3", "1, 4, 0.25"})
    @DisplayName("Деление")
    void dividesNumbers(double a, double b, double expected) {
        assertEquals(expected, Calc.divide(a, b), 1e-9);
    }

    @Test
    @DisplayName("Деление на ноль бросает исключение")
    void throwsOnDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> Calc.divide(1, 0));
    }

    @Test
    @DisplayName("Работа с отрицательными и дробными числами")
    void worksWithNegativeAndFractionalNumbers() {
        assertEquals(-2.5, Calc.add(-5, 2.5), 1e-9);
    }
}
