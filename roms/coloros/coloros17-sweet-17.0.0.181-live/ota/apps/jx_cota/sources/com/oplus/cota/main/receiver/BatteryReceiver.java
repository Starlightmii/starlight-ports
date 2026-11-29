package com.oplus.cota.main.receiver;

import a0.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.widget.Toast;
import androidx.appcompat.app.m;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.main.service.LowBatteryForegroundService;
import d8.a;
import ka.i;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import r8.g0;
import r8.q;
import r8.t;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class BatteryReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f5265b = j.k(a.f5506a);

    public final void a(Context context) {
        i.e(context, "context");
        boolean z10 = g0.f8555a;
        if (f5264a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.setPriority(TarArchiveEntry.MILLIS_PER_SECOND);
        context.registerReceiver(this, intentFilter, "oplus.permission.OPLUS_COMPONENT_SAFE", null);
        f5264a = true;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BATTERY_CHANGED".equals(intent != null ? intent.getAction() : null)) {
            int intExtra = (int) ((intent.getIntExtra("level", 0) / intent.getIntExtra("scale", 0)) * 100);
            c.w("levelPercent", intExtra, "BatteryReceiver");
            if (intExtra < 20 || r8.a.z() <= r8.a.C()) {
                return;
            }
            boolean zC0 = r8.a.C0();
            if (zC0 || r8.a.P0(context)) {
                if (context != null) {
                    context.stopService(new Intent(context, (Class<?>) LowBatteryForegroundService.class));
                }
                Intent intent2 = new Intent(context, (Class<?>) CotaService.class);
                intent2.setAction("com.oplus.cota.COTA_START_DOWNLOAD");
                if (context != null) {
                    context.startService(intent2);
                }
                q qVarB = q.b();
                m mVar = qVarB.d;
                if (mVar != null && mVar.isShowing()) {
                    qVarB.d.dismiss();
                }
                m mVar2 = qVarB.f8603f;
                if (mVar2 != null && mVar2.isShowing()) {
                    qVarB.f8603f.dismiss();
                }
                m mVar3 = qVarB.f8602e;
                if (mVar3 != null && mVar3.isShowing()) {
                    qVarB.f8602e.dismiss();
                }
                if (zC0 && !r8.a.P0(context)) {
                    Toast.makeText(context, R.string.toast_start_free_download, 0).show();
                }
            } else {
                t.b().f8642i = true;
            }
            if (context == null || !f5264a) {
                return;
            }
            context.unregisterReceiver(this);
            f5264a = false;
        }
    }
}
