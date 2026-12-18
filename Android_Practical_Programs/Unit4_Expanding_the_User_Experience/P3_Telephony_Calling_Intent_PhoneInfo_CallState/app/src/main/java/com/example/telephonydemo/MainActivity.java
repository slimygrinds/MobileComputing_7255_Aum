package com.example.telephonydemo;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

@SuppressWarnings("deprecation")
public class MainActivity extends AppCompatActivity {

    private static final int REQ_CALL = 2;
    private static final int REQ_PHONE_STATE = 1;

    EditText edtNumber;
    Button btnDial, btnCall, btnInfo;
    TextView txtInfo;
    TelephonyManager telephonyManager;
    PhoneStateListener phoneStateListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNumber = findViewById(R.id.edtNumber);
        btnDial = findViewById(R.id.btnDial);
        btnCall = findViewById(R.id.btnCall);
        btnInfo = findViewById(R.id.btnInfo);
        txtInfo = findViewById(R.id.txtInfo);

        telephonyManager = (TelephonyManager) getSystemService(Context.TELEPHONY_SERVICE);

        // ACTION_DIAL: opens the dialer, no permission needed
        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                dialIntent.setData(Uri.parse("tel:" + edtNumber.getText().toString().trim()));
                startActivity(dialIntent);
            }
        });

        // ACTION_CALL: calls directly, needs CALL_PHONE permission
        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeCall();
            }
        });

        btnInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(MainActivity.this,
                        Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED) {
                    showPhoneInfo();
                    listenCallState();
                } else {
                    ActivityCompat.requestPermissions(MainActivity.this,
                            new String[]{Manifest.permission.READ_PHONE_STATE}, REQ_PHONE_STATE);
                }
            }
        });
    }

    private void makeCall() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED) {
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + edtNumber.getText().toString().trim()));
            startActivity(intent);
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CALL_PHONE}, REQ_CALL);
        }
    }

    private void showPhoneInfo() {
        String operator = telephonyManager.getNetworkOperatorName();
        int simState = telephonyManager.getSimState();

        String simText;
        switch (simState) {
            case TelephonyManager.SIM_STATE_READY:
                simText = "READY";
                break;
            case TelephonyManager.SIM_STATE_ABSENT:
                simText = "ABSENT";
                break;
            case TelephonyManager.SIM_STATE_PIN_REQUIRED:
                simText = "PIN REQUIRED";
                break;
            default:
                simText = "OTHER (" + simState + ")";
        }

        String number;
        try {
            number = telephonyManager.getLine1Number(); // may be null or restricted
        } catch (SecurityException e) {
            number = "not permitted";
        }

        String info = "Network Operator: " + operator
                + "\nSIM State: " + simText
                + "\nPhone Number: " + number;
        txtInfo.setText(info);
        Log.d("Telephony Info", info);
    }

    // Detect call state changes
    private void listenCallState() {
        if (phoneStateListener != null) return;

        phoneStateListener = new PhoneStateListener() {
            @Override
            public void onCallStateChanged(int state, String phoneNumber) {
                super.onCallStateChanged(state, phoneNumber);
                switch (state) {
                    case TelephonyManager.CALL_STATE_IDLE:
                        Log.d("Call State", "Phone is idle");
                        Toast.makeText(MainActivity.this, "Phone is idle", Toast.LENGTH_SHORT).show();
                        break;
                    case TelephonyManager.CALL_STATE_RINGING:
                        Log.d("Call State", "Incoming call from: " + phoneNumber);
                        Toast.makeText(MainActivity.this, "Ringing", Toast.LENGTH_SHORT).show();
                        break;
                    case TelephonyManager.CALL_STATE_OFFHOOK:
                        Log.d("Call State", "Phone is in a call");
                        Toast.makeText(MainActivity.this, "In a call", Toast.LENGTH_SHORT).show();
                        break;
                }
            }
        };
        telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_CALL_STATE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        boolean granted = grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED;

        if (requestCode == REQ_CALL && granted) {
            makeCall();
        } else if (requestCode == REQ_PHONE_STATE && granted) {
            showPhoneInfo();
            listenCallState();
        } else {
            Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (telephonyManager != null && phoneStateListener != null) {
            telephonyManager.listen(phoneStateListener, PhoneStateListener.LISTEN_NONE);
        }
    }
}
