package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new e4.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f5131b;
    public final int c;
    public final GoogleSignInAccount d;

    public zat(int i9, Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this.f5130a = i9;
        this.f5131b = account;
        this.c = i10;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f5130a);
        s4.a.c0(parcel, 2, this.f5131b, i9, false);
        s4.a.h0(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4.a.c0(parcel, 4, this.d, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
