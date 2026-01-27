package com.example.tempconverter;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import com.example.tempconverter.databinding.ActivityMainBinding;


public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    // Member variables that will be used to reference our temperature input fields
    private EditText f_in;
    private EditText c_in;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        // Initialize the references to our temperature input fields
        f_in = binding.fInput;
        c_in = binding.cInput;
    }

    // Event handling method for button press
    public void onClickConvert(View v) {
        String f_val = f_in.getText().toString().trim();
        String c_val = c_in.getText().toString().trim();

        if (f_val.isEmpty() && !c_val.isEmpty()){
            float c = Float.parseFloat(c_val);
            toFahrenheit(c);
        }
        else if (!f_val.isEmpty()) {
            float f = Float.parseFloat(f_val);
            toCelsius(f);
        }

    }

    // Methods for converting one temp to another
    private void toCelsius(float f){
        float c = ((f - 32) * 5) / 9;
        c_in.setText(Float.toString(c));
    }
    private void toFahrenheit(float c){
        float f = ((c * 9) / 5) + 32;
        f_in.setText(Float.toString(f));

    }


}

