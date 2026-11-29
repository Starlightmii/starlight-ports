package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new b(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5144b;

    public ModuleInstallResponse(int i9, boolean z10) {
        this.f5143a = i9;
        this.f5144b = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5143a);
        a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5144b ? 1 : 0);
        a.j0(parcel, iI0);
    }
}
