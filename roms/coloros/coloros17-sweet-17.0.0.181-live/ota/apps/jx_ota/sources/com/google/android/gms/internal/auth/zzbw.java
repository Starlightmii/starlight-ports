package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbw> CREATOR = new a4.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5231b;

    public zzbw(int i9, String str) {
        this.f5230a = i9;
        this.f5231b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5230a);
        s4.a.d0(parcel, 2, this.f5231b, false);
        s4.a.j0(parcel, iI0);
    }
}
