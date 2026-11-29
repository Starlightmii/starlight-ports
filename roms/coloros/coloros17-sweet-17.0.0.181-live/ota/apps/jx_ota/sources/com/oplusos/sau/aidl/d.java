package com.oplusos.sau.aidl;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f8394a;

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, int i9, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            parcelObtain.writeString(str2);
            this.f8394a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f8394a;
    }

    @Override // com.oplusos.sau.aidl.b
    public final void b(String str, long j2, long j3, long j4, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j2);
            parcelObtain.writeLong(j3);
            parcelObtain.writeLong(j4);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(5, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void c(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(6, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void d(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(4, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void b(String str, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, AppUpdateInfo appUpdateInfo) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            if (appUpdateInfo != null) {
                parcelObtain.writeInt(1);
                appUpdateInfo.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f8394a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, DataresUpdateInfo dataresUpdateInfo) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            if (dataresUpdateInfo != null) {
                parcelObtain.writeInt(1);
                dataresUpdateInfo.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f8394a.transact(7, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.oplusos.sau.aidl.b
    public final void a(String str, long j2, long j3, long j4, int i9) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(b.a.f8385a);
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j2);
            parcelObtain.writeLong(j3);
            parcelObtain.writeLong(j4);
            parcelObtain.writeInt(i9);
            this.f8394a.transact(8, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
