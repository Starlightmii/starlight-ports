package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zat;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zai> CREATOR = new a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zat f5247b;

    public zai(int i9, zat zatVar) {
        this.f5246a = i9;
        this.f5247b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5246a);
        s4.a.c0(parcel, 2, this.f5247b, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
