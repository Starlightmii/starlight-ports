package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.a;
import e4.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5192b;
    public final boolean c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5195g;

    public zzp(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.f5191a = str;
        this.f5192b = z10;
        this.c = z11;
        this.d = (Context) a.a(IObjectWrapper.Stub.asInterface(iBinder));
        this.f5193e = z12;
        this.f5194f = z13;
        this.f5195g = z14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.d0(parcel, 1, this.f5191a, false);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5192b ? 1 : 0);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4.a.a0(parcel, 4, new a(this.d));
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5193e ? 1 : 0);
        s4.a.h0(parcel, 6, 4);
        parcel.writeInt(this.f5194f ? 1 : 0);
        s4.a.h0(parcel, 8, 4);
        parcel.writeInt(this.f5195g ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
