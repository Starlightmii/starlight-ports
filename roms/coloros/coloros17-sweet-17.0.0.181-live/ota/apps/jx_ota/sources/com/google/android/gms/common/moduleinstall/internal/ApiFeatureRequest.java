package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import i4.l;
import java.util.ArrayList;
import java.util.Arrays;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new b(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5149b;
    public final String c;
    public final String d;

    public ApiFeatureRequest(ArrayList arrayList, boolean z10, String str, String str2) {
        l.d(arrayList);
        this.f5148a = arrayList;
        this.f5149b = z10;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f5149b == apiFeatureRequest.f5149b && l.g(this.f5148a, apiFeatureRequest.f5148a) && l.g(this.c, apiFeatureRequest.c) && l.g(this.d, apiFeatureRequest.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5149b), this.f5148a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = a.i0(20293, parcel);
        a.g0(parcel, 1, this.f5148a, false);
        a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5149b ? 1 : 0);
        a.d0(parcel, 3, this.c, false);
        a.d0(parcel, 4, this.d, false);
        a.j0(parcel, iI0);
    }
}
