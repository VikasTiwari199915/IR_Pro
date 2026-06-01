package com.vikas.irpro;

import android.hardware.ConsumerIrManager;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vikas.irpro.databinding.ActivityMainBinding;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    ConsumerIrManager consumerIrManager;
    Vibrator vibrator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        this.consumerIrManager = (ConsumerIrManager) getSystemService(CONSUMER_IR_SERVICE);
        if (this.consumerIrManager == null || !this.consumerIrManager.hasIrEmitter()) {
            Toast.makeText(this, "Your device does not have a inbuilt IR Blaster. Buy a Xiaomi phone and try again.", Toast.LENGTH_LONG).show();
        }
        vibrator = Haptics.getVibrator(this);
        binding.power.setOnClickListener(v->{
            blastIRSignal(IRDataStore.get(IRKey.POWER));
        });
    }


    private void blastIRSignal(IRData data) {
        Log.e("IR RAW Data", "-> "+data.frequency + "::"+Arrays.toString(data.pattern));
        Haptics.tick(vibrator);
        consumerIrManager.transmit(data.frequency, data.pattern);
    }

}