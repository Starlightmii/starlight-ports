package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new e4.b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5101b;
    public final boolean c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5102e;

    public RootTelemetryConfiguration(int i9, boolean z10, boolean z11, int i10, int i11) {
        this.f5100a = i9;
        this.f5101b = z10;
        this.c = z11;
        this.d = i10;
        this.f5102e = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5100a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5101b ? 1 : 0);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5102e);
        s4.a.j0(parcel, iI0);
    }
}
