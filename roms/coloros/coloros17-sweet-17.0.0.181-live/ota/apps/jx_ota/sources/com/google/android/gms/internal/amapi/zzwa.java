package com.google.android.gms.internal.amapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.collections.n;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.channels.i;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.s;

/* JADX INFO: loaded from: classes.dex */
public final class zzwa extends BroadcastReceiver {
    final /* synthetic */ s zza;

    public zzwa(s sVar) {
        this.zza = sVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        j.g(context, "context");
        j.g(intent, "intent");
        if (n.x0(intent.getStringExtra("package_name"), zzwk.zza)) {
            int intExtra = intent.getIntExtra("package_event", -1);
            if (((i) this.zza).d.u(Integer.valueOf(intExtra)) instanceof k) {
                zzwk.zzc.zzd("Failed to send install event " + intExtra);
            }
        }
    }
}
