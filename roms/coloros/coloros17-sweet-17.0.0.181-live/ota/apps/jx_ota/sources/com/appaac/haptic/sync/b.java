package com.appaac.haptic.sync;

import android.os.Parcel;
import android.os.Parcelable;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3077b;
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "loop='" + this.f3077b + "',interval='" + this.c + "'," + this.f3076a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3076a);
        parcel.writeInt(this.f3077b);
        parcel.writeInt(this.c);
    }
}
