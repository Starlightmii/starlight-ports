package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new e4.b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5136b;
    public final int c;
    public final Scope[] d;

    public zax(int i9, int i10, int i11, Scope[] scopeArr) {
        this.f5135a = i9;
        this.f5136b = i10;
        this.c = i11;
        this.d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5135a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5136b);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.f0(parcel, 4, this.d, i9);
        s4.a.j0(parcel, iI0);
    }
}
