package com.oplus.ota.service;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements IRecruitObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8110a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8110a;
    }

    @Override // com.oplus.ota.service.IRecruitObserver
    public final void updateAccountInfo(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IRecruitObserver.DESCRIPTOR);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8110a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplus.ota.service.IRecruitObserver
    public final void updateRecruitInfo(String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IRecruitObserver.DESCRIPTOR);
            parcelObtain.writeString(str);
            this.f8110a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
