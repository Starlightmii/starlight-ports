package com.oplus.ota.enterprise.download;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements IEnterpriseDownloadStub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8028a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8028a;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void cancel() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            this.f8028a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final int getState() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            this.f8028a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final boolean isDownloading() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            this.f8028a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void pause() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            this.f8028a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void pauseDueToJob() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            this.f8028a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void registerObserver(String str, IEnterpriseProgressObserver iEnterpriseProgressObserver) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(iEnterpriseProgressObserver);
            this.f8028a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void start(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            if (enterpriseDownloadInfo != null) {
                parcelObtain.writeInt(1);
                enterpriseDownloadInfo.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f8028a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseDownloadStub
    public final void unregisterObserver(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseDownloadStub.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.f8028a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
