package com.google.android.gms.auth.api.proxy;

import a4.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ProxyRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4980b;
    public final long c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f4982f;

    public ProxyRequest(int i9, String str, int i10, long j2, byte[] bArr, Bundle bundle) {
        this.f4981e = i9;
        this.f4979a = str;
        this.f4980b = i10;
        this.c = j2;
        this.d = bArr;
        this.f4982f = bundle;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProxyRequest[ url: ");
        sb2.append(this.f4979a);
        sb2.append(", method: ");
        return dc.a.h(sb2, this.f4980b, " ]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.d0(parcel, 1, this.f4979a, false);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f4980b);
        s4.a.h0(parcel, 3, 8);
        parcel.writeLong(this.c);
        s4.a.Z(parcel, 4, this.d, false);
        s4.a.Y(parcel, 5, this.f4982f);
        s4.a.h0(parcel, 1000, 4);
        parcel.writeInt(this.f4981e);
        s4.a.j0(parcel, iI0);
    }
}
