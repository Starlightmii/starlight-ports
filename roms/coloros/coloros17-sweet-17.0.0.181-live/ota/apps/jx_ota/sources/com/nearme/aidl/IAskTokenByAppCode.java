package com.nearme.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.service.accountsdk.UCServiceConstant;

/* JADX INFO: loaded from: classes.dex */
public interface IAskTokenByAppCode extends IInterface {

    public static class Default implements IAskTokenByAppCode {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public void registerCallback(ICallBack iCallBack) throws RemoteException {
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqReSignin(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqSwitchAccount(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public UserEntity reqToken(String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.nearme.aidl.IAskTokenByAppCode
        public void unregisterCallback(ICallBack iCallBack) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAskTokenByAppCode {
        private static final String DESCRIPTOR = UCServiceConstant.getProviderAIDLDesAskTokenByAppCodeXor8();
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_reqReSignin = 4;
        static final int TRANSACTION_reqSwitchAccount = 5;
        static final int TRANSACTION_reqToken = 3;
        static final int TRANSACTION_unregisterCallback = 2;

        public static class Proxy implements IAskTokenByAppCode {
            public static IAskTokenByAppCode sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public void registerCallback(ICallBack iCallBack) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallBack != null ? iCallBack.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerCallback(iCallBack);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqReSignin(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqReSignin(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? UserEntity.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqSwitchAccount(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqSwitchAccount(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? UserEntity.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public UserEntity reqToken(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().reqToken(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? UserEntity.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.nearme.aidl.IAskTokenByAppCode
            public void unregisterCallback(ICallBack iCallBack) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallBack != null ? iCallBack.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterCallback(iCallBack);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IAskTokenByAppCode asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAskTokenByAppCode)) ? new Proxy(iBinder) : (IAskTokenByAppCode) iInterfaceQueryLocalInterface;
        }

        public static IAskTokenByAppCode getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAskTokenByAppCode iAskTokenByAppCode) {
            if (Proxy.sDefaultImpl != null || iAskTokenByAppCode == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAskTokenByAppCode;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
            String str = DESCRIPTOR;
            if (i9 == 1) {
                parcel.enforceInterface(str);
                registerCallback(ICallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i9 == 2) {
                parcel.enforceInterface(str);
                unregisterCallback(ICallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i9 == 3) {
                parcel.enforceInterface(str);
                UserEntity userEntityReqToken = reqToken(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (userEntityReqToken != null) {
                    parcel2.writeInt(1);
                    userEntityReqToken.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i9 == 4) {
                parcel.enforceInterface(str);
                UserEntity userEntityReqReSignin = reqReSignin(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                if (userEntityReqReSignin != null) {
                    parcel2.writeInt(1);
                    userEntityReqReSignin.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i9 != 5) {
                if (i9 != 1598968902) {
                    return super.onTransact(i9, parcel, parcel2, i10);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            UserEntity userEntityReqSwitchAccount = reqSwitchAccount(parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            if (userEntityReqSwitchAccount != null) {
                parcel2.writeInt(1);
                userEntityReqSwitchAccount.writeToParcel(parcel2, 1);
            } else {
                parcel2.writeInt(0);
            }
            return true;
        }
    }

    void registerCallback(ICallBack iCallBack) throws RemoteException;

    UserEntity reqReSignin(String str, String str2) throws RemoteException;

    UserEntity reqSwitchAccount(String str, String str2) throws RemoteException;

    UserEntity reqToken(String str, String str2) throws RemoteException;

    void unregisterCallback(ICallBack iCallBack) throws RemoteException;
}
