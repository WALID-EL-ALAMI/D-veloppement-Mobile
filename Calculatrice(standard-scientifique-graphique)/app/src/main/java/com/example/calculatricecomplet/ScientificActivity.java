package com.example.calculatricecomplet;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ScientificActivity extends BaseActivity {

    private TextView tvExpression, tvResult;
    private StringBuilder expression = new StringBuilder();
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scientific);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Calculatrice Scientifique");
        }

        tvExpression = findViewById(R.id.tvExpressionSci);
        tvResult = findViewById(R.id.tvResultSci);

        setupListeners();
    }

    private void setupListeners() {
        View.OnClickListener clickListener = v -> {
            Button b = (Button) v;
            String text = b.getText().toString();

            if (isResultDisplayed) {
                expression.setLength(0);
                tvResult.setText("");
                isResultDisplayed = false;
            }

            if (text.equals("sin") || text.equals("cos") || text.equals("tan") || text.equals("√")) {
                expression.append(text).append("(");
            } else {
                expression.append(text);
            }
            tvExpression.setText(expression.toString());
        };

        int[] ids = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
                R.id.btnSin, R.id.btnCos, R.id.btnTan, R.id.btnSqrt, R.id.btnPow,
                R.id.btnOpenP, R.id.btnCloseP
        };

        for (int id : ids) {
            findViewById(id).setOnClickListener(clickListener);
        }

        findViewById(R.id.btnClearSci).setOnClickListener(v -> {
            expression.setLength(0);
            tvExpression.setText("");
            tvResult.setText("");
            isResultDisplayed = false;
        });

        findViewById(R.id.btnEqualSci).setOnClickListener(v -> {
            if (expression.length() > 0 && !isResultDisplayed) {
                try {
                    double res = evaluateScientific(expression.toString());
                    if (Double.isNaN(res) || Double.isInfinite(res)) {
                        tvResult.setText("Erreur");
                    } else {
                        if (res == (long) res) {
                            tvResult.setText(String.format("%d", (long) res));
                        } else {
                            tvResult.setText(String.valueOf(res));
                        }
                    }
                    isResultDisplayed = true;
                } catch (Exception e) {
                    tvResult.setText("Erreur");
                }
            }
        });
    }

    // Évaluateur mathématique robuste pour les expressions scientifiques
    private double evaluateScientific(final String str) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() {
                ch = (++pos < str.length()) ? str.charAt(pos) : -1;
            }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) {
                    nextChar();
                    return true;
                }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Caractère inattendu: " + (char) ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor();
                    else if (eat('/')) {
                        double divisor = parseFactor();
                        if (divisor == 0) throw new ArithmeticException("Division par zéro");
                        x /= divisor;
                    }
                    else return x;
                }
            }

            double parseFactor() {
                double x = parseBase();
                if (eat('^')) {
                    x = Math.pow(x, parseBase());
                }
                return x;
            }

            double parseBase() {
                if (eat('+')) return parseBase();
                if (eat('-')) return -parseBase();

                double x;
                int startPos = pos;
                if (eat('(')) {
                    x = parseExpression();
                    eat(')');
                } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, pos));
                } else if (ch == '√' || (ch >= 'a' && ch <= 'z')) {
                    boolean isSqrt = (ch == '√');
                    if (isSqrt) nextChar();
                    else {
                        while (ch >= 'a' && ch <= 'z') nextChar();
                    }
                    String func = isSqrt ? "sqrt" : str.substring(startPos, pos);

                    if (eat('(')) {
                        x = parseExpression();
                        eat(')');
                    } else {
                        x = parseBase();
                    }

                    if (func.equals("sin")) x = Math.sin(Math.toRadians(x));
                    else if (func.equals("cos")) x = Math.cos(Math.toRadians(x));
                    else if (func.equals("tan")) x = Math.tan(Math.toRadians(x));
                    else if (func.equals("sqrt")) x = Math.sqrt(x);
                    else throw new RuntimeException("Fonction inconnue: " + func);
                } else {
                    throw new RuntimeException("Caractère inattendu");
                }

                return x;
            }
        }.parse();
    }
}