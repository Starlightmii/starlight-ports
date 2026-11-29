package com.appaac.haptic.sync;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new androidx.databinding.b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2892c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "loop='" + this.f2891b + "',interval='" + this.f2892c + "'," + this.f2890a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f2890a);
        parcel.writeInt(this.f2891b);
        parcel.writeInt(this.f2892c);
    }
}
