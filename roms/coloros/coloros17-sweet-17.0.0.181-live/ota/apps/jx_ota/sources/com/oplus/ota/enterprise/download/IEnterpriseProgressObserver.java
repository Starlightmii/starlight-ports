package com.oplus.ota.enterprise.download;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IEnterpriseProgressObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.enterprise.download.IEnterpriseProgressObserver";

    public static abstract class Stub extends Binder implements IEnterpriseProgressObserver {
        static final int TRANSACTION_finished = 3;
        static final int TRANSACTION_onDownloadUpdated = 4;
        static final int TRANSACTION_reportHistory = 2;
        static final int TRANSACTION_update = 1;

        public Stub() {
            attachInterface(this, IEnterpriseProgressObserver.DESCRIPTOR);
        }

        public static IEnterpriseProgressObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEnterpriseProgressObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IEnterpriseProgressObserver)) {
                return (IEnterpriseProgressObserver) iInterfaceQueryLocalInterface;
            }
            h hVar = new h();
            hVar.f8029a = iBinder;
            return hVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IEnterpriseProgressObserver.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IEnterpriseProgressObserver.DESCRIPTOR);
                return true;
            }
            if (i9 == 1) {
                update(parcel.readInt(), parcel.readLong(), parcel.readLong());
                parcel2.writeNoException();
            } else if (i9 == 2) {
                reportHistory(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
            } else if (i9 == 3) {
                finished(parcel.readInt() != 0, parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i9 != 4) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                onDownloadUpdated(parcel.readInt() != 0 ? EnterpriseDownloadInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void finished(boolean z10, int i9) throws RemoteException;

    void onDownloadUpdated(EnterpriseDownloadInfo enterpriseDownloadInfo) throws RemoteException;

    void reportHistory(int i9, int i10) throws RemoteException;

    void update(int i9, long j2, long j3) throws RemoteException;
}
