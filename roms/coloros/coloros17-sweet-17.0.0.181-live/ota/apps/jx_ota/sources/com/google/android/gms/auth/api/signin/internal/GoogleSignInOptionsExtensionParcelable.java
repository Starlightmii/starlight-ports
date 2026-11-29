package com.google.android.gms.auth.api.signin.internal;

import a4.a;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5007b;
    public final Bundle c;

    public GoogleSignInOptionsExtensionParcelable(int i9, int i10, Bundle bundle) {
        this.f5006a = i9;
        this.f5007b = i10;
        this.c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5006a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f5007b);
        s4.a.Y(parcel, 3, this.c);
        s4.a.j0(parcel, iI0);
    }
}
