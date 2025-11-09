package com.truonnha.pizzacalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText numPizzaLabel;

    private RadioButton smallRadioButton;
    private RadioButton mediumRadioButton;
    private RadioButton largeRadioButton;
    private RadioButton extralargeRadioButton;

    private CheckBox[] toppings;

    private TextView costTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        numPizzaLabel = findViewById(R.id.numPizzaLabel);

        smallRadioButton = findViewById(R.id.radioSmallText);
        mediumRadioButton = findViewById(R.id.radioMediumText);
        largeRadioButton = findViewById(R.id.radioLargeText);
        extralargeRadioButton = findViewById(R.id.radioExtraLargeText);

        toppings = new CheckBox[] {
                findViewById(R.id.checkBaconText),
                findViewById(R.id.checkBanPepText),
                findViewById(R.id.checkChickenText),
                findViewById(R.id.checkBeefText),
                findViewById(R.id.checkMushroomText),
                findViewById(R.id.checkPepperoniText),
                findViewById(R.id.checkCheeseText),
        };

        costTextView = findViewById(R.id.costDisplayView);

        onClickClear(null);
    }

    public void onClickClear(View view) {
        // clear number of pizza
        numPizzaLabel.setText("");

        // clear radio buttons check
        smallRadioButton.setChecked(true);

        for (CheckBox tp : toppings) {
            tp.setChecked(false);
        }

        costTextView.setText(R.string.default_cost_view);
    }

    public void onClickCalculate (View view) {
        int numberOfPizza = 0;
        double totalCost = 0;

        double smallPizzaCost = 5.0;
        double mediumPizzaCost = 10.0;
        double largePizzaCost = 15.0;
        double xlargePizzaCost = 20.0;

        String numPizzaStr = numPizzaLabel.getText().toString();

        try {
            numberOfPizza = Integer.parseInt(numPizzaStr);

            int numberOfToppings = 0;
            for (CheckBox tp : toppings) {
                if (tp.isChecked()) {
                    numberOfToppings++;
                }
            }

            if (smallRadioButton.isChecked()) {
                totalCost = numberOfPizza * (smallPizzaCost + (numberOfToppings * 0.5));
            } else if (mediumRadioButton.isChecked()){
                totalCost = numberOfPizza * (mediumPizzaCost + (numberOfToppings * 1.0));
            } else if (largeRadioButton.isChecked()) {
                totalCost = numberOfPizza * (largePizzaCost + (numberOfToppings * 1.5));
            } else if (extralargeRadioButton.isChecked()) {
                totalCost = numberOfPizza * (xlargePizzaCost + (numberOfToppings * 2.0));
            }

            costTextView.setText(String.format("$ %.2f", totalCost));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, "Input must be an integer", Toast.LENGTH_SHORT).show();
        }
    }
}