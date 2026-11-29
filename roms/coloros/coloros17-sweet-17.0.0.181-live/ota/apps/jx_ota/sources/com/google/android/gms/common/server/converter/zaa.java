package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringToIntConverter f5155b;

    public zaa(int i9, StringToIntConverter stringToIntConverter) {
        this.f5154a = i9;
        this.f5155b = stringToIntConverter;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5154a);
        s4.a.c0(parcel, 2, this.f5155b, i9, false);
        s4.a.j0(parcel, iI0);
    }

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f5154a = 1;
        this.f5155b = stringToIntConverter;
    }
}
