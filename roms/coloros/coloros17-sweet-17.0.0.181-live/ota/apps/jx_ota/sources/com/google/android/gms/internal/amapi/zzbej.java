package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbej implements zzbft {
    static final zzbej zza = new zzbej();

    @Override // com.google.android.gms.internal.amapi.zzbft
    public final boolean zza(int i9, Parcel parcel) {
        if (i9 == 1 && parcel.readInt() > 0) {
            IBinder strongBinder = parcel.readStrongBinder();
            try {
                zzbgh zzbghVarZzc = zzbgh.zzc();
                try {
                    zzbghVarZzc.zza().writeInt(0);
                    strongBinder.transact(2, zzbghVarZzc.zza(), null, 1);
                    zzbghVarZzc.close();
                } catch (Throwable th) {
                    try {
                        zzbghVarZzc.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RemoteException e3) {
                zzbel.zza.logp(Level.WARNING, "io.grpc.binder.internal.BinderServer$GoAwayHandler", "handleTransaction", "Couldn't reply to post-shutdown() SETUP_TRANSPORT.", (Throwable) e3);
            }
        }
        return false;
    }
}
