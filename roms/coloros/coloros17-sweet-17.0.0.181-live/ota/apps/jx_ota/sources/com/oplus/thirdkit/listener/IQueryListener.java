package com.oplus.thirdkit.listener;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IQueryListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.thirdkit.listener.IQueryListener";

    public static class Default implements IQueryListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.thirdkit.listener.IQueryListener
        public void onDataReady(String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IQueryListener {
        static final int TRANSACTION_onDataReady = 1;

        public static class Proxy implements IQueryListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IQueryListener.DESCRIPTOR;
            }

            @Override // com.oplus.thirdkit.listener.IQueryListener
            public void onDataReady(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IQueryListener.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IQueryListener.DESCRIPTOR);
        }

        public static IQueryListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IQueryListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IQueryListener)) ? new Proxy(iBinder) : (IQueryListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IQueryListener.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IQueryListener.DESCRIPTOR);
                return true;
            }
            if (i9 != 1) {
                return super.onTransact(i9, parcel, parcel2, i10);
            }
            onDataReady(parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void onDataReady(String str) throws RemoteException;
}
