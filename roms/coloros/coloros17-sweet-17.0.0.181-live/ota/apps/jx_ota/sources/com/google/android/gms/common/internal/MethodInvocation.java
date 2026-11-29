package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class MethodInvocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new e4.b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5094b;
    public final int c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5099i;

    public MethodInvocation(int i9, int i10, int i11, long j2, long j3, String str, String str2, int i12, int i13) {
        this.f5093a = i9;
        this.f5094b = i10;
        this.c = i11;
        this.d = j2;
        this.f5095e = j3;
        this.f5096f = str;
        this.f5097g = str2;
        this.f5098h = i12;
        this.f5099i = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5093a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5094b);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.h0(parcel, 4, 8);
        parcel.writeLong(this.d);
        s4.a.h0(parcel, 5, 8);
        parcel.writeLong(this.f5095e);
        s4.a.d0(parcel, 6, this.f5096f, false);
        s4.a.d0(parcel, 7, this.f5097g, false);
        s4.a.h0(parcel, 8, 4);
        parcel.writeInt(this.f5098h);
        s4.a.h0(parcel, 9, 4);
        parcel.writeInt(this.f5099i);
        s4.a.j0(parcel, iI0);
    }
}
