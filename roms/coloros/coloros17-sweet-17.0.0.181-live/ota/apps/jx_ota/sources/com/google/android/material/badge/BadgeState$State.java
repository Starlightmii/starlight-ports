package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f5297b;
    public Integer c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Locale f5300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f5301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5303j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f5304p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f5306s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f5307t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f5308u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f5309v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f5310w;
    public Integer x;
    public int d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5298e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5299f = -2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Boolean f5305r = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f5296a);
        parcel.writeSerializable(this.f5297b);
        parcel.writeSerializable(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f5298e);
        parcel.writeInt(this.f5299f);
        CharSequence charSequence = this.f5301h;
        parcel.writeString(charSequence == null ? null : charSequence.toString());
        parcel.writeInt(this.f5302i);
        parcel.writeSerializable(this.f5304p);
        parcel.writeSerializable(this.f5306s);
        parcel.writeSerializable(this.f5307t);
        parcel.writeSerializable(this.f5308u);
        parcel.writeSerializable(this.f5309v);
        parcel.writeSerializable(this.f5310w);
        parcel.writeSerializable(this.x);
        parcel.writeSerializable(this.f5305r);
        parcel.writeSerializable(this.f5300g);
    }
}
