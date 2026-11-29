package com.oplus.ota.shelf;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements IShelfCtrl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8139a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8139a;
    }

    @Override // com.oplus.ota.shelf.IShelfCtrl
    public final void call(Request request, ICallObserver iCallObserver) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IShelfCtrl.DESCRIPTOR);
            if (request != null) {
                parcelObtain.writeInt(1);
                request.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongInterface(iCallObserver);
            this.f8139a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
