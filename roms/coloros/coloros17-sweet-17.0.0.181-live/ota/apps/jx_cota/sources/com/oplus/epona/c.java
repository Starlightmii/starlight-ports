package com.oplus.epona;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IBinder f5323a;

    @Override // com.oplus.epona.d
    public final void a(Request request, f fVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.epona.IRemoteTransfer");
            if (request != null) {
                parcelObtain.writeInt(1);
                request.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongBinder((x8.c) fVar);
            if (!this.f5323a.transact(2, parcelObtain, parcelObtain2, 0)) {
                a9.b bVar = a9.b.f187a;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5323a;
    }

    @Override // com.oplus.epona.d
    public final Response b(Request request) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.epona.IRemoteTransfer");
            if (request != null) {
                parcelObtain.writeInt(1);
                request.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.f5323a.transact(1, parcelObtain, parcelObtain2, 0)) {
                a9.b bVar = a9.b.f187a;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? Response.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
