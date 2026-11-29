package com.google.android.gms.internal.amapi;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class zzad extends zza implements zzaf {
    public zzad(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.installapi.IPlayInstallService");
    }

    @Override // com.google.android.gms.internal.amapi.zzaf
    public final Bundle zzc(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        int i9 = zzc.zza;
        if (bundle == null) {
            parcelZza.writeInt(0);
        } else {
            parcelZza.writeInt(1);
            bundle.writeToParcel(parcelZza, 0);
        }
        Parcel parcelZzb = zzb(1, parcelZza);
        Bundle bundle2 = (Bundle) (parcelZzb.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelZzb));
        parcelZzb.recycle();
        return bundle2;
    }
}
