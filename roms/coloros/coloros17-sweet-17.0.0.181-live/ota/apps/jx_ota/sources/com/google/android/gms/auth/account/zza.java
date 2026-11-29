package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.i;
import com.google.android.gms.internal.auth.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class zza extends i implements zzb {
    public zza() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.i
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) throws RemoteException {
        if (i9 != 1) {
            if (i9 != 2) {
                return false;
            }
            int i11 = j.f5212a;
            boolean z10 = parcel.readInt() != 0;
            j.b(parcel);
            zzc(z10);
        } else {
            Account account = (Account) j.a(parcel, Account.CREATOR);
            j.b(parcel);
            zzb(account);
        }
        return true;
    }
}
