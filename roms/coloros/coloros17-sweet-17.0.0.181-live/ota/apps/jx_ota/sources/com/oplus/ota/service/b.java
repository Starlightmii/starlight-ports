package com.oplus.ota.service;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements IOTAUICtrl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8109a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8109a;
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void cancelDownload() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void checkLocalFile(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8109a.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void deleteOtaData() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(12, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void descriptionErrFeedback(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.f8109a.transact(17, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void pauseDownload() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void rebootToSwitchSlot() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final boolean registerRecruitObserver(int i9, IRecruitObserver iRecruitObserver) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            parcelObtain.writeStrongInterface(iRecruitObserver);
            this.f8109a.transact(15, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final boolean registerUpdateObserver(int i9, IStatusObserver iStatusObserver) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            parcelObtain.writeStrongInterface(iStatusObserver);
            this.f8109a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startABUpdate() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startDownload(int i9, String str) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            parcelObtain.writeString(str);
            this.f8109a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startInstall(boolean z10) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(z10 ? 1 : 0);
            this.f8109a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryAccountInfo(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.f8109a.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryRecruitInfo() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(13, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void startQueryUpdate() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void tasteUpdateData() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            this.f8109a.transact(11, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void unRegisterRecruitObserver(int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            this.f8109a.transact(16, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IOTAUICtrl
    public final void unRegisterUpdateObserver(int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IOTAUICtrl.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            this.f8109a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
