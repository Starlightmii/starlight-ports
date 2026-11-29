package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import i4.l;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AccountChangeEventsResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsResponse> CREATOR = new a4.a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4950b;

    public AccountChangeEventsResponse(ArrayList arrayList, int i9) {
        this.f4949a = i9;
        l.d(arrayList);
        this.f4950b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4949a);
        s4.a.g0(parcel, 2, this.f4950b, false);
        s4.a.j0(parcel, iI0);
    }
}
