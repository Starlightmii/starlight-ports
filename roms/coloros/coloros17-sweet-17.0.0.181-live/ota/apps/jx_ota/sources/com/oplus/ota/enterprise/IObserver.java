package com.oplus.ota.enterprise;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.enterprise.IObserver";

    public static abstract class Stub extends Binder implements IObserver {
        static final int TRANSACTION_abUpdateError = 14;
        static final int TRANSACTION_abUpdateFinalizing = 12;
        static final int TRANSACTION_abUpdateLowMemory = 15;
        static final int TRANSACTION_abUpdateProgress = 10;
        static final int TRANSACTION_abUpdateSuccess = 13;
        static final int TRANSACTION_abUpdateVerifying = 11;
        static final int TRANSACTION_abUpdateWaiting = 8;
        static final int TRANSACTION_downloadError = 4;
        static final int TRANSACTION_downloadFailed = 3;
        static final int TRANSACTION_downloadFinished = 6;
        static final int TRANSACTION_downloadPause = 2;
        static final int TRANSACTION_hasUpdate = 1;
        static final int TRANSACTION_showVerifyResult = 7;
        static final int TRANSACTION_update = 5;
        static final int TRANSACTION_updateLoading = 9;

        public Stub() {
            attachInterface(this, IObserver.DESCRIPTOR);
        }

        public static IObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IObserver)) {
                return (IObserver) iInterfaceQueryLocalInterface;
            }
            e eVar = new e();
            eVar.f8030a = iBinder;
            return eVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IObserver.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IObserver.DESCRIPTOR);
                return true;
            }
            switch (i9) {
                case 1:
                    hasUpdate(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    downloadPause(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    downloadFailed(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    downloadError();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    update();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    downloadFinished(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    showVerifyResult(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    abUpdateWaiting();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    updateLoading();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    abUpdateProgress(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    abUpdateVerifying(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    abUpdateFinalizing(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    abUpdateSuccess();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    abUpdateError(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    abUpdateLowMemory();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }
    }

    void abUpdateError(int i9) throws RemoteException;

    void abUpdateFinalizing(float f3) throws RemoteException;

    void abUpdateLowMemory() throws RemoteException;

    void abUpdateProgress(float f3) throws RemoteException;

    void abUpdateSuccess() throws RemoteException;

    void abUpdateVerifying(float f3) throws RemoteException;

    void abUpdateWaiting() throws RemoteException;

    void downloadError() throws RemoteException;

    void downloadFailed(int i9) throws RemoteException;

    void downloadFinished(boolean z10) throws RemoteException;

    void downloadPause(int i9) throws RemoteException;

    void hasUpdate(int i9) throws RemoteException;

    void showVerifyResult(int i9, int i10) throws RemoteException;

    void update() throws RemoteException;

    void updateLoading() throws RemoteException;
}
