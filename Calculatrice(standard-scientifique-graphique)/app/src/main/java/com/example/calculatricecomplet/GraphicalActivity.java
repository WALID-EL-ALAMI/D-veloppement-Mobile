package com.example.calculatricecomplet;



import android.os.Bundle;
import android.widget.TextView;

public class GraphicalActivity extends BaseActivity {

    private GraphView graphView;
    private TextView tvCurrentFunc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_graphical);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Calculatrice Graphique");
        }

        graphView = findViewById(R.id.graphView);
        tvCurrentFunc = findViewById(R.id.tvCurrentFunc);

        findViewById(R.id.btnFuncParabola).setOnClickListener(v -> {
            if (graphView != null) {
                graphView.setFunctionType(1);
                tvCurrentFunc.setText("Fonction courante : f(x) = x²");
            }
        });

        findViewById(R.id.btnFuncSin).setOnClickListener(v -> {
            if (graphView != null) {
                graphView.setFunctionType(2);
                tvCurrentFunc.setText("Fonction courante : f(x) = sin(x)");
            }
        });

        findViewById(R.id.btnFuncCos).setOnClickListener(v -> {
            if (graphView != null) {
                graphView.setFunctionType(3);
                tvCurrentFunc.setText("Fonction courante : f(x) = cos(x)");
            }
        });
    }
}