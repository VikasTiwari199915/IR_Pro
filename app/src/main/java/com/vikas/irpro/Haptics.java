package com.vikas.irpro;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;

/**
 * Version-safe haptics. {@link VibratorManager} only exists on API 31+ and
 * {@link VibrationEffect} on API 26+, so older phones need the legacy paths.
 */
final class Haptics {

    private Haptics() {
    }

    /** Returns the device vibrator, or {@code null} if none is available. */
    static Vibrator getVibrator(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            VibratorManager manager =
                    (VibratorManager) context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
            return manager == null ? null : manager.getDefaultVibrator();
        }
        return (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
    }

    /** Short confirmation buzz for a key press. No-op if the device can't vibrate. */
    @SuppressWarnings("deprecation")
    static void tick(Vibrator vibrator) {
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(50);
        }
    }
}
