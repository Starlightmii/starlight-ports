package com.opos.process.bridge;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements IBridgeInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static IBridgeInterface f8397b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8398a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8398a;
    }

    @Override // com.opos.process.bridge.IBridgeInterface
    public final Bundle executeSync(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.opos.process.bridge.IBridgeInterface");
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f8398a.transact(1, parcelObtain, parcelObtain2, 0) && IBridgeInterface.Stub.getDefaultImpl() != null) {
                return IBridgeInterface.Stub.getDefaultImpl().executeSync(bundle);
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
