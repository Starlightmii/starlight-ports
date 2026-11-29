package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new a4.a(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4944b;
    public final String c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4946f;

    public AccountChangeEvent(int i9, long j2, String str, int i10, int i11, String str2) {
        this.f4943a = i9;
        this.f4944b = j2;
        l.d(str);
        this.c = str;
        this.d = i10;
        this.f4945e = i11;
        this.f4946f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.f4943a == accountChangeEvent.f4943a && this.f4944b == accountChangeEvent.f4944b && l.g(this.c, accountChangeEvent.c) && this.d == accountChangeEvent.d && this.f4945e == accountChangeEvent.f4945e && l.g(this.f4946f, accountChangeEvent.f4946f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4943a), Long.valueOf(this.f4944b), this.c, Integer.valueOf(this.d), Integer.valueOf(this.f4945e), this.f4946f});
    }

    public final String toString() {
        String str;
        int i9 = this.d;
        if (i9 == 1) {
            str = "ADDED";
        } else if (i9 == 2) {
            str = "REMOVED";
        } else if (i9 != 3) {
            str = i9 != 4 ? "UNKNOWN" : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        StringBuilder sb2 = new StringBuilder("AccountChangeEvent {accountName = ");
        dc.a.s(sb2, this.c, ", changeType = ", str, ", changeData = ");
        sb2.append(this.f4946f);
        sb2.append(", eventIndex = ");
        return dc.a.h(sb2, this.f4945e, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4943a);
        s4.a.h0(parcel, 2, 8);
        parcel.writeLong(this.f4944b);
        s4.a.d0(parcel, 3, this.c, false);
        s4.a.h0(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4.a.h0(parcel, 5, 4);
        parcel.writeInt(this.f4945e);
        s4.a.d0(parcel, 6, this.f4946f, false);
        s4.a.j0(parcel, iI0);
    }
}
