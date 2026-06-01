package com.vikas.irpro;

import android.hardware.ConsumerIrManager;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vikas.irpro.databinding.ActivityRemoteViewBinding;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Full remote screen. Lays out native buttons for every key and wires each one to its
 * matching {@link IRKey} so a tap blasts the right IR code (with a short haptic tick).
 */
public class RemoteView extends AppCompatActivity {

    private ActivityRemoteViewBinding binding;
    private ConsumerIrManager consumerIrManager;
    private Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRemoteViewBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        consumerIrManager = (ConsumerIrManager) getSystemService(CONSUMER_IR_SERVICE);
        if (consumerIrManager == null || !consumerIrManager.hasIrEmitter()) {
            Toast.makeText(this, "Your device does not have a inbuilt IR Blaster. Buy a Xiaomi phone and try again.", Toast.LENGTH_LONG).show();
        }

        vibrator = Haptics.getVibrator(this);

        wireHotspots();
    }

    /** Maps every button on the remote to the IR key it triggers. */
    private void wireHotspots() {
        Map<View, IRKey> buttons = new LinkedHashMap<>();

        buttons.put(binding.btnPower, IRKey.POWER);
        buttons.put(binding.btnSource, IRKey.SOURCE);
        buttons.put(binding.btnMute, IRKey.MUTE);

        buttons.put(binding.btnApps, IRKey.BTN1);        // Apps launcher
        buttons.put(binding.btnHome, IRKey.BTN2);        // Home
        buttons.put(binding.btnMenu, IRKey.MENU);

        buttons.put(binding.btn1, IRKey.NUM_1);
        buttons.put(binding.btn2, IRKey.NUM_2);
        buttons.put(binding.btn3, IRKey.NUM_3);
        buttons.put(binding.btn4, IRKey.NUM_4);
        buttons.put(binding.btn5, IRKey.NUM_5);
        buttons.put(binding.btn6, IRKey.NUM_6);
        buttons.put(binding.btn7, IRKey.NUM_7);
        buttons.put(binding.btn8, IRKey.NUM_8);
        buttons.put(binding.btn9, IRKey.NUM_9);
        buttons.put(binding.btnDash, IRKey.DASH);
        buttons.put(binding.btn0, IRKey.NUM_0);
        buttons.put(binding.btnBack, IRKey.RETURN);

        buttons.put(binding.btnVolUp, IRKey.VOL_UP);
        buttons.put(binding.btnVolDown, IRKey.VOL_DOWN);
        buttons.put(binding.btnChUp, IRKey.CH_UP);
        buttons.put(binding.btnChDown, IRKey.CH_DOWN);

        buttons.put(binding.btnUp, IRKey.UP);
        buttons.put(binding.btnDown, IRKey.DOWN);
        buttons.put(binding.btnLeft, IRKey.LEFT);
        buttons.put(binding.btnRight, IRKey.RIGHT);
        buttons.put(binding.btnOk, IRKey.OK);

        buttons.put(binding.btnGuide, IRKey.RELOAD);     // Guide / EPG
        buttons.put(binding.btnOptions, IRKey.LINES);    // Options / Lines
        buttons.put(binding.btnSubtitle, IRKey.B4);      // SUBT
        buttons.put(binding.btnCc, IRKey.B1);            // Closed captions

        buttons.put(binding.btnPrev, IRKey.B10);         // |<<
        buttons.put(binding.btnRewind, IRKey.B9);        // <<
        buttons.put(binding.btnPlay, IRKey.B5);          // Play
        buttons.put(binding.btnPause, IRKey.B6);         // Pause
        buttons.put(binding.btnForward, IRKey.B12);      // >>
        buttons.put(binding.btnNext, IRKey.B11);         // >>|
        buttons.put(binding.btnStop, IRKey.B7);          // Stop
        buttons.put(binding.btnRecord, IRKey.B8);        // Record

        buttons.put(binding.btnRed, IRKey.B13);
        buttons.put(binding.btnGreen, IRKey.B14);
        buttons.put(binding.btnYellow, IRKey.B15);
        buttons.put(binding.btnBlue, IRKey.B16);

        buttons.put(binding.btnNetflix, IRKey.NETFLIX);
        buttons.put(binding.btnYoutube, IRKey.YOUTUBE);
        buttons.put(binding.btnPrime, IRKey.AMAZON_PRIME_VIDEO);
        buttons.put(binding.btnPlayStore, IRKey.GOOGLE_PLAY);

        buttons.put(binding.btnUsb, IRKey.B2);           // USB
        buttons.put(binding.btnMisc, IRKey.B3);          // unlabelled extra key

        for (Map.Entry<View, IRKey> entry : buttons.entrySet()) {
            final IRKey key = entry.getValue();
            entry.getKey().setOnClickListener(v -> blastIRSignal(key));
        }
    }

    private void blastIRSignal(IRKey key) {
        IRData data = IRDataStore.get(key);
        if (data == null) {
            Log.e("IR", "No IR data mapped for key " + key);
            return;
        }
        Log.e("IR RAW Data", "-> " + data.frequency + "::" + Arrays.toString(data.pattern));
        Haptics.tick(vibrator);
        if (consumerIrManager != null && consumerIrManager.hasIrEmitter()) {
            consumerIrManager.transmit(data.frequency, data.pattern);
        }
    }
}
