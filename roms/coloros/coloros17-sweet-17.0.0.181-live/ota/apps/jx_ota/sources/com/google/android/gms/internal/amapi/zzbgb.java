package com.google.android.gms.internal.amapi;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzbgb extends zzbgc {
    public zzbgb(IBinder iBinder) {
        super(iBinder);
    }

    @Override // com.google.android.gms.internal.amapi.zzbgc
    public final void zza(int i9, zzbgh zzbghVar) throws RemoteException {
        if (!zzd(i9, zzbghVar.zzb())) {
            throw new RemoteException(e.h(i9, "BinderProxy#transact(", ", FLAG_ONEWAY) returned false"));
        }
    }
}
