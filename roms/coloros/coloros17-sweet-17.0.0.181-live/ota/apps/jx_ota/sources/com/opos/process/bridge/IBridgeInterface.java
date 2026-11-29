package com.opos.process.bridge;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IBridgeInterface extends IInterface {

    public static abstract class Stub extends Binder implements IBridgeInterface {
        private static final String DESCRIPTOR = "com.opos.process.bridge.IBridgeInterface";
        static final int TRANSACTION_executeSync = 1;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IBridgeInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IBridgeInterface)) {
                return (IBridgeInterface) iInterfaceQueryLocalInterface;
            }
            a aVar = new a();
            aVar.f8398a = iBinder;
            return aVar;
        }

        public static IBridgeInterface getDefaultImpl() {
            return a.f8397b;
        }

        public static boolean setDefaultImpl(IBridgeInterface iBridgeInterface) {
            if (a.f8397b != null || iBridgeInterface == null) {
                return false;
            }
            a.f8397b = iBridgeInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 != 1) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            Bundle bundleExecuteSync = executeSync(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            if (bundleExecuteSync != null) {
                parcel2.writeInt(1);
                bundleExecuteSync.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    Bundle executeSync(Bundle bundle) throws RemoteException;
}
