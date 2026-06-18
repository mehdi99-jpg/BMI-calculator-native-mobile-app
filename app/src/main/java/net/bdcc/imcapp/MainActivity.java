package net.bdcc.imcapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etHeight;
    private Button btnCalculateBMI;
    private TextView tvBMIValue, tvBMICategory;
    private ImageView ivBMIGraphic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Reference XML UI components
        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculateBMI = findViewById(R.id.btnCalculateBMI);
        tvBMIValue = findViewById(R.id.tvBMIValue);
        tvBMICategory = findViewById(R.id.tvBMICategory);
        ivBMIGraphic = findViewById(R.id.ivBMIGraphic);

        // 2. Set click listener to calculate BMI
        btnCalculateBMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBMI();
            }
        });
    }

    private void calculateBMI() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();

        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(this, "Please enter both weight and height", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double height = Double.parseDouble(heightStr);

            if (height <= 0 || weight <= 0) {
                Toast.makeText(this, "Values must be greater than zero", Toast.LENGTH_SHORT).show();
                return;
            }

            // Height fallback: if user entered height in cm (e.g. 175 instead of 1.75)
            if (height > 3.0) {
                height = height / 100.0;
            }

            // BMI Formula: Weight (kg) / Height (m) ^ 2
            double bmi = weight / (height * height);

            // Display formatted value
            tvBMIValue.setText(String.format("BMI: %.2f", bmi));

            // Classify BMI and set the matching drawable image
            if (bmi < 18.5) {
                tvBMICategory.setText("Category: Underweight (Maigre)");
                ivBMIGraphic.setImageResource(R.drawable.maigre);
            } else if (bmi < 25.0) {
                tvBMICategory.setText("Category: Normal");
                ivBMIGraphic.setImageResource(R.drawable.normal);
            } else if (bmi < 30.0) {
                tvBMICategory.setText("Category: Overweight (Surpoids)");
                ivBMIGraphic.setImageResource(R.drawable.surpoids);
            } else if (bmi < 35.0) {
                tvBMICategory.setText("Category: Obese (Obèse)");
                ivBMIGraphic.setImageResource(R.drawable.obese);
            } else {
                tvBMICategory.setText("Category: Severely Obese (Très Obèse)");
                ivBMIGraphic.setImageResource(R.drawable.t_obese);
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid inputs", Toast.LENGTH_SHORT).show();
        }
    }
}
