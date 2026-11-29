package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new e4.b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5074b;

    public ClientIdentity(int i9, String str) {
        this.f5073a = i9;
        this.f5074b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f5073a == this.f5073a && l.g(clientIdentity.f5074b, this.f5074b);
    }

    public final int hashCode() {
        return this.f5073a;
    }

    public final String toString() {
        return this.f5073a + ":" + this.f5074b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5073a);
        s4.a.d0(parcel, 2, this.f5074b, false);
        s4.a.j0(parcel, iI0);
    }
}
