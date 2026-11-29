package com.google.android.gms.auth.managed.deviceposture;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import e4.b;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import s4.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/auth/managed/deviceposture/PrepareEnvironmentRequest;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "java.com.google.android.gmscore.integ.client.auth_managed.deviceposture_device_posture"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrepareEnvironmentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PrepareEnvironmentRequest> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5008a;

    public PrepareEnvironmentRequest(int i9) {
        this.f5008a = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i9) {
        j.g(dest, "dest");
        int iI0 = a.i0(20293, dest);
        a.h0(dest, 1, 4);
        dest.writeInt(this.f5008a);
        a.j0(dest, iI0);
    }
}
