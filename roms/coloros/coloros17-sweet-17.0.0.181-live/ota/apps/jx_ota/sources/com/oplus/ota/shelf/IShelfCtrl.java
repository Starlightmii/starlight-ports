package com.oplus.ota.shelf;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IShelfCtrl extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.shelf.IShelfCtrl";

    public static abstract class Stub extends Binder implements IShelfCtrl {
        static final int TRANSACTION_call = 1;

        public Stub() {
            attachInterface(this, IShelfCtrl.DESCRIPTOR);
        }

        public static IShelfCtrl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IShelfCtrl.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IShelfCtrl)) {
                return (IShelfCtrl) iInterfaceQueryLocalInterface;
            }
            b bVar = new b();
            bVar.f8139a = iBinder;
            return bVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IShelfCtrl.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IShelfCtrl.DESCRIPTOR);
                return true;
            }
            if (i9 != 1) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            call(parcel.readInt() != 0 ? Request.CREATOR.createFromParcel(parcel) : null, ICallObserver.Stub.asInterface(parcel.readStrongBinder()));
            return true;
        }
    }

    void call(Request request, ICallObserver iCallObserver) throws RemoteException;
}
