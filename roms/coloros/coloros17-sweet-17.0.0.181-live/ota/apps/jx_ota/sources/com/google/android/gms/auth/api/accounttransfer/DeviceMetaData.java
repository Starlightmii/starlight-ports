package com.google.android.gms.auth.api.accounttransfer;

import a4.a;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class DeviceMetaData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4958b;
    public final long c;
    public final boolean d;

    public DeviceMetaData(int i9, boolean z10, long j2, boolean z11) {
        this.f4957a = i9;
        this.f4958b = z10;
        this.c = j2;
        this.d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4957a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f4958b ? 1 : 0);
        s4.a.h0(parcel, 3, 8);
        parcel.writeLong(this.c);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
