package kr.ac.khu.lab05.calculator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Before;
import org.junit.Test;

/**
 * 사칙연산 로직 단위 테스트 (Part 1 의 test_FourBasicOpt.py 와 같은 케이스를 Java/JUnit 으로 옮김).
 * 실제 코드(Calculator)보다 먼저 작성한 테스트다.
 */
public class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calc;

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void add_01() {
        assertEquals(110, calc.add(100, 10), DELTA);
    }

    @Test
    public void add_02() {
        assertEquals(90, calc.add(100, -10), DELTA);
    }

    @Test
    public void subtract_01() {
        assertEquals(90, calc.subtract(100, 10), DELTA);
    }

    @Test
    public void subtract_02() {
        assertEquals(110, calc.subtract(100, -10), DELTA);
    }

    @Test
    public void multiply_01() {
        assertEquals(1000, calc.multiply(100, 10), DELTA);
    }

    @Test
    public void multiply_02() {
        assertEquals(100, calc.multiply(100, 1), DELTA);
    }

    @Test
    public void divide_01() {
        assertEquals(10, calc.divide(100, 10), DELTA);
    }

    @Test
    public void divide_decimal() {
        assertEquals(2.5, calc.divide(5, 2), DELTA);
    }

    @Test
    public void divide_by_zero_throws() {
        // 앱에서는 0으로 나누면 결과 대신 안내 메시지를 보여주기 위해 예외로 알린다.
        assertThrows(ArithmeticException.class, () -> calc.divide(100, 0));
    }

    @Test
    public void format_integer_result_without_decimal_point() {
        assertEquals("110", Calculator.format(110.0));
        assertEquals("-90", Calculator.format(-90.0));
    }

    @Test
    public void format_decimal_result() {
        assertEquals("2.5", Calculator.format(2.5));
        assertEquals("0.333333", Calculator.format(1.0 / 3.0));
    }
}
