package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import i4.l;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ParcelFileDescriptor f5061b;
    public final int c;

    public BitmapTeleporter(int i9, ParcelFileDescriptor parcelFileDescriptor, int i10) {
        this.f5060a = i9;
        this.f5061b = parcelFileDescriptor;
        this.c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        if (this.f5061b == null) {
            l.d(null);
            throw null;
        }
        int iI0 = a.i0(20293, parcel);
        a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5060a);
        a.c0(parcel, 2, this.f5061b, i9 | 1, false);
        a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        a.j0(parcel, iI0);
        this.f5061b = null;
    }
}
