package com.oplus.ota.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IRecruitObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.service.IRecruitObserver";

    public static abstract class Stub extends Binder implements IRecruitObserver {
        static final int TRANSACTION_updateAccountInfo = 2;
        static final int TRANSACTION_updateRecruitInfo = 1;

        public Stub() {
            attachInterface(this, IRecruitObserver.DESCRIPTOR);
        }

        public static IRecruitObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRecruitObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRecruitObserver)) {
                return (IRecruitObserver) iInterfaceQueryLocalInterface;
            }
            c cVar = new c();
            cVar.f8110a = iBinder;
            return cVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IRecruitObserver.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IRecruitObserver.DESCRIPTOR);
                return true;
            }
            if (i9 == 1) {
                updateRecruitInfo(parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i9 != 2) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                updateAccountInfo(parcel.readString(), parcel.readInt());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void updateAccountInfo(String str, int i9) throws RemoteException;

    void updateRecruitInfo(String str) throws RemoteException;
}
