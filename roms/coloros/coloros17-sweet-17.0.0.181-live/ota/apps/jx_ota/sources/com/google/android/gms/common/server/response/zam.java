package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5175b;
    public final FastJsonResponse$Field c;

    public zam(int i9, String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.f5174a = i9;
        this.f5175b = str;
        this.c = fastJsonResponse$Field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5174a);
        s4.a.d0(parcel, 2, this.f5175b, false);
        s4.a.c0(parcel, 3, this.c, i9, false);
        s4.a.j0(parcel, iI0);
    }

    public zam(String str, FastJsonResponse$Field fastJsonResponse$Field) {
        this.f5174a = 1;
        this.f5175b = str;
        this.c = fastJsonResponse$Field;
    }
}
