package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new m(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5028b;

    public Scope(int i9, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("scopeUri must not be null or empty");
        }
        this.f5027a = i9;
        this.f5028b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f5028b.equals(((Scope) obj).f5028b);
    }

    public final int hashCode() {
        return this.f5028b.hashCode();
    }

    public final String toString() {
        return this.f5028b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5027a);
        s4.a.d0(parcel, 2, this.f5028b, false);
        s4.a.j0(parcel, iI0);
    }
}
