package com.oplus.ota.enterprise;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements IOTAAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f7996a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7996a;
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void cancelDownload() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            this.f7996a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void pauseDownload() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            this.f7996a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void rebootToSwitchSlot() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            this.f7996a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final boolean registerUpdateObserver(IObserver iObserver) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            parcelObtain.writeStrongInterface(iObserver);
            this.f7996a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startABUpdate() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            this.f7996a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startDownload(int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            this.f7996a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startInstall(boolean z10) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            parcelObtain.writeInt(z10 ? 1 : 0);
            this.f7996a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startQueryUpdate(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.f7996a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void unRegisterUpdateObserver() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAAction.DESCRIPTOR);
            this.f7996a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
