package com.oplus.ota.shelf;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class Request implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new a4.a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f8128b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "methodName=" + this.f8127a + ",bundle=" + this.f8128b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8127a);
        parcel.writeBundle(this.f8128b);
    }
}
