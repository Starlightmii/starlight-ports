package com.oplus.epona;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f5324a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5324a;
    }

    @Override // com.oplus.epona.f
    public final void onReceive(Response response) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.epona.ITransferCallback");
            if (response != null) {
                parcelObtain.writeInt(1);
                response.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f5324a.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i7 = x8.c.f10701b;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
