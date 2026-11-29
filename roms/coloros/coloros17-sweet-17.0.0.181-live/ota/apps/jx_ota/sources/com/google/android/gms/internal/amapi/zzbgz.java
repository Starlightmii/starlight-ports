package com.google.android.gms.internal.amapi;

import android.os.Binder;
import android.os.Parcel;
import androidx.view.e;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbgz implements zzbft {
    final /* synthetic */ int zza;
    final /* synthetic */ Logger zzb;
    final /* synthetic */ zzbft zzc;

    public zzbgz(int i9, Logger logger, zzbft zzbftVar) {
        this.zza = i9;
        this.zzb = logger;
        this.zzc = zzbftVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbft
    public final boolean zza(int i9, Parcel parcel) {
        int callingUid = Binder.getCallingUid();
        int i10 = this.zza;
        if (callingUid == i10) {
            return this.zzc.zza(i9, parcel);
        }
        this.zzb.logp(Level.WARNING, "io.grpc.binder.internal.TransactionUtils$1", "handleTransaction", e.g(callingUid, "dropped txn from ", i10, " !="));
        return false;
    }
}
