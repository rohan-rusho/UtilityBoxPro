package com.ulytrapro.boxtools;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class TemperatureFragment extends Fragment {

    EditText inputTempValue;
    Spinner spinnerFromTemp, spinnerToTemp;
    TextView textTempResult, textTempInfo;
    Button btnCalculateTemp, btnResetTemp, btnCopyTemp, btnShareTemp;

    public TemperatureFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_temp, container, false);

        inputTempValue = root.findViewById(R.id.inputTempValue);
        spinnerFromTemp = root.findViewById(R.id.spinnerFromTemp);
        spinnerToTemp = root.findViewById(R.id.spinnerToTemp);
        textTempResult = root.findViewById(R.id.textTempResult);
        textTempInfo = root.findViewById(R.id.textTempInfo);
        btnCalculateTemp = root.findViewById(R.id.btnCalculateTemp);
        btnResetTemp = root.findViewById(R.id.btnResetTemp);
        btnCopyTemp = root.findViewById(R.id.btnCopyTemp);
        btnShareTemp = root.findViewById(R.id.btnShareTemp);

        btnCalculateTemp.setOnClickListener(v -> calculate());
        btnResetTemp.setOnClickListener(v -> reset());
        btnCopyTemp.setOnClickListener(v -> copy());
        btnShareTemp.setOnClickListener(v -> share());

        return root;
    }

    private void calculate() {
        String valStr = inputTempValue.getText().toString().trim();
        if (valStr.isEmpty()) {
            Toast.makeText(getContext(), "Enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        double value = Double.parseDouble(valStr);
        int from = spinnerFromTemp.getSelectedItemPosition();
        int to = spinnerToTemp.getSelectedItemPosition();

        double kelvin = toKelvin(value, from);
        double result = fromKelvin(kelvin, to);

        textTempResult.setText("Result: " + result);
        textTempInfo.setText("Kelvin: " + kelvin);

        btnCopyTemp.setVisibility(View.VISIBLE);
        btnShareTemp.setVisibility(View.VISIBLE);
    }

    private void reset() {
        inputTempValue.setText("");
        spinnerFromTemp.setSelection(0);
        spinnerToTemp.setSelection(0);
        textTempResult.setText("Result: --");
        textTempInfo.setText("");

        btnCopyTemp.setVisibility(View.GONE);
        btnShareTemp.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("result", textTempResult.getText().toString());
        cm.setPrimaryClip(clip);

        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, textTempResult.getText().toString());
        startActivity(Intent.createChooser(intent, "Share via"));
    }

    private double toKelvin(double v, int idx) {
        switch (idx) {
            case 0: return v + 273.15;                    // Celsius
            case 1: return (v - 32) * 5/9 + 273.15;       // Fahrenheit
            case 2: return v;                              // Kelvin
        }
        return v;
    }

    private double fromKelvin(double k, int idx) {
        switch (idx) {
            case 0: return k - 273.15;                  // to Celsius
            case 1: return (k - 273.15) * 9/5 + 32;     // to Fahrenheit
            case 2: return k;
        }
        return k;
    }
}
