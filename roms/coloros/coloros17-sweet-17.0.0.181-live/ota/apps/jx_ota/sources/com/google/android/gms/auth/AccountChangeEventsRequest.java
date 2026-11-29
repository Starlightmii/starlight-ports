package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new a4.a(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4948b;
    public final String c;
    public final Account d;

    public AccountChangeEventsRequest(int i9, int i10, String str, Account account) {
        this.f4947a = i9;
        this.f4948b = i10;
        this.c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.d = account;
        } else {
            this.d = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int iI0 = s4.a.i0(20293, parcel);
        s4.a.h0(parcel, 1, 4);
        parcel.writeInt(this.f4947a);
        s4.a.h0(parcel, 2, 4);
        parcel.writeInt(this.f4948b);
        s4.a.d0(parcel, 3, this.c, false);
        s4.a.c0(parcel, 4, this.d, i9, false);
        s4.a.j0(parcel, iI0);
    }
}
