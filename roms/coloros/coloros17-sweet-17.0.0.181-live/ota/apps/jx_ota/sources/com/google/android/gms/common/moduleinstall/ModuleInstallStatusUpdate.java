package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new b(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5146b;
    public final Long c;
    public final Long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5147e;

    public ModuleInstallStatusUpdate(int i9, int i10, Long l4, Long l10, int i11) {
        this.f5145a = i9;
        this.f5146b = i10;
        this.c = l4;
        this.d = l10;
        this.f5147e = i11;
        if (l4 != null && l10 != null && l10.longValue() != 0 && l10.longValue() == 0) {
            throw new IllegalArgumentException("Given Long is zero");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5145a);
        a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5146b);
        a.b0(parcel, 3, this.c);
        a.b0(parcel, 4, this.d);
        a.h0(parcel, 5, 4);
        parcel.writeInt(this.f5147e);
        a.j0(parcel, iI0);
    }
}
