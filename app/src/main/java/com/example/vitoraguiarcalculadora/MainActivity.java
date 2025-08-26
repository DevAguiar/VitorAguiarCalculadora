package com.example.vitoraguiarcalculadora;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Calculator calculator;
    private TextView tvDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        calculator = new Calculator();
        tvDisplay = findViewById(R.id.tvDisplay);

        setupNumberButtons();
        setupOperationButtons();
        setupFinancialButtons();
        setupEqualsButton();
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : numberButtonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String digit = ((Button) v).getText().toString();
                    calculator.appendDigit(digit);
                    updateDisplay();
                }
            });
        }

        Button btnDecimal = findViewById(R.id.btnDecimal);
        btnDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.addDecimalPoint();
                updateDisplay();
            }
        });
    }

    private void setupOperationButtons() {
        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.enter();
                calculator.performOperation("+");
                updateDisplay();
            }
        });

        Button btnSubtract = findViewById(R.id.btnSubtract);
        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.enter();
                calculator.performOperation("-");
                updateDisplay();
            }
        });

        Button btnMultiply = findViewById(R.id.btnMultiply);
        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.enter();
                calculator.performOperation("*");
                updateDisplay();
            }
        });

        Button btnDivide = findViewById(R.id.btnDivide);
        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.enter();
                calculator.performOperation("/");
                updateDisplay();
            }
        });

        Button btnEnter = findViewById(R.id.btnEnter);
        btnEnter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.enter();
                updateDisplay();
            }
        });

        Button btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.clear();
                updateDisplay();
            }
        });

        Button btnCHS = findViewById(R.id.btnCHS);
        btnCHS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.changeSign();
                updateDisplay();
            }
        });
    }

    private void setupFinancialButtons() {
        Button btnN = findViewById(R.id.btnN);
        btnN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.setN();
                updateDisplay();


                if (calculator.getFV() != null && calculator.getI() != null && calculator.getPV() != null) {
                    calculator.calculateN();
                    updateDisplay();
                }
            }
        });

        Button btnI = findViewById(R.id.btnI);
        btnI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.setI();
                updateDisplay();

                // Try to calculate if all variables are available
                if (calculator.getFV() != null && calculator.getN() != null && calculator.getPV() != null) {
                    calculator.calculateI();
                    updateDisplay();
                }
            }
        });

        Button btnPV = findViewById(R.id.btnPV);
        btnPV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.setPV();
                updateDisplay();

                // Try to calculate if all variables are available
                if (calculator.getFV() != null && calculator.getI() != null && calculator.getN() != null) {
                    calculator.calculatePV();
                    updateDisplay();
                }
            }
        });

        Button btnFV = findViewById(R.id.btnFV);
        btnFV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculator.setFV();
                updateDisplay();


                if (calculator.getPV() != null && calculator.getI() != null && calculator.getN() != null) {
                    calculator.calculateFV();
                    updateDisplay();
                }
            }
        });
    }

    private void setupEqualsButton() {
        Button btnEquals = findViewById(R.id.btnEquals);
        btnEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                calculator.enter();
                updateDisplay();
            }
        });
    }

    private void updateDisplay() {
        tvDisplay.setText(calculator.getDisplay());
    }
}