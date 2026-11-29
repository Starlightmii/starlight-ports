package com.oplus.ota.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IStatusObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.service.IStatusObserver";

    public static abstract class Stub extends Binder implements IStatusObserver {
        static final int TRANSACTION_abUpdateError = 15;
        static final int TRANSACTION_abUpdateFinalizing = 13;
        static final int TRANSACTION_abUpdateLowMemory = 16;
        static final int TRANSACTION_abUpdateProgress = 11;
        static final int TRANSACTION_abUpdateSuccess = 14;
        static final int TRANSACTION_abUpdateVerifying = 12;
        static final int TRANSACTION_abUpdateWaiting = 9;
        static final int TRANSACTION_changeLoadingFragment = 20;
        static final int TRANSACTION_clearIntentAndShowLoading = 26;
        static final int TRANSACTION_downLoadFinished = 6;
        static final int TRANSACTION_downloadError = 4;
        static final int TRANSACTION_downloadFailed = 3;
        static final int TRANSACTION_downloadPause = 2;
        static final int TRANSACTION_downloadTasteLimitFailed = 8;
        static final int TRANSACTION_hasUpdate = 1;
        static final int TRANSACTION_localPackageMatched = 17;
        static final int TRANSACTION_localUpdateFailed = 18;
        static final int TRANSACTION_localUpdateForbid = 19;
        static final int TRANSACTION_noneAbUpdateLowMemory = 23;
        static final int TRANSACTION_notifyStateChange = 25;
        static final int TRANSACTION_refreshUIBystate = 24;
        static final int TRANSACTION_showDownloadLowMemory = 21;
        static final int TRANSACTION_showUpdateLowPower = 22;
        static final int TRANSACTION_showVerifyResult = 7;
        static final int TRANSACTION_updateDownloadProgress = 5;
        static final int TRANSACTION_updateLoading = 10;

        public Stub() {
            attachInterface(this, IStatusObserver.DESCRIPTOR);
        }

        public static IStatusObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IStatusObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IStatusObserver)) {
                return (IStatusObserver) iInterfaceQueryLocalInterface;
            }
            d dVar = new d();
            dVar.f8111a = iBinder;
            return dVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IStatusObserver.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IStatusObserver.DESCRIPTOR);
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
                    downloadFailed();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    downloadError();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    updateDownloadProgress();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    downLoadFinished(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    showVerifyResult(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    downloadTasteLimitFailed();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    abUpdateWaiting();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    updateLoading();
                    parcel2.writeNoException();
                    return true;
                case 11:
                    abUpdateProgress(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    abUpdateVerifying(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    abUpdateFinalizing(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    abUpdateSuccess();
                    parcel2.writeNoException();
                    return true;
                case 15:
                    abUpdateError(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    abUpdateLowMemory();
                    parcel2.writeNoException();
                    return true;
                case 17:
                    localPackageMatched();
                    parcel2.writeNoException();
                    return true;
                case 18:
                    localUpdateFailed(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    localUpdateForbid(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 20:
                    changeLoadingFragment();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    showDownloadLowMemory();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    showUpdateLowPower();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    noneAbUpdateLowMemory();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    refreshUIBystate();
                    parcel2.writeNoException();
                    return true;
                case 25:
                    notifyStateChange(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 26:
                    clearIntentAndShowLoading();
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

    void changeLoadingFragment() throws RemoteException;

    void clearIntentAndShowLoading() throws RemoteException;

    void downLoadFinished(boolean z10) throws RemoteException;

    void downloadError() throws RemoteException;

    void downloadFailed() throws RemoteException;

    void downloadPause(int i9) throws RemoteException;

    void downloadTasteLimitFailed() throws RemoteException;

    void hasUpdate(int i9) throws RemoteException;

    void localPackageMatched() throws RemoteException;

    void localUpdateFailed(int i9) throws RemoteException;

    void localUpdateForbid(int i9) throws RemoteException;

    void noneAbUpdateLowMemory() throws RemoteException;

    void notifyStateChange(int i9) throws RemoteException;

    void refreshUIBystate() throws RemoteException;

    void showDownloadLowMemory() throws RemoteException;

    void showUpdateLowPower() throws RemoteException;

    void showVerifyResult(int i9, int i10) throws RemoteException;

    void updateDownloadProgress() throws RemoteException;

    void updateLoading() throws RemoteException;
}
