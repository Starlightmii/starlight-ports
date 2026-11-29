package com.oplus.ota.shelf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Response implements Parcelable {
    public static final Parcelable.Creator<Response> CREATOR = new a4.a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8130b;
    public Bundle c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "methodName=" + this.f8129a + "resultCode=" + this.f8130b + ",bundle=" + this.c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8129a);
        parcel.writeInt(this.f8130b);
        parcel.writeBundle(this.c);
    }
}
