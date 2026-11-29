package com.google.android.gms.common;

import a.a;
import a8.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new b(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5197b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5198e;

    public zzr(boolean z10, String str, int i9, int i10, long j2) {
        this.f5196a = z10;
        this.f5197b = str;
        this.c = e.V(i9) - 1;
        this.d = a.U(i10) - 1;
        this.f5198e = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5196a ? 1 : 0);
        s4.a.d0(parcel, 2, this.f5197b, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4.a.h0(parcel, 5, 8);
        parcel.writeLong(this.f5198e);
        s4.a.j0(parcel, iI0);
    }
}
