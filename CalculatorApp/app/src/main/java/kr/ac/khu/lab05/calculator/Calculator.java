package kr.ac.khu.lab05.calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 사칙연산(The Four Basic Arithmetic Operations) 로직.
 * 화면(MainActivity)과 분리해 두어 JUnit 으로 바로 테스트할 수 있다.
 */
public class Calculator {

    public double add(double x, double y) {
        return x + y;
    }

    public double subtract(double x, double y) {
        return x - y;
    }

    public double multiply(double x, double y) {
        return x * y;
    }

    /** y 가 0 이면 ArithmeticException 을 던진다. 화면은 이를 받아 안내 메시지를 보여준다. */
    public double divide(double x, double y) {
        if (y == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return x / y;
    }

    /** 정수면 소수점 없이, 소수면 최대 6자리까지(뒤쪽 0 제거) 표시한다. */
    public static String format(double value) {
        BigDecimal bd = BigDecimal.valueOf(value).setScale(6, RoundingMode.HALF_UP).stripTrailingZeros();
        if (bd.signum() == 0) {
            return "0";
        }
        return bd.toPlainString();
    }
}
