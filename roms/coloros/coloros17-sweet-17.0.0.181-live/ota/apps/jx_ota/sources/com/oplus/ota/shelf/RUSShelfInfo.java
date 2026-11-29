package com.oplus.ota.shelf;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class RUSShelfInfo implements Parcelable {
    public static final Parcelable.Creator<RUSShelfInfo> CREATOR = new a4.a(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8118a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f8119b = "";
    public String c = "";
    public String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f8120e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f8121f = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8123h = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f8122g = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8124i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8125j = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f8126p = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RUSShelfInfo{fileName='");
        sb2.append(this.f8118a);
        sb2.append("'filePath='");
        sb2.append(this.f8119b);
        sb2.append("', businessCode='");
        sb2.append(this.c);
        sb2.append("', fileSize='");
        sb2.append(this.d);
        sb2.append("', version='");
        sb2.append(this.f8120e);
        sb2.append("', sourceMd5='");
        sb2.append(this.f8121f);
        sb2.append("', packageNames=");
        sb2.append(this.f8122g);
        sb2.append(", isTxt='");
        sb2.append(this.f8123h);
        sb2.append("', type=");
        sb2.append(this.f8124i);
        sb2.append(", resultCode=");
        sb2.append(this.f8125j);
        sb2.append(", extendedParams='");
        return androidx.view.e.p(sb2, this.f8126p, "', needInsert=false, needUpdateDB=false}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f8118a);
        parcel.writeString(this.f8119b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.f8120e);
        parcel.writeString(this.f8121f);
        parcel.writeString(this.f8123h);
        parcel.writeList(this.f8122g);
        parcel.writeInt(this.f8124i);
        parcel.writeInt(this.f8125j);
        parcel.writeString(this.f8126p);
    }
}
