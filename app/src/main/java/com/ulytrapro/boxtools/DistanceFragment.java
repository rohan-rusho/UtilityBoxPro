package com.ulytrapro.boxtools;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

public class DistanceFragment extends Fragment {
    EditText inputValue;
    Spinner spinnerFrom, spinnerTo;
    TextView textResult, textInfo;
    Button btnCalculate, btnReset, btnCopy, btnShare;

    public DistanceFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_distance, container, false);

        inputValue = root.findViewById(R.id.inputDistanceValue);
        spinnerFrom = root.findViewById(R.id.spinnerFromDistance);
        spinnerTo = root.findViewById(R.id.spinnerToDistance);
        textResult = root.findViewById(R.id.textDistanceResult);
        textInfo = root.findViewById(R.id.textDistanceInfo);
        btnCalculate = root.findViewById(R.id.btnCalculateDistance);
        btnReset = root.findViewById(R.id.btnResetDistance);
        btnCopy = root.findViewById(R.id.btnCopyDistance);
        btnShare = root.findViewById(R.id.btnShareDistance);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String sVal = inputValue.getText().toString().trim();
                if (sVal.isEmpty()) {
                    Toast.makeText(getContext(), "Enter a value", Toast.LENGTH_SHORT).show();
                    return;
                }
                double val = Double.parseDouble(sVal);
                int from = spinnerFrom.getSelectedItemPosition();
                int to = spinnerTo.getSelectedItemPosition();

                // Convert to meters as intermediate
                double meters = convertToMeters(val, from);
                double out = convertFromMeters(meters, to);

                String unitTo = spinnerTo.getSelectedItem().toString();
                textResult.setText(String.format("Result: %.6f %s", out, unitTo));
                textInfo.setText(String.format("%.6f in meters intermediate", meters));

                // show copy/share if needed
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                inputValue.setText("");
                spinnerFrom.setSelection(0);
                spinnerTo.setSelection(0);
                textResult.setText("Result: --");
                textInfo.setText("");
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            }
        });

        // Copy/share basic handlers (can be improved)
        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String text = textResult.getText().toString();
                android.content.ClipboardManager clipboard = (android.content.ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
                android.content.ClipData clip = android.content.ClipData.newPlainText("result", text);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(getContext(), "Copied", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String text = textResult.getText().toString();
                android.content.Intent send = new android.content.Intent();
                send.setAction(android.content.Intent.ACTION_SEND);
                send.putExtra(android.content.Intent.EXTRA_TEXT, text);
                send.setType("text/plain");
                startActivity(android.content.Intent.createChooser(send, "Share via"));
            }
        });

        return root;
    }

    private double convertToMeters(double value, int fromIndex) {
        // index: 0 m, 1 km, 2 mi, 3 cm
        switch (fromIndex) {
            case 0: return value; // meters
            case 1: return value * 1000.0; // km -> m
            case 2: return value * 1609.344; // miles -> m
            case 3: return value / 100.0; // cm -> m (100 cm in 1 m)
            default: return value;
        }
    }

    private double convertFromMeters(double meters, int toIndex) {
        switch (toIndex) {
            case 0: return meters; // m
            case 1: return meters / 1000.0; // km
            case 2: return meters / 1609.344; // miles
            case 3: return meters * 100.0; // cm
            default: return meters;
        }
    }
}
