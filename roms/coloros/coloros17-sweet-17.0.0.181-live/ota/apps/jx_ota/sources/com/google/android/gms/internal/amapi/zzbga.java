package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbga extends zzbgc {
    private final zzbrn zzc;

    public zzbga(IBinder iBinder, Executor executor) {
        super(iBinder);
        this.zzc = new zzbrn(executor);
    }

    @Override // com.google.android.gms.internal.amapi.zzbgc
    public final void zza(final int i9, zzbgh zzbghVar) {
        final Parcel parcelZza = zzbghVar.zza();
        this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbfz
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (this.zza.zzd(i9, parcelZza)) {
                        return;
                    }
                    zzbgc.zzc.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction was not understood - ignoring");
                } catch (Exception e3) {
                    zzbgc.zzc.logp(Level.FINEST, "io.grpc.binder.internal.OneWayBinderProxy$InProcessImpl", "transact", "A oneway transaction threw - ignoring", (Throwable) e3);
                }
            }
        });
        zzbghVar.zzb();
    }
}
