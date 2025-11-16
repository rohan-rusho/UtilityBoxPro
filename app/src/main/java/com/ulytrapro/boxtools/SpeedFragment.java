package com.ulytrapro.boxtools;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class SpeedFragment extends Fragment {

    EditText inputSpeedValue;
    Spinner spinnerFromSpeed, spinnerToSpeed;
    TextView textSpeedResult, textSpeedInfo;
    Button btnCalculateSpeed, btnResetSpeed, btnCopySpeed, btnShareSpeed;

    public SpeedFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_speed, container, false);

        inputSpeedValue = root.findViewById(R.id.inputSpeedValue);
        spinnerFromSpeed = root.findViewById(R.id.spinnerFromSpeed);
        spinnerToSpeed = root.findViewById(R.id.spinnerToSpeed);
        textSpeedResult = root.findViewById(R.id.textSpeedResult);
        textSpeedInfo = root.findViewById(R.id.textSpeedInfo);
        btnCalculateSpeed = root.findViewById(R.id.btnCalculateSpeed);
        btnResetSpeed = root.findViewById(R.id.btnResetSpeed);
        btnCopySpeed = root.findViewById(R.id.btnCopySpeed);
        btnShareSpeed = root.findViewById(R.id.btnShareSpeed);

        btnCalculateSpeed.setOnClickListener(v -> calculate());
        btnResetSpeed.setOnClickListener(v -> reset());
        btnCopySpeed.setOnClickListener(v -> copy());
        btnShareSpeed.setOnClickListener(v -> share());

        return root;
    }

    private void calculate() {
        String valStr = inputSpeedValue.getText().toString().trim();
        if (valStr.isEmpty()) {
            Toast.makeText(getContext(), "Enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        double value = Double.parseDouble(valStr);
        int from = spinnerFromSpeed.getSelectedItemPosition();
        int to = spinnerToSpeed.getSelectedItemPosition();

        double ms = toMS(value, from);
        double result = fromMS(ms, to);

        textSpeedResult.setText("Result: " + result);
        textSpeedInfo.setText("Intermediate m/s: " + ms);

        btnCopySpeed.setVisibility(View.VISIBLE);
        btnShareSpeed.setVisibility(View.VISIBLE);
    }

    private void reset() {
        inputSpeedValue.setText("");
        spinnerFromSpeed.setSelection(0);
        spinnerToSpeed.setSelection(0);
        textSpeedResult.setText("Result: --");
        textSpeedInfo.setText("");

        btnCopySpeed.setVisibility(View.GONE);
        btnShareSpeed.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("result", textSpeedResult.getText().toString());
        cm.setPrimaryClip(clip);
        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, textSpeedResult.getText().toString());
        startActivity(Intent.createChooser(i, "Share"));
    }

    private double toMS(double v, int idx) {
        switch (idx) {
            case 0: return v;            // m/s
            case 1: return v / 3.6;      // km/h → m/s
            case 2: return v * 0.44704;  // mph → m/s
        }
        return v;
    }

    private double fromMS(double ms, int idx) {
        switch (idx) {
            case 0: return ms;
            case 1: return ms * 3.6;
            case 2: return ms / 0.44704;
        }
        return ms;
    }
}
