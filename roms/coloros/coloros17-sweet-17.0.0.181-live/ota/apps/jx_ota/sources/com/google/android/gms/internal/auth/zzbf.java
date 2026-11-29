package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbf extends i implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.i
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 == 1) {
            ProxyResponse proxyResponse = (ProxyResponse) j.a(parcel, ProxyResponse.CREATOR);
            j.b(parcel);
            zzb(proxyResponse);
        } else {
            if (i9 != 2) {
                return false;
            }
            String string = parcel.readString();
            j.b(parcel);
            zzc(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
