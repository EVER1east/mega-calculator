package com.example.percentcalculator;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText numberInput = findViewById(R.id.numberInput);
        EditText percentInput = findViewById(R.id.percentInput);
        Button calculateButton = findViewById(R.id.calculateButton);
        TextView resultText = findViewById(R.id.resultText);

        calculateButton.setOnClickListener(view -> {
            String numberText = numberInput.getText().toString().trim().replace(',', '.');
            String percentText = percentInput.getText().toString().trim().replace(',', '.');

            if (numberText.isEmpty() || percentText.isEmpty()) {
                resultText.setText("Заповніть обидва поля");
                return;
            }

            try {
                double number = Double.parseDouble(numberText);
                double percent = Double.parseDouble(percentText);
                double result = number * percent / 100;

                resultText.setText(String.format(
                        Locale.getDefault(), "Результат: %.2f", result
                ));
            } catch (NumberFormatException e) {
                resultText.setText("Введіть коректні числа");
            }
        });
    }
}