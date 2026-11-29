package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.b;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f4214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f4215c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Locale f4218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f4219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4220i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f4221k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f4223m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Integer f4224n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Integer f4225o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Integer f4226p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f4227q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Integer f4228r;
    public int d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4216e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4217f = -2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f4222l = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f4213a);
        parcel.writeSerializable(this.f4214b);
        parcel.writeSerializable(this.f4215c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f4216e);
        parcel.writeInt(this.f4217f);
        CharSequence charSequence = this.f4219h;
        parcel.writeString(charSequence == null ? null : charSequence.toString());
        parcel.writeInt(this.f4220i);
        parcel.writeSerializable(this.f4221k);
        parcel.writeSerializable(this.f4223m);
        parcel.writeSerializable(this.f4224n);
        parcel.writeSerializable(this.f4225o);
        parcel.writeSerializable(this.f4226p);
        parcel.writeSerializable(this.f4227q);
        parcel.writeSerializable(this.f4228r);
        parcel.writeSerializable(this.f4222l);
        parcel.writeSerializable(this.f4218g);
    }
}
