package com.oplus.ota.shelf;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class ShelfInfo implements Parcelable {
    public static final Parcelable.Creator<ShelfInfo> CREATOR = new a4.a(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8131a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8132b = 0;
    public String c = "";
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8133e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8134f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8135g = -1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8136h = (String) e.f8143a.get(-1000);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8137i = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "pkg=" + this.f8131a + ",versionCode=" + this.f8132b + ",verName=" + this.c + ",type=" + this.d + ",path=" + this.f8133e + ",filterResult=" + this.f8134f + ",installState=" + this.f8135g + ",installStateMsg=" + this.f8136h + ",extendedParams=" + this.f8137i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8131a);
        parcel.writeInt(this.f8132b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeString(this.f8133e);
        parcel.writeInt(this.f8134f);
        parcel.writeInt(this.f8135g);
        parcel.writeString(this.f8136h);
        parcel.writeString(this.f8137i);
    }
}
