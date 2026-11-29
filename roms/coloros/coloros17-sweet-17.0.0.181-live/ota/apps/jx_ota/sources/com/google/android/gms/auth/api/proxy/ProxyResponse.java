package com.google.android.gms.auth.api.proxy;

import a4.a;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ProxyResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f4984b;
    public final int c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f4986f;

    public ProxyResponse(int i9, int i10, PendingIntent pendingIntent, int i11, Bundle bundle, byte[] bArr) {
        this.f4985e = i9;
        this.f4983a = i10;
        this.c = i11;
        this.f4986f = bundle;
        this.d = bArr;
        this.f4984b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4983a);
        s4.a.c0(parcel, 2, this.f4984b, i9, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.Y(parcel, 4, this.f4986f);
        s4.a.Z(parcel, 5, this.d, false);
        s4.a.h0(parcel, 1000, 4);
        parcel.writeInt(this.f4985e);
        s4.a.j0(parcel, iI0);
    }
}
