package com.google.android.gms.common.internal.service;

import android.os.Parcel;
import android.os.RemoteException;
import v4.a;
import v4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class zaj extends a implements zak {
    public zaj() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override // v4.a
    public final boolean zaa(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 != 1) {
            return false;
        }
        int i11 = parcel.readInt();
        b.b(parcel);
        zab(i11);
        return true;
    }
}
