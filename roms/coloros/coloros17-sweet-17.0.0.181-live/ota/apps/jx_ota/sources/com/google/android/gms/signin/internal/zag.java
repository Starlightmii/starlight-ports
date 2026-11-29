package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import o4.a;

/* JADX INFO: loaded from: classes.dex */
public final class zag extends AbstractSafeParcelable implements l {
    public static final Parcelable.Creator<zag> CREATOR = new a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5245b;

    public zag(String str, ArrayList arrayList) {
        this.f5244a = arrayList;
        this.f5245b = str;
    }

    @Override // com.google.android.gms.common.api.l
    public final Status a() {
        return this.f5245b != null ? Status.f5029e : Status.f5032h;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.e0(parcel, 1, this.f5244a);
        s4.a.d0(parcel, 2, this.f5245b, false);
        s4.a.j0(parcel, iI0);
    }
}
