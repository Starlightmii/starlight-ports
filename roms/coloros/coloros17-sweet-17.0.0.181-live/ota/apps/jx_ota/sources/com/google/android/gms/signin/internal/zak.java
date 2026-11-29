package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectionResult f5249b;
    public final zav c;

    public zak(int i9, ConnectionResult connectionResult, zav zavVar) {
        this.f5248a = i9;
        this.f5249b = connectionResult;
        this.c = zavVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5248a);
        s4.a.c0(parcel, 2, this.f5249b, i9, false);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
