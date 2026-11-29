package z3;

import android.accounts.Account;
import android.os.Parcel;
import com.google.android.gms.auth.account.zzb;
import com.google.android.gms.auth.account.zze;
import com.google.android.gms.internal.auth.j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.internal.auth.a implements zze {
    @Override // com.google.android.gms.auth.account.zze
    public final void zzd(zzb zzbVar, String str) {
        Parcel parcelB = b();
        int i9 = j.f5212a;
        if (zzbVar == null) {
            parcelB.writeStrongBinder(null);
        } else {
            parcelB.writeStrongBinder(zzbVar.asBinder());
        }
        parcelB.writeString(str);
        d(2, parcelB);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zze(zzb zzbVar, Account account) {
        Parcel parcelB = b();
        int i9 = j.f5212a;
        if (zzbVar == null) {
            parcelB.writeStrongBinder(null);
        } else {
            parcelB.writeStrongBinder(zzbVar.asBinder());
        }
        j.c(parcelB, account);
        d(3, parcelB);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzf(boolean z10) {
        Parcel parcelB = b();
        int i9 = j.f5212a;
        parcelB.writeInt(z10 ? 1 : 0);
        d(1, parcelB);
    }
}
