package com.google.android.gms.internal.deviceposture;

import android.os.BadParcelableException;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.view.e;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentResponse;
import com.google.android.gms.common.api.Status;
import w4.a;
import w4.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class zze extends a implements zzf {
    public zze() {
        attachInterface(this, "com.google.android.gms.auth.managed.deviceposture.internal.IDeviceSecurityPostureCallbacks");
    }

    @Override // w4.a
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 == 1) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            int i11 = b.f13521a;
            Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
            PrepareEnvironmentResponse prepareEnvironmentResponseCreateFromParcel = parcel.readInt() != 0 ? PrepareEnvironmentResponse.CREATOR.createFromParcel(parcel) : null;
            int iDataAvail = parcel.dataAvail();
            if (iDataAvail > 0) {
                throw new BadParcelableException(e.f(iDataAvail, "Parcel data not fully consumed, unread size: "));
            }
            zzc(statusCreateFromParcel, prepareEnvironmentResponseCreateFromParcel);
        } else {
            if (i9 != 2) {
                return false;
            }
            zzb();
        }
        return true;
    }
}
