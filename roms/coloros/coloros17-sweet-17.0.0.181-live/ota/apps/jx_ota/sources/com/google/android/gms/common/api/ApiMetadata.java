package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ApiMetadata> CREATOR = m.f5058b;
    public static final ApiMetadata d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComplianceOptions f5021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5022b;
    public boolean c;

    static {
        ApiMetadata apiMetadata = new ApiMetadata(null, false);
        apiMetadata.c = false;
        d = apiMetadata;
        new ApiMetadata(null, false).c = true;
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z10) {
        this.f5021a = complianceOptions;
        this.f5022b = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return i4.l.g(this.f5021a, apiMetadata.f5021a) && this.c == apiMetadata.c && this.f5022b == apiMetadata.f5022b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5021a, Boolean.valueOf(this.c), Boolean.valueOf(this.f5022b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5021a);
        return androidx.view.e.q(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.c0(parcel, 1, this.f5021a, i9, false);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5022b ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
