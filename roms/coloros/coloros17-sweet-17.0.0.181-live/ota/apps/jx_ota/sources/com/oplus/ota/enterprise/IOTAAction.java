package com.oplus.ota.enterprise;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IOTAAction extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ota.enterprise.IOTAAction";

    public static abstract class Stub extends Binder implements IOTAAction {
        static final int TRANSACTION_cancelDownload = 4;
        static final int TRANSACTION_pauseDownload = 3;
        static final int TRANSACTION_rebootToSwitchSlot = 7;
        static final int TRANSACTION_registerUpdateObserver = 9;
        static final int TRANSACTION_startABUpdate = 6;
        static final int TRANSACTION_startDownload = 2;
        static final int TRANSACTION_startInstall = 5;
        static final int TRANSACTION_startQueryUpdate = 1;
        static final int TRANSACTION_unRegisterUpdateObserver = 8;

        public Stub() {
            attachInterface(this, IOTAAction.DESCRIPTOR);
        }

        public static IOTAAction asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOTAAction.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IOTAAction)) {
                return (IOTAAction) iInterfaceQueryLocalInterface;
            }
            d dVar = new d();
            dVar.f7996a = iBinder;
            return dVar;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            if (i9 >= 1 && i9 <= 16777215) {
                parcel.enforceInterface(IOTAAction.DESCRIPTOR);
            }
            if (i9 == 1598968902) {
                parcel2.writeString(IOTAAction.DESCRIPTOR);
                return true;
            }
            switch (i9) {
                case 1:
                    startQueryUpdate(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    startDownload(parcel.readInt());
                    parcel2.writeNoException();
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
                    startABUpdate();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    rebootToSwitchSlot();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    unRegisterUpdateObserver();
                    parcel2.writeNoException();
                    return true;
                case 9:
                    boolean zRegisterUpdateObserver = registerUpdateObserver(IObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterUpdateObserver ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i9, parcel, parcel2, i10);
            }
        }
    }

    void cancelDownload() throws RemoteException;

    void pauseDownload() throws RemoteException;

    void rebootToSwitchSlot() throws RemoteException;

    boolean registerUpdateObserver(IObserver iObserver) throws RemoteException;

    void startABUpdate() throws RemoteException;

    void startDownload(int i9) throws RemoteException;

    void startInstall(boolean z10) throws RemoteException;

    void startQueryUpdate(String str) throws RemoteException;

    void unRegisterUpdateObserver() throws RemoteException;
}
