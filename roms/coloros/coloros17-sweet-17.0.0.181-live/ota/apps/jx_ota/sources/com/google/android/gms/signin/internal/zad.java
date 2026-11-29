package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import v4.a;
import v4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class zad extends a implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // v4.a
    public final boolean zaa(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        switch (i9) {
            case 3:
                b.b(parcel);
                break;
            case 4:
                b.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                b.b(parcel);
                break;
            case 7:
                b.b(parcel);
                break;
            case 8:
                zak zakVar = (zak) b.a(parcel, zak.CREATOR);
                b.b(parcel);
                zab(zakVar);
                break;
            case 9:
                b.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
