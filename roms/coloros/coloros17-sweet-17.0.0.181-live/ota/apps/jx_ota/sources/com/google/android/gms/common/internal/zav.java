package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
public final class zav extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zav> CREATOR = new e4.b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f5133b;
    public final ConnectionResult c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5134e;

    public zav(int i9, IBinder iBinder, ConnectionResult connectionResult, boolean z10, boolean z11) {
        this.f5132a = i9;
        this.f5133b = iBinder;
        this.c = connectionResult;
        this.d = z10;
        this.f5134e = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zav)) {
            return false;
        }
        zav zavVar = (zav) obj;
        if (this.c.equals(zavVar.c)) {
            IBinder iBinder = this.f5133b;
            IAccountAccessor iAccountAccessorAsInterface = iBinder == null ? null : IAccountAccessor.Stub.asInterface(iBinder);
            IBinder iBinder2 = zavVar.f5133b;
            if (l.g(iAccountAccessorAsInterface, iBinder2 != null ? IAccountAccessor.Stub.asInterface(iBinder2) : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5132a);
        s4.a.a0(parcel, 2, this.f5133b);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5134e ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
