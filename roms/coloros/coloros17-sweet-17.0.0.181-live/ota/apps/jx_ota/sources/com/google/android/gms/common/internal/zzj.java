package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new e4.b(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f5138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Feature[] f5139b;
    public int c;
    public ConnectionTelemetryConfiguration d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.Y(parcel, 1, this.f5138a);
        s4.a.f0(parcel, 2, this.f5139b, i9);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.c0(parcel, 4, this.d, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
