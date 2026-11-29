package com.oplus.ota.enterprise.download;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IEnterpriseDownloadStub extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.enterprise.download.IEnterpriseDownloadStub";

    public static abstract class Stub extends Binder implements IEnterpriseDownloadStub {
        static final int TRANSACTION_cancel = 5;
        static final int TRANSACTION_getState = 1;
        static final int TRANSACTION_isDownloading = 8;
        static final int TRANSACTION_pause = 3;
        static final int TRANSACTION_pauseDueToJob = 4;
        static final int TRANSACTION_registerObserver = 6;
        static final int TRANSACTION_start = 2;
        static final int TRANSACTION_unregisterObserver = 7;

        public Stub() {
            attachInterface(this, IEnterpriseDownloadStub.DESCRIPTOR);
        }

        public static IEnterpriseDownloadStub asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IEnterpriseDownloadStub.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IEnterpriseDownloadStub)) {
                return (IEnterpriseDownloadStub) iInterfaceQueryLocalInterface;
            }
            g gVar = new g();
            gVar.f8028a = iBinder;
            return gVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IEnterpriseDownloadStub.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IEnterpriseDownloadStub.DESCRIPTOR);
                return true;
            }
            switch (i9) {
                case 1:
                    int state = getState();
                    parcel2.writeNoException();
                    parcel2.writeInt(state);
                    return true;
                case 2:
                    start(parcel.readInt() != 0 ? EnterpriseDownloadInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    pause();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    pauseDueToJob();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    cancel();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    registerObserver(parcel.readString(), IEnterpriseProgressObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    unregisterObserver(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    boolean zIsDownloading = isDownloading();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDownloading ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }
    }

    void cancel() throws RemoteException;

    int getState() throws RemoteException;

    boolean isDownloading() throws RemoteException;

    void pause() throws RemoteException;

    void pauseDueToJob() throws RemoteException;

    void registerObserver(String str, IEnterpriseProgressObserver iEnterpriseProgressObserver) throws RemoteException;

    void start(EnterpriseDownloadInfo enterpriseDownloadInfo) throws RemoteException;

    void unregisterObserver(String str) throws RemoteException;
}
