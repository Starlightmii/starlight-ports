package com.google.android.gms.internal.amapi;

import android.os.Binder;
import android.os.Parcel;
import androidx.view.e;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbfu extends Binder {
    private static final Logger zza = Logger.getLogger(zzbfu.class.getName());

    @Nullable
    private zzbft zzb;

    public zzbfu(zzbft zzbftVar) {
        this.zzb = zzbftVar;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) {
        zzbft zzbftVar = this.zzb;
        if (zzbftVar != null) {
            try {
                if ((i10 & 1) != 0) {
                    return zzbftVar.zza(i9, parcel);
                }
                zza.logp(Level.WARNING, "io.grpc.binder.internal.LeakSafeOneWayBinder", "onTransact", "ignoring non-oneway transaction. flags=" + i10);
                return false;
            } catch (RuntimeException e3) {
                zza.logp(Level.WARNING, "io.grpc.binder.internal.LeakSafeOneWayBinder", "onTransact", e.f(i9, "failure sending transaction "), (Throwable) e3);
            }
        }
        return false;
    }

    @Override // android.os.Binder, android.os.IBinder
    public final boolean pingBinder() {
        return this.zzb != null;
    }

    @Nullable
    public final zzbft zza() {
        return this.zzb;
    }

    public final void zzb(@Nullable zzbft zzbftVar) {
        this.zzb = zzbftVar;
    }
}
