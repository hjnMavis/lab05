package kr.ac.khu.lab05.calculator;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;

/** 화면 담당. 계산 자체는 테스트가 끝난 Calculator 에 맡긴다. */
public class MainActivity extends Activity {

    private final Calculator calculator = new Calculator();

    private EditText etFirst;
    private EditText etSecond;
    private TextView tvExpression;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etFirst = findViewById(R.id.etFirst);
        etSecond = findViewById(R.id.etSecond);
        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        findViewById(R.id.btnAdd).setOnClickListener(v -> calculate('+'));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> calculate('−'));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> calculate('×'));
        findViewById(R.id.btnDivide).setOnClickListener(v -> calculate('÷'));
        findViewById(R.id.btnClear).setOnClickListener(v -> clear());
    }

    private void calculate(char op) {
        hideKeyboard();
        String a = etFirst.getText().toString().trim();
        String b = etSecond.getText().toString().trim();
        if (a.isEmpty() || b.isEmpty()) {
            showError(null, getString(R.string.error_empty));
            return;
        }

        double x;
        double y;
        try {
            x = Double.parseDouble(a);
            y = Double.parseDouble(b);
        } catch (NumberFormatException e) {
            showError(null, getString(R.string.error_invalid));
            return;
        }

        String expression = Calculator.format(x) + " " + op + " " + Calculator.format(y) + " =";
        try {
            double result;
            switch (op) {
                case '+': result = calculator.add(x, y); break;
                case '−': result = calculator.subtract(x, y); break;
                case '×': result = calculator.multiply(x, y); break;
                default:  result = calculator.divide(x, y); break;
            }
            showResult(expression, Calculator.format(result));
        } catch (ArithmeticException e) {
            showError(expression, getString(R.string.error_divide_by_zero));
        }
    }

    private void showResult(String expression, String value) {
        tvExpression.setText(expression);
        tvResult.setText(value);
        tvResult.setTextColor(getColor(R.color.ink));
        tvResult.setTextSize(TypedValue.COMPLEX_UNIT_SP, 44);
    }

    private void showError(String expression, String message) {
        tvExpression.setText(expression == null ? "" : expression);
        tvResult.setText(message);
        tvResult.setTextColor(getColor(R.color.error));
        tvResult.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22);
    }

    private void clear() {
        etFirst.setText("");
        etSecond.setText("");
        tvExpression.setText("");
        tvResult.setText(R.string.result_placeholder);
        tvResult.setTextColor(getColor(R.color.ink_muted));
        tvResult.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        etFirst.requestFocus();
    }

    private void hideKeyboard() {
        View focus = getCurrentFocus();
        if (focus != null) {
            InputMethodManager imm = getSystemService(InputMethodManager.class);
            imm.hideSoftInputFromWindow(focus.getWindowToken(), 0);
            focus.clearFocus();
        }
    }
}
