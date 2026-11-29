package com.oplusos.sau.aidl;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class AppUpdateInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a4.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8355b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8358g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8359h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f8360i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f8361j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f8362p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f8363r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f8364s;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "pkg=" + this.f8362p + ",newVersion=" + this.f8354a + ",verName=" + this.f8363r + ",currentSize=" + this.f8359h + ",totalSize=" + this.f8360i + ",downloadSpeed=" + this.f8361j + ",downloadState=" + this.f8356e + ",stateFlag=" + this.f8357f + ",isAutoDownload=" + this.f8355b + ",isAutoInstall=" + this.c + ",canUseOld=" + this.d + ",description=" + this.f8364s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8362p);
        parcel.writeInt(this.f8354a);
        parcel.writeString(this.f8363r);
        parcel.writeString(this.f8364s);
        parcel.writeLong(this.f8359h);
        parcel.writeLong(this.f8360i);
        parcel.writeLong(this.f8361j);
        parcel.writeInt(this.f8355b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f8356e);
        parcel.writeInt(this.f8357f);
        parcel.writeInt(this.f8358g);
    }
}
