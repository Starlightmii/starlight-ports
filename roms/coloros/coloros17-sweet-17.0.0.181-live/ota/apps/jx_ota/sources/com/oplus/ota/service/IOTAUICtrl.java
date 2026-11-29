package com.oplus.ota.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IOTAUICtrl extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.service.IOTAUICtrl";

    public static abstract class Stub extends Binder implements IOTAUICtrl {
        static final int TRANSACTION_cancelDownload = 4;
        static final int TRANSACTION_checkLocalFile = 10;
        static final int TRANSACTION_deleteOtaData = 12;
        static final int TRANSACTION_descriptionErrFeedback = 17;
        static final int TRANSACTION_pauseDownload = 3;
        static final int TRANSACTION_rebootToSwitchSlot = 9;
        static final int TRANSACTION_registerRecruitObserver = 15;
        static final int TRANSACTION_registerUpdateObserver = 7;
        static final int TRANSACTION_startABUpdate = 8;
        static final int TRANSACTION_startDownload = 2;
        static final int TRANSACTION_startInstall = 5;
        static final int TRANSACTION_startQueryAccountInfo = 14;
        static final int TRANSACTION_startQueryRecruitInfo = 13;
        static final int TRANSACTION_startQueryUpdate = 1;
        static final int TRANSACTION_tasteUpdateData = 11;
        static final int TRANSACTION_unRegisterRecruitObserver = 16;
        static final int TRANSACTION_unRegisterUpdateObserver = 6;

        public Stub() {
            attachInterface(this, IOTAUICtrl.DESCRIPTOR);
        }

        public static IOTAUICtrl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOTAUICtrl.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IOTAUICtrl)) {
                return (IOTAUICtrl) iInterfaceQueryLocalInterface;
            }
            b bVar = new b();
            bVar.f8109a = iBinder;
            return bVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IOTAUICtrl.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IOTAUICtrl.DESCRIPTOR);
                return true;
            }
            switch (i9) {
                case 1:
                    startQueryUpdate();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    startDownload(parcel.readInt(), parcel.readString());
                    return true;
                case 3:
                    pauseDownload();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    cancelDownload();
                    parcel2.writeNoException();
                    return true;
                case 5:
                    startInstall(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    unRegisterUpdateObserver(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    boolean zRegisterUpdateObserver = registerUpdateObserver(parcel.readInt(), IStatusObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterUpdateObserver ? 1 : 0);
                    return true;
                case 8:
                    startABUpdate();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    rebootToSwitchSlot();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    checkLocalFile(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    tasteUpdateData();
                    parcel2.writeNoException();
                    return true;
                case 12:
                    deleteOtaData();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    startQueryRecruitInfo();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    startQueryAccountInfo(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    boolean zRegisterRecruitObserver = registerRecruitObserver(parcel.readInt(), IRecruitObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterRecruitObserver ? 1 : 0);
                    return true;
                case 16:
                    unRegisterRecruitObserver(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 17:
                    descriptionErrFeedback(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }
    }

    void cancelDownload() throws RemoteException;

    void checkLocalFile(String str, int i9) throws RemoteException;

    void deleteOtaData() throws RemoteException;

    void descriptionErrFeedback(String str, String str2) throws RemoteException;

    void pauseDownload() throws RemoteException;

    void rebootToSwitchSlot() throws RemoteException;

    boolean registerRecruitObserver(int i9, IRecruitObserver iRecruitObserver) throws RemoteException;

    boolean registerUpdateObserver(int i9, IStatusObserver iStatusObserver) throws RemoteException;

    void startABUpdate() throws RemoteException;

    void startDownload(int i9, String str) throws RemoteException;

    void startInstall(boolean z10) throws RemoteException;

    void startQueryAccountInfo(String str) throws RemoteException;

    void startQueryRecruitInfo() throws RemoteException;

    void startQueryUpdate() throws RemoteException;

    void tasteUpdateData() throws RemoteException;

    void unRegisterRecruitObserver(int i9) throws RemoteException;

    void unRegisterUpdateObserver(int i9) throws RemoteException;
}
