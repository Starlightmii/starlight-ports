package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.android.gms.internal.auth.a implements IAccountAccessor {
    @Override // com.google.android.gms.common.internal.IAccountAccessor
    public final Account zzb() {
        Parcel parcelA = a(2, b());
        Account account = (Account) com.google.android.gms.internal.common.e.a(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
