package com.oplus.ota.shelf;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface ICallObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.shelf.ICallObserver";

    public static abstract class Stub extends Binder implements ICallObserver {
        static final int TRANSACTION_onCallResult = 1;

        public Stub() {
            attachInterface(this, ICallObserver.DESCRIPTOR);
        }

        public static ICallObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ICallObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICallObserver)) {
                return (ICallObserver) iInterfaceQueryLocalInterface;
            }
            a aVar = new a();
            aVar.f8138a = iBinder;
            return aVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(ICallObserver.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(ICallObserver.DESCRIPTOR);
                return true;
            }
            if (i9 != 1) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            onCallResult(parcel.readInt() != 0 ? Response.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
    }

    void onCallResult(Response response) throws RemoteException;
}
