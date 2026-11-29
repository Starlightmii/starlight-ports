package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzav> CREATOR = new a4.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5222a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5223b;
    public final int c;

    public zzav(String str, int i9) {
        i4.l.d(str);
        this.f5223b = str;
        this.c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5222a);
        s4.a.d0(parcel, 2, this.f5223b, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.j0(parcel, iI0);
    }
}
