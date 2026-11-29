package com.google.android.gms.internal.amapi;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdj {
    public static void zza(r rVar, zzbbg zzbbgVar) {
        if (((b0) rVar).c == Lifecycle$State.DESTROYED) {
            ((zzbsi) zzbbgVar).zzl();
        } else {
            rVar.a(new zzbdi(zzbbgVar));
        }
    }
}
