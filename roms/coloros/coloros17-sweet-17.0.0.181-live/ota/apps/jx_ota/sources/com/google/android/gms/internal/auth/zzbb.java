package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = new a4.a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5228a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5229b;
    public final PendingIntent c;

    public zzbb(String str, PendingIntent pendingIntent) {
        i4.l.d(str);
        this.f5229b = str;
        i4.l.d(pendingIntent);
        this.c = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5228a);
        s4.a.d0(parcel, 2, this.f5229b, false);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
