package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements l {
    public static final Parcelable.Creator<zaa> CREATOR = new a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5243b;
    public final Intent c;

    public zaa(int i9, int i10, Intent intent) {
        this.f5242a = i9;
        this.f5243b = i10;
        this.c = intent;
    }

    @Override // com.google.android.gms.common.api.l
    public final Status a() {
        return this.f5243b == 0 ? Status.f5029e : Status.f5032h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5242a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5243b);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
