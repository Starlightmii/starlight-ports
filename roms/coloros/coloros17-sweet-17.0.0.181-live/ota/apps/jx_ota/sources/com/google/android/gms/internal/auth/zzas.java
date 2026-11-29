package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzas extends i implements zzat {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.i
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        switch (i9) {
            case 1:
                Status status = (Status) j.a(parcel, Status.CREATOR);
                j.b(parcel);
                zzh(status);
                return true;
            case 2:
                Status status2 = (Status) j.a(parcel, Status.CREATOR);
                zzw zzwVar = (zzw) j.a(parcel, zzw.CREATOR);
                j.b(parcel);
                zzf(status2, zzwVar);
                return true;
            case 3:
                Status status3 = (Status) j.a(parcel, Status.CREATOR);
                com.google.android.gms.auth.api.accounttransfer.zzo zzoVar = (com.google.android.gms.auth.api.accounttransfer.zzo) j.a(parcel, com.google.android.gms.auth.api.accounttransfer.zzo.CREATOR);
                j.b(parcel);
                zzg(status3, zzoVar);
                return true;
            case 4:
                zze();
                return true;
            case 5:
                Status status4 = (Status) j.a(parcel, Status.CREATOR);
                j.b(parcel);
                zzd(status4);
                return true;
            case 6:
                byte[] bArrCreateByteArray = parcel.createByteArray();
                j.b(parcel);
                zzb(bArrCreateByteArray);
                return true;
            case 7:
                DeviceMetaData deviceMetaData = (DeviceMetaData) j.a(parcel, DeviceMetaData.CREATOR);
                j.b(parcel);
                zzc(deviceMetaData);
                return true;
            default:
                return false;
        }
    }
}
