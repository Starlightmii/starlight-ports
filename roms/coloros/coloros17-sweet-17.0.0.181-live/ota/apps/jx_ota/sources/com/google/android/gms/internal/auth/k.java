package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a implements zzf {
    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String str, Bundle bundle) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        j.c(parcelB, bundle);
        Parcel parcelC = c(2, parcelB);
        Bundle bundle2 = (Bundle) j.a(parcelC, Bundle.CREATOR);
        parcelC.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account account, String str, Bundle bundle) {
        Parcel parcelB = b();
        j.c(parcelB, account);
        parcelB.writeString(str);
        j.c(parcelB, bundle);
        Parcel parcelC = c(5, parcelB);
        Bundle bundle2 = (Bundle) j.a(parcelC, Bundle.CREATOR);
        parcelC.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account account) {
        Parcel parcelB = b();
        j.c(parcelB, account);
        Parcel parcelC = c(7, parcelB);
        Bundle bundle = (Bundle) j.a(parcelC, Bundle.CREATOR);
        parcelC.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String str) {
        Parcel parcelB = b();
        parcelB.writeString(str);
        Parcel parcelC = c(8, parcelB);
        Bundle bundle = (Bundle) j.a(parcelC, Bundle.CREATOR);
        parcelC.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final AccountChangeEventsResponse zzh(AccountChangeEventsRequest accountChangeEventsRequest) {
        Parcel parcelB = b();
        j.c(parcelB, accountChangeEventsRequest);
        Parcel parcelC = c(3, parcelB);
        AccountChangeEventsResponse accountChangeEventsResponse = (AccountChangeEventsResponse) j.a(parcelC, AccountChangeEventsResponse.CREATOR);
        parcelC.recycle();
        return accountChangeEventsResponse;
    }
}
