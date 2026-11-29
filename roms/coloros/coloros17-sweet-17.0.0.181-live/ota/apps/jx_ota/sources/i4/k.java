package i4;

import android.os.Parcel;
import com.google.android.gms.common.internal.zzad;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class k extends com.google.android.gms.internal.auth.a implements zzad {
    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zze(zzt zztVar, IObjectWrapper iObjectWrapper) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.b(parcelB, zztVar);
        com.google.android.gms.internal.common.e.c(parcelB, iObjectWrapper);
        Parcel parcelA = a(5, parcelB);
        boolean z10 = parcelA.readInt() != 0;
        parcelA.recycle();
        return z10;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final zzr zzf(zzp zzpVar) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.b(parcelB, zzpVar);
        Parcel parcelA = a(6, parcelB);
        zzr zzrVar = (zzr) com.google.android.gms.internal.common.e.a(parcelA, zzr.CREATOR);
        parcelA.recycle();
        return zzrVar;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzg() {
        Parcel parcelA = a(7, b());
        int i9 = com.google.android.gms.internal.common.e.f5238a;
        boolean z10 = parcelA.readInt() != 0;
        parcelA.recycle();
        return z10;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final zzr zzh(zzp zzpVar) {
        Parcel parcelB = b();
        com.google.android.gms.internal.common.e.b(parcelB, zzpVar);
        Parcel parcelA = a(8, parcelB);
        zzr zzrVar = (zzr) com.google.android.gms.internal.common.e.a(parcelA, zzr.CREATOR);
        parcelA.recycle();
        return zzrVar;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzi() {
        Parcel parcelA = a(9, b());
        int i9 = com.google.android.gms.internal.common.e.f5238a;
        boolean z10 = parcelA.readInt() != 0;
        parcelA.recycle();
        return z10;
    }
}
