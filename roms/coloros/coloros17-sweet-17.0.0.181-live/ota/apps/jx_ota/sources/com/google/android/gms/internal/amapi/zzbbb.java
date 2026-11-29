package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbbb implements zzbbc {
    private final Object zza;
    private final Object zzb;

    public zzbbb(Object obj, Object obj2) {
        this.zza = obj;
        this.zzb = obj2;
    }

    public final String toString() {
        return String.format("Leaf(key=%s value=%s)", this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final zzbbc zzb(Object obj, Object obj2, int i9, int i10) {
        Object obj3 = this.zza;
        int iHashCode = obj3.hashCode();
        if (iHashCode != i9) {
            return zzbba.zzd(new zzbbb(obj, obj2), i9, this, iHashCode, i10);
        }
        return obj3 == obj ? new zzbbb(obj, obj2) : new zzbaz(obj3, this.zzb, obj, obj2);
    }

    @Override // com.google.android.gms.internal.amapi.zzbbc
    public final Object zzc(Object obj, int i9, int i10) {
        if (this.zza == obj) {
            return this.zzb;
        }
        return null;
    }
}
