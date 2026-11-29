package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbqq {
    final boolean zza;

    @Nullable
    final List zzb;
    final Collection zzc;
    final Collection zzd;
    final int zze;

    @Nullable
    final zzbqz zzf;
    final boolean zzg;
    final boolean zzh;

    public zzbqq(@Nullable List list, Collection collection, Collection collection2, @Nullable zzbqz zzbqzVar, boolean z10, boolean z11, boolean z12, int i9) {
        this.zzb = list;
        y.l(collection, "drainedSubstreams");
        this.zzc = collection;
        this.zzf = zzbqzVar;
        this.zzd = collection2;
        this.zzg = z10;
        this.zza = z11;
        this.zzh = z12;
        this.zze = i9;
        y.p("passThrough should imply buffer is null", !z11 || list == null);
        y.p("passThrough should imply winningSubstream != null", (z11 && zzbqzVar == null) ? false : true);
        y.p("passThrough should imply winningSubstream is drained", !z11 || (collection.size() == 1 && collection.contains(zzbqzVar)) || (collection.size() == 0 && zzbqzVar.zzb));
        y.p("cancelled should imply committed", (z10 && zzbqzVar == null) ? false : true);
    }

    public final zzbqq zza(zzbqz zzbqzVar) {
        Collection collectionUnmodifiableCollection;
        boolean z10 = this.zzh;
        y.p("hedging frozen", !z10);
        zzbqz zzbqzVar2 = this.zzf;
        y.p("already committed", zzbqzVar2 == null);
        Collection collection = this.zzd;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(zzbqzVar);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(zzbqzVar);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new zzbqq(this.zzb, this.zzc, collectionUnmodifiableCollection, zzbqzVar2, this.zzg, this.zza, z10, this.zze + 1);
    }

    public final zzbqq zzb() {
        return this.zzh ? this : new zzbqq(this.zzb, this.zzc, this.zzd, this.zzf, this.zzg, this.zza, true, this.zze);
    }

    public final zzbqq zzc(zzbqz zzbqzVar) {
        Collection collectionUnmodifiableCollection;
        List list;
        y.p("Already passThrough", !this.zza);
        if (zzbqzVar.zzb) {
            collectionUnmodifiableCollection = this.zzc;
        } else {
            Collection collection = this.zzc;
            if (collection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(zzbqzVar);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(zzbqzVar);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection2 = collectionUnmodifiableCollection;
        zzbqz zzbqzVar2 = this.zzf;
        boolean z10 = zzbqzVar2 != null;
        List list2 = this.zzb;
        if (z10) {
            y.p("Another RPC attempt has already committed", zzbqzVar2 == zzbqzVar);
            list = null;
        } else {
            list = list2;
        }
        return new zzbqq(list, collection2, this.zzd, zzbqzVar2, this.zzg, z10, this.zzh, this.zze);
    }
}
