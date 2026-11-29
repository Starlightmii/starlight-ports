package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzaq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaq> CREATOR = new a4.a(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5220a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5221b;

    public zzaq(String str) {
        i4.l.d(str);
        this.f5221b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5220a);
        s4.a.d0(parcel, 2, this.f5221b, false);
        s4.a.j0(parcel, iI0);
    }
}
