package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new b(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5151b;
    public final int c;

    public FavaDiagnosticsEntity(int i9, String str, int i10) {
        this.f5150a = i9;
        this.f5151b = str;
        this.c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5150a);
        a.d0(parcel, 2, this.f5151b, false);
        a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        a.j0(parcel, iI0);
    }
}
