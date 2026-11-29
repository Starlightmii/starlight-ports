package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zac> CREATOR = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5157b;
    public final int c;

    public zac(int i9, String str, int i10) {
        this.f5156a = i9;
        this.f5157b = str;
        this.c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5156a);
        s4.a.d0(parcel, 2, this.f5157b, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.j0(parcel, iI0);
    }

    public zac(String str, int i9) {
        this.f5156a = 1;
        this.f5157b = str;
        this.c = i9;
    }
}
