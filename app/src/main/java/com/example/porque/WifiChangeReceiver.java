package com.example.porque;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class WifiChangeReceiver extends BroadcastReceiver {

    // 1. ממשק תקשורת (Listener)
    public interface WifiStatusListener {
        void onWifiStatusChange(String status);
    }

    private WifiStatusListener listener;

    // קונסטרקטור המקבל את ה-Listener (ה-Activity שלנו)
    public WifiChangeReceiver(WifiStatusListener listener) {
        this.listener = listener;
    }

    // חובה ליישם את מתודת onReceive
    @Override
    public void onReceive(Context context, Intent intent) {
        ConnectivityManager connManager =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo wifiInfo = connManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);
        String currentStatus = "בדיקה...";
        if (wifiInfo != null && wifiInfo.isConnected()) {
            currentStatus = "מחובר ל-Wi-Fi! 🎉";
        } else {
            currentStatus = "Wi-Fi מנותק. 😥";
        }
        if (listener != null) {
            listener.onWifiStatusChange(currentStatus);
    }
}
