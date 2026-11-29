package com.google.android.setupcompat;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ISetupCompatService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f5927a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5927a;
    }

    @Override // com.google.android.setupcompat.ISetupCompatService
    public final void logMetric(int i9, Bundle bundle, Bundle bundle2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.setupcompat.ISetupCompatService");
            parcelObtain.writeInt(i9);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (bundle2 != null) {
                parcelObtain.writeInt(1);
                bundle2.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f5927a.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.setupcompat.ISetupCompatService
    public final void validateActivity(String str, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.setupcompat.ISetupCompatService");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f5927a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
