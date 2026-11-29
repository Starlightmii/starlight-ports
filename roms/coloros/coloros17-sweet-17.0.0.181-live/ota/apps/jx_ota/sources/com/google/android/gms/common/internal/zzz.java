package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzz extends com.google.android.gms.internal.common.d implements IGmsCallbacks {
    public zzz() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.d
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 == 1) {
            int i11 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) com.google.android.gms.internal.common.e.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.e.d(parcel);
            onPostInitComplete(i11, strongBinder, bundle);
        } else if (i9 == 2) {
            int i12 = parcel.readInt();
            Bundle bundle2 = (Bundle) com.google.android.gms.internal.common.e.a(parcel, Bundle.CREATOR);
            com.google.android.gms.internal.common.e.d(parcel);
            zzb(i12, bundle2);
        } else {
            if (i9 != 3) {
                return false;
            }
            int i13 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) com.google.android.gms.internal.common.e.a(parcel, zzj.CREATOR);
            com.google.android.gms.internal.common.e.d(parcel);
            zzc(i13, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
