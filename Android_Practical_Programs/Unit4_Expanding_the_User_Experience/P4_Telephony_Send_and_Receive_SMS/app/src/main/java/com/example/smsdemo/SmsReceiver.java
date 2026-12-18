package com.example.smsdemo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.util.Log;
import android.widget.Toast;

public class SmsReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Extract every SMS contained in the broadcast
        SmsMessage[] messages = Telephony.Sms.Intents.getMessagesFromIntent(intent);
        if (messages == null) return;

        for (SmsMessage message : messages) {
            String sender = message.getOriginatingAddress();
            String content = message.getMessageBody();
            Log.d("SMS Received", "From: " + sender + ", Message: " + content);
            Toast.makeText(context, "SMS from " + sender + ": " + content,
                    Toast.LENGTH_LONG).show();
        }
    }
}
