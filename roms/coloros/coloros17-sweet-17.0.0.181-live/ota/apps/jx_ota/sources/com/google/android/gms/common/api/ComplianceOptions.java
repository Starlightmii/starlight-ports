package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5024b;
    public final int c;
    public final boolean d;

    static {
        new ComplianceOptions(-1, -1, 0, true);
        CREATOR = new m(1);
    }

    public ComplianceOptions(int i9, int i10, int i11, boolean z10) {
        this.f5023a = i9;
        this.f5024b = i10;
        this.c = i11;
        this.d = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.f5023a == complianceOptions.f5023a && this.f5024b == complianceOptions.f5024b && this.c == complianceOptions.c && this.d == complianceOptions.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5023a), Integer.valueOf(this.f5024b), Integer.valueOf(this.c), Boolean.valueOf(this.d)});
    }

    public final String toString() {
        int i9 = this.f5023a;
        int length = String.valueOf(i9).length();
        int i10 = this.f5024b;
        int length2 = String.valueOf(i10).length();
        int i11 = this.c;
        int length3 = String.valueOf(i11).length();
        boolean z10 = this.d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i9);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i10);
        sb2.append(", processingReason=");
        sb2.append(i11);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5023a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5024b);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        s4.a.j0(parcel, iI0);
    }
}
