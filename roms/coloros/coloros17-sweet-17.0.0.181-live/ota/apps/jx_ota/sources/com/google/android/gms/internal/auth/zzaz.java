package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new a4.a(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5226a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5227b;
    public final byte[] c;

    public zzaz(String str, byte[] bArr) {
        i4.l.d(str);
        this.f5227b = str;
        i4.l.d(bArr);
        this.c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5226a);
        s4.a.d0(parcel, 2, this.f5227b, false);
        s4.a.Z(parcel, 3, this.c, false);
        s4.a.j0(parcel, iI0);
    }
}
