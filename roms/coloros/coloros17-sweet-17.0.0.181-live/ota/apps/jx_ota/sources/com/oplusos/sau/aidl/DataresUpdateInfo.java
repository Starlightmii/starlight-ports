package com.oplusos.sau.aidl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class DataresUpdateInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a4.a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8366b;
    public int c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8370h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "busCode=" + this.f8365a + ", currentVersion=" + this.f8366b + ", newVersion=" + this.c + ", currentSize=" + this.d + ", downloadSpeed=" + this.f8368f + ", downloadStatus=" + this.f8369g + ", flag=" + this.f8370h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8365a);
        parcel.writeInt(this.f8366b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.f8367e);
        parcel.writeLong(this.f8368f);
        parcel.writeInt(this.f8369g);
        parcel.writeInt(this.f8370h);
    }
}
