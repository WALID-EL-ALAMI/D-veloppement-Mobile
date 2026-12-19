package com.example.calculatricecomplet;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class StandardActivity extends BaseActivity {

    private TextView tvExpression, tvResult;
    private StringBuilder currentExpression = new StringBuilder();
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_standard);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Calculatrice Standard");
        }

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        setNumericListeners();
        setOperatorListeners();
    }

    private void setNumericListeners() {
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();

            // Si un résultat est déjà affiché, le clic sur un chiffre commence un nouveau calcul
            if (isResultDisplayed) {
                currentExpression.setLength(0);
                tvResult.setText("");
                isResultDisplayed = false;
            }

            currentExpression.append(text);
            tvExpression.setText(currentExpression.toString());
        };

        int[] numericIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        for (int id : numericIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperatorListeners() {
        View.OnClickListener operatorListener = v -> {
            Button b = (Button) v;
            String op = b.getText().toString();

            // Si un résultat était affiché, on continue le calcul à partir de ce résultat
            if (isResultDisplayed) {
                currentExpression.setLength(0);
                currentExpression.append(tvResult.getText().toString());
                tvResult.setText("");
                isResultDisplayed = false;
            }

            if (currentExpression.length() > 0) {
                char lastChar = currentExpression.charAt(currentExpression.length() - 1);
                if (isOperator(lastChar)) {
                    currentExpression.setCharAt(currentExpression.length() - 1, op.charAt(0));
                } else {
                    currentExpression.append(op);
                }
                tvExpression.setText(currentExpression.toString());
            }
        };

        int[] operatorIds = {R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};
        for (int id : operatorIds) {
            findViewById(id).setOnClickListener(operatorListener);
        }

        // Touche C : Tout effacer
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentExpression.setLength(0);
            tvExpression.setText("");
            tvResult.setText("");
            isResultDisplayed = false;
        });

        // Touche Backspace (Effacer le dernier caractère)
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (isResultDisplayed) {
                currentExpression.setLength(0);
                tvExpression.setText("");
                tvResult.setText("");
                isResultDisplayed = false;
            } else if (currentExpression.length() > 0) {
                currentExpression.deleteCharAt(currentExpression.length() - 1);
                tvExpression.setText(currentExpression.toString());
            }
        });

        // Touche Égal =
        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            if (currentExpression.length() > 0 && !isResultDisplayed) {
                double result = evaluateExpression(currentExpression.toString());
                
                if (result == (long) result) {
                    tvResult.setText(String.format("%d", (long) result));
                } else {
                    tvResult.setText(String.valueOf(result));
                }
                isResultDisplayed = true;
            }
        });
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private double evaluateExpression(String expr) {
        try {
            String[] tokens = expr.split("(?<=[-+*/])|(?=[-+*/])");
            if (tokens.length < 3) return Double.parseDouble(expr);

            double result = Double.parseDouble(tokens[0]);
            for (int i = 1; i < tokens.length - 1; i += 2) {
                String op = tokens[i];
                double nextVal = Double.parseDouble(tokens[i + 1]);

                switch (op) {
                    case "+": result += nextVal; break;
                    case "-": result -= nextVal; break;
                    case "*": result *= nextVal; break;
                    case "/": 
                        if (nextVal != 0) result /= nextVal;
                        else return 0;
                        break;
                }
            }
            return result;
        } catch (Exception e) {
            return 0;
        }
    }
}
