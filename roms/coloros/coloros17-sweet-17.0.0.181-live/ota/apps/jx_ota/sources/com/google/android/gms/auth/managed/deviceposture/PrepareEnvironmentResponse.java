package com.google.android.gms.auth.managed.deviceposture;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import dc.a;
import e4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentResponse;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "StatusCode", "java.com.google.android.gmscore.integ.client.auth_managed.deviceposture_device_posture"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrepareEnvironmentResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PrepareEnvironmentResponse> CREATOR = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5009a;

    public PrepareEnvironmentResponse(int i9) {
        this.f5009a = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrepareEnvironmentResponse) && this.f5009a == ((PrepareEnvironmentResponse) obj).f5009a;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getF5009a() {
        return this.f5009a;
    }

    public final String toString() {
        return a.h(new StringBuilder("PrepareEnvironmentResponse(statusCode="), this.f5009a, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        j.g(dest, "dest");
        int iI0 = s4.a.i0(20293, dest);
        s4.a.h0(dest, 1, 4);
        dest.writeInt(this.f5009a);
        s4.a.j0(dest, iI0);
    }
}
