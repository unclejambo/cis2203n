package com.example.compoundinterestcalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText principalInput, rateInput, timeInput;
    Spinner compoundSpinner;
    RadioGroup timeUnitRadioGroup;
    RadioButton yearsRadioButton, monthsRadioButton;
    Button calculateButton, clearButton;
    TextView resultText;

    String[] compoundOptions = {
            "Annually",
            "Semi-Annually",
            "Quarterly",
            "Monthly",
            "Daily"
    };

    int[] compoundValues = {1, 2, 4, 12, 365};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        principalInput = findViewById(R.id.principalInput);
        rateInput = findViewById(R.id.rateInput);
        timeInput = findViewById(R.id.timeInput);
        compoundSpinner = findViewById(R.id.compoundSpinner);
        timeUnitRadioGroup = findViewById(R.id.timeUnitRadioGroup);
        yearsRadioButton = findViewById(R.id.yearsRadioButton);
        monthsRadioButton = findViewById(R.id.monthsRadioButton);
        calculateButton = findViewById(R.id.calculateButton);
        clearButton = findViewById(R.id.clearButton);
        resultText = findViewById(R.id.resultText);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                compoundOptions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        compoundSpinner.setAdapter(adapter);

        calculateButton.setOnClickListener(v -> calculateCompoundInterest());

        clearButton.setOnClickListener(v -> {
            principalInput.setText("");
            rateInput.setText("");
            timeInput.setText("");
            resultText.setText("");
            compoundSpinner.setSelection(0);
            yearsRadioButton.setChecked(true);
        });
    }

    private void calculateCompoundInterest() {

        String principalText = principalInput.getText().toString();
        String rateText = rateInput.getText().toString();
        String timeText = timeInput.getText().toString();

        if (principalText.isEmpty() || rateText.isEmpty() || timeText.isEmpty()) {
            Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        double principal = Double.parseDouble(principalText);
        double annualRate = Double.parseDouble(rateText);
        double enteredTime = Double.parseDouble(timeText);

        String selectedTimeUnit;
        double timeInYears;

        if (monthsRadioButton.isChecked()) {
            selectedTimeUnit = "Months";
            timeInYears = enteredTime / 12;
        } else {
            selectedTimeUnit = "Years";
            timeInYears = enteredTime;
        }

        int selectedIndex = compoundSpinner.getSelectedItemPosition();
        int n = compoundValues[selectedIndex];

        double r = annualRate / 100;

        double amount = principal * Math.pow((1 + r / n), n * timeInYears);
        double interest = amount - principal;

        String result =
                "Answer:\n" +
                        "A = ₱" + String.format("%,.2f", amount) + "\n\n" +

                        "A = P + I where\n" +
                        "P (principal) = ₱" + String.format("%,.2f", principal) + "\n" +
                        "I (interest) = ₱" + String.format("%,.2f", interest) + "\n\n" +

                        "Calculation Steps:\n" +
                        "First, convert R as a percent to r as a decimal\n" +
                        "r = R / 100\n" +
                        "r = " + annualRate + " / 100\n" +
                        "r = " + String.format("%.5f", r) + "\n\n" +

                        "Then solve the equation for A\n" +
                        "A = P(1 + r/n)^(nt)\n" +
                        "A = " + String.format("%,.2f", principal) +
                        "(1 + " + String.format("%.5f", r) + "/" + n + ")^(" +
                        n + " × " + String.format("%.2f", timeInYears) + ")\n\n" +

                        "Summary:\n" +
                        "The total amount accrued, principal plus interest, with compound interest on a principal of ₱" +
                        String.format("%,.2f", principal) +
                        " at a rate of " + annualRate + "% per year compounded " +
                        n + " time(s) per year over " + enteredTime + " " +
                        selectedTimeUnit.toLowerCase() + " is ₱" +
                        String.format("%,.2f", amount) + ".";

        resultText.setText(result);
    }
}