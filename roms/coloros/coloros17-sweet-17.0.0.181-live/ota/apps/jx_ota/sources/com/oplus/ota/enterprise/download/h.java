package com.oplus.ota.enterprise.download;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements IEnterpriseProgressObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8029a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8029a;
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void finished(boolean z10, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseProgressObserver.DESCRIPTOR);
            parcelObtain.writeInt(z10 ? 1 : 0);
            parcelObtain.writeInt(i9);
            this.f8029a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void onDownloadUpdated(EnterpriseDownloadInfo enterpriseDownloadInfo) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseProgressObserver.DESCRIPTOR);
            if (enterpriseDownloadInfo != null) {
                parcelObtain.writeInt(1);
                enterpriseDownloadInfo.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f8029a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void reportHistory(int i9, int i10) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseProgressObserver.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            parcelObtain.writeInt(i10);
            this.f8029a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.enterprise.download.IEnterpriseProgressObserver
    public final void update(int i9, long j2, long j3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IEnterpriseProgressObserver.DESCRIPTOR);
            parcelObtain.writeInt(i9);
            parcelObtain.writeLong(j2);
            parcelObtain.writeLong(j3);
            this.f8029a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
