package com.ulytrapro.boxtools;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;

public class TimeFragment extends Fragment {

    EditText inputTimeValue;
    Spinner spinnerFromTime, spinnerToTime;
    TextView textTimeResult, textTimeInfo;
    Button btnCalculateTime, btnResetTime, btnCopyTime, btnShareTime;

    public TimeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_time, container, false);

        inputTimeValue = root.findViewById(R.id.inputTimeValue);
        spinnerFromTime = root.findViewById(R.id.spinnerFromTime);
        spinnerToTime = root.findViewById(R.id.spinnerToTime);
        textTimeResult = root.findViewById(R.id.textTimeResult);
        textTimeInfo = root.findViewById(R.id.textTimeInfo);
        btnCalculateTime = root.findViewById(R.id.btnCalculateTime);
        btnResetTime = root.findViewById(R.id.btnResetTime);
        btnCopyTime = root.findViewById(R.id.btnCopyTime);
        btnShareTime = root.findViewById(R.id.btnShareTime);

        btnCalculateTime.setOnClickListener(v -> calculate());
        btnResetTime.setOnClickListener(v -> reset());
        btnCopyTime.setOnClickListener(v -> copy());
        btnShareTime.setOnClickListener(v -> share());

        return root;
    }

    private void calculate() {
        String valStr = inputTimeValue.getText().toString().trim();
        if (valStr.isEmpty()) {
            Toast.makeText(getContext(), "Enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        double value = Double.parseDouble(valStr);
        int from = spinnerFromTime.getSelectedItemPosition();
        int to = spinnerToTime.getSelectedItemPosition();

        double seconds = toSeconds(value, from);
        double result = fromSeconds(seconds, to);

        textTimeResult.setText("Result: " + result);
        textTimeInfo.setText("Seconds intermediate: " + seconds);

        btnCopyTime.setVisibility(View.VISIBLE);
        btnShareTime.setVisibility(View.VISIBLE);
    }

    private void reset() {
        inputTimeValue.setText("");
        spinnerFromTime.setSelection(0);
        spinnerToTime.setSelection(0);
        textTimeResult.setText("Result: --");
        textTimeInfo.setText("");

        btnCopyTime.setVisibility(View.GONE);
        btnShareTime.setVisibility(View.GONE);
    }

    private void copy() {
        ClipboardManager cm = (ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
        ClipData cd = ClipData.newPlainText("result", textTimeResult.getText().toString());
        cm.setPrimaryClip(cd);
        Toast.makeText(getContext(), "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void share() {
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, textTimeResult.getText().toString());
        startActivity(Intent.createChooser(share, "Share via"));
    }

    private double toSeconds(double value, int idx) {
        switch (idx) {
            case 0: return value;           // sec
            case 1: return value * 60;      // min
            case 2: return value * 3600;    // hour
        }
        return value;
    }

    private double fromSeconds(double sec, int idx) {
        switch (idx) {
            case 0: return sec;
            case 1: return sec / 60.0;
            case 2: return sec / 3600.0;
        }
        return sec;
    }
}
