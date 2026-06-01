package com.vikas.irpro;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.hardware.ConsumerIrManager;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.Toast;

import java.util.Arrays;

/**
 * Implementation of App Widget functionality.
 */
public class PowerButtonWidget extends AppWidgetProvider {

    public static final String ACTION_POWER_CLICK = "com.vikas.irpro.ACTION_POWER_CLICK";
    public static final String ACTION_MUTE_CLICK = "com.vikas.irpro.ACTION_MUTE_CLICK";
    public static final String ACTION_VOL_UP_CLICK = "com.vikas.irpro.ACTION_VOL_UP_CLICK";
    public static final String ACTION_VOL_DOWN_CLICK = "com.vikas.irpro.ACTION_VOL_DOWN_CLICK";
    public static final String ACTION_NAV_UP_CLICK = "com.vikas.irpro.ACTION_NAV_UP_CLICK";
    public static final String ACTION_NAV_DOWN_CLICK = "com.vikas.irpro.ACTION_NAV_DOWN_CLICK";
    public static final String ACTION_NAV_LEFT_CLICK = "com.vikas.irpro.ACTION_NAV_LEFT_CLICK";
    public static final String ACTION_NAV_RIGHT_CLICK = "com.vikas.irpro.ACTION_NAV_RIGHT_CLICK";
    public static final String ACTION_NAV_OK_CLICK = "com.vikas.irpro.ACTION_NAV_OK_CLICK";
    public static final String ACTION_SOURCE_CLICK = "com.vikas.irpro.ACTION_SOURCE_CLICK";
    public static final String ACTION_SETTINGS_CLICK = "com.vikas.irpro.ACTION_SETTINGS_CLICK";
    public static final String ACTION_BACK_CLICK = "com.vikas.irpro.ACTION_BACK_CLICK";
    public static final String ACTION_HOME_CLICK = "com.vikas.irpro.ACTION_HOME_CLICK";


    static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {

        // Construct the RemoteViews object
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.power_button_widget);

        // Define Actions and IDs
        setupButton(context, views, appWidgetId, R.id.power_btn, ACTION_POWER_CLICK);
        setupButton(context, views, appWidgetId, R.id.mute_btn, ACTION_MUTE_CLICK);
        setupButton(context, views, appWidgetId, R.id.vol_up_btn, ACTION_VOL_UP_CLICK);
        setupButton(context, views, appWidgetId, R.id.vol_down_btn, ACTION_VOL_DOWN_CLICK);
        setupButton(context, views, appWidgetId, R.id.nav_up_btn, ACTION_NAV_UP_CLICK);
        setupButton(context, views, appWidgetId, R.id.nav_down_btn, ACTION_NAV_DOWN_CLICK);
        setupButton(context, views, appWidgetId, R.id.nav_left_btn, ACTION_NAV_LEFT_CLICK);
        setupButton(context, views, appWidgetId, R.id.nav_right_btn, ACTION_NAV_RIGHT_CLICK);
        setupButton(context, views, appWidgetId, R.id.nav_ok_btn, ACTION_NAV_OK_CLICK);
        setupButton(context, views, appWidgetId, R.id.source_btn, ACTION_SOURCE_CLICK);
        setupButton(context, views, appWidgetId, R.id.settings_btn, ACTION_SETTINGS_CLICK);
        setupButton(context, views, appWidgetId, R.id.back_btn, ACTION_BACK_CLICK);
        setupButton(context, views, appWidgetId, R.id.home_btn, ACTION_HOME_CLICK);

        // Instruct the widget manager to update the widget
        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    private static void setupButton(Context context, RemoteViews views, int appWidgetId, int viewId, String action) {
        Intent intent = new Intent(context, PowerButtonWidget.class);
        intent.setAction(action);
        intent.putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                viewId, // Use viewId as request code to distinguish pending intents
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        views.setOnClickPendingIntent(viewId, pendingIntent);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        // There may be multiple widgets active, so update all of them
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }

    @Override
    public void onEnabled(Context context) {
        // Enter relevant functionality for when the first widget is created
    }

    @Override
    public void onDisabled(Context context) {
        // Enter relevant functionality for when the last widget is disabled
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        String action = intent.getAction();

        if (action != null) {
            switch (action) {
                case ACTION_POWER_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.POWER), context);
                    break;
                case ACTION_MUTE_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.MUTE), context);
                    break;
                case ACTION_VOL_UP_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.VOL_UP), context);
                    break;
                case ACTION_VOL_DOWN_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.VOL_DOWN), context);
                    break;
                case ACTION_NAV_UP_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.UP), context);
                    break;
                case ACTION_NAV_DOWN_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.DOWN), context);
                    break;
                case ACTION_NAV_LEFT_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.LEFT), context);
                    break;
                case ACTION_NAV_RIGHT_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.RIGHT), context);
                    break;
                case ACTION_NAV_OK_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.OK), context);
                    break;
                case ACTION_SOURCE_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.SOURCE), context);
                    break;
                case ACTION_SETTINGS_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.MENU), context);
                    break;
                case ACTION_BACK_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.RETURN), context);
                    break;
                case ACTION_HOME_CLICK:
                    blastIRSignal(IRDataStore.get(IRKey.BTN2), context);
                    break;
            }
        }
    }

    private void blastIRSignal(IRData data, Context context) {
        if (data == null) {
             Log.e("IR Blaster", "Data not found for key");
             return;
        }

        ConsumerIrManager consumerIrManager= (ConsumerIrManager) context.getSystemService(Context.CONSUMER_IR_SERVICE);
        if (consumerIrManager == null || !consumerIrManager.hasIrEmitter()) {
            Log.e("IR Blaster", "Device does not have an IR Emitter.");
            Toast.makeText(context, "IR Emitter no available on device", Toast.LENGTH_SHORT).show();
            return;
        }
        Haptics.tick(Haptics.getVibrator(context));
        Log.e("IR RAW Data", "-> "+data.frequency + "::"+ Arrays.toString(data.pattern));
        consumerIrManager.transmit(data.frequency, data.pattern);
    }


}