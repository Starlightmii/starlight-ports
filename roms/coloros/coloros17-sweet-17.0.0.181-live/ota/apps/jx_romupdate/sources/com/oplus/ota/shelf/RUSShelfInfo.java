package com.oplus.ota.shelf;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a9;
import defpackage.sb;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class RUSShelfInfo implements Parcelable {
    public static final Parcelable.Creator<RUSShelfInfo> CREATOR = new sb(1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public ArrayList g;
    public String h;
    public int i;
    public int j;
    public String k;
    public transient boolean l;
    public transient byte[] m;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RUSShelfInfo{fileName='");
        sb.append(this.a);
        sb.append("', businessCode='");
        sb.append(this.c);
        sb.append("', version='");
        sb.append(this.e);
        sb.append("', md5='");
        sb.append(this.f);
        sb.append("', packageNames=");
        sb.append(this.g);
        sb.append(", isTxt='");
        sb.append(this.h);
        sb.append("', type=");
        sb.append(this.i);
        sb.append(", resultCode=");
        sb.append(this.j);
        sb.append(", extendedParams='");
        return a9.f(sb, this.k, "'}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.h);
        parcel.writeList(this.g);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
    }
}
