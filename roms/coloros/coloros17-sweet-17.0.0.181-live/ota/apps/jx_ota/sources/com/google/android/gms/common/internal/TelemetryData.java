package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TelemetryData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TelemetryData> CREATOR = new e4.b(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f5104b;

    public TelemetryData(int i9, List list) {
        this.f5103a = i9;
        this.f5104b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5103a);
        s4.a.g0(parcel, 2, this.f5104b, false);
        s4.a.j0(parcel, iI0);
    }
}
