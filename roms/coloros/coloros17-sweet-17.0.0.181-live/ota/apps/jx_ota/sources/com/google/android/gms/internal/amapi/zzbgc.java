package com.google.android.gms.internal.amapi;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbgc {
    protected final IBinder zza;
    private static final Logger zzc = Logger.getLogger(zzbgc.class.getName());
    public static final zzbfy zzb = new Object() { // from class: com.google.android.gms.internal.amapi.zzbfy
    };

    public zzbgc(IBinder iBinder) {
        this.zza = iBinder;
    }

    public static zzbgc zzb(IBinder iBinder, Executor executor) {
        return iBinder instanceof Binder ? new zzbga(iBinder, executor) : new zzbgb(iBinder);
    }

    public abstract void zza(int i9, zzbgh zzbghVar) throws RemoteException;

    public final boolean zzd(int i9, Parcel parcel) throws RemoteException {
        try {
            return this.zza.transact(i9, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
