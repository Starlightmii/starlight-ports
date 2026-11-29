package com.google.android.gms.internal.amapi;

import android.util.Log;
import com.google.android.managementapi.BuildConstants;
import dc.a;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajh {
    private final String zza;
    private final String zzb = BuildConstants.SDK_ARTIFACT;

    public final void zza(String message) {
        j.g(message, "message");
        String str = this.zzb;
        if (Log.isLoggable(str, 3)) {
            Log.d(str, "[" + this.zza + "] " + message);
        }
    }

    public final void zzb(String message) {
        j.g(message, "message");
        String str = this.zzb;
        if (Log.isLoggable(str, 4)) {
            Log.i(str, "[" + this.zza + "] " + message);
        }
    }

    public final void zzc(String str, Throwable th) {
        String str2 = this.zzb;
        if (Log.isLoggable(str2, 4)) {
            Log.i(str2, "[" + this.zza + "] Suppressing exception thrown by dpcMigrationListener", th);
        }
    }

    public final void zzd(String message) {
        j.g(message, "message");
        String str = this.zzb;
        if (Log.isLoggable(str, 5)) {
            Log.w(str, "[" + this.zza + "] " + message);
        }
    }

    public final void zze(String message, Throwable th) {
        j.g(message, "message");
        String str = this.zzb;
        if (Log.isLoggable(str, 5)) {
            Log.w(str, a.f("[", this.zza, "] ", message), th);
        }
    }
}
