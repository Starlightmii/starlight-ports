package com.oplus.drs.statistics.comm.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import v6.a;

/* JADX INFO: loaded from: classes.dex */
public class NetworkUtil$NetworkStateReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                a.f13366b = connectivityManager.getActiveNetworkInfo();
            }
        } catch (Exception unused) {
        }
    }
}
