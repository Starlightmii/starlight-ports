package com.oplus.ota.shelf;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ICallObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8138a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8138a;
    }

    @Override // com.oplus.ota.shelf.ICallObserver
    public final void onCallResult(Response response) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(ICallObserver.DESCRIPTOR);
            if (response != null) {
                parcelObtain.writeInt(1);
                response.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f8138a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
