package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new e4.b(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RootTelemetryConfiguration f5075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5076b;
    public final boolean c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5078f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z10, boolean z11, int[] iArr, int i9, int[] iArr2) {
        this.f5075a = rootTelemetryConfiguration;
        this.f5076b = z10;
        this.c = z11;
        this.d = iArr;
        this.f5077e = i9;
        this.f5078f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.c0(parcel, 1, this.f5075a, i9, false);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5076b ? 1 : 0);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        int[] iArr = this.d;
        if (iArr != null) {
            int iI1 = s4.a.i0(4, parcel);
            parcel.writeIntArray(iArr);
            s4.a.j0(parcel, iI1);
        }
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5077e);
        int[] iArr2 = this.f5078f;
        if (iArr2 != null) {
            int iI2 = s4.a.i0(6, parcel);
            parcel.writeIntArray(iArr2);
            s4.a.j0(parcel, iI2);
        }
        s4.a.j0(parcel, iI0);
    }
}
