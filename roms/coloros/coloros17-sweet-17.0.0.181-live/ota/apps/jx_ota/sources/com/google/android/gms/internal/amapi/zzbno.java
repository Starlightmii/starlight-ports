package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbno extends zzavn {
    final /* synthetic */ zzbnv zza;
    private final AtomicReference zzb;
    private final String zzc;
    private final zzavn zzd;

    public /* synthetic */ zzbno(zzbnv zzbnvVar, String str, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
        this.zzb = new AtomicReference(zzbnv.zzg);
        this.zzd = new zzbng(this);
        y.l(str, "authority");
        this.zzc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzavr zzh(zzazz zzazzVar, zzavm zzavmVar) {
        zzaxx zzaxxVar = (zzaxx) this.zzb.get();
        if (zzaxxVar == null) {
            return this.zzd.zza(zzazzVar, zzavmVar);
        }
        if (!(zzaxxVar instanceof zzbof)) {
            return new zzbmx(zzaxxVar, this.zzd, this.zza.zzr, zzazzVar, zzavmVar);
        }
        zzboe zzboeVarZzb = ((zzbof) zzaxxVar).zzb.zzb(zzazzVar);
        if (zzboeVarZzb != null) {
            zzavmVar = zzavmVar.zze(zzboe.zza, zzboeVarZzb);
        }
        return this.zzd.zza(zzazzVar, zzavmVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final zzavr zza(zzazz zzazzVar, zzavm zzavmVar) {
        AtomicReference atomicReference = this.zzb;
        if (atomicReference.get() != zzbnv.zzg) {
            return zzh(zzazzVar, zzavmVar);
        }
        zzbnv zzbnvVar = this.zza;
        zzbni zzbniVar = new zzbni(this);
        zzbco zzbcoVar = zzbnvVar.zzd;
        zzbcoVar.zzc(zzbniVar);
        zzbcoVar.zzb();
        if (atomicReference.get() != zzbnv.zzg) {
            return zzh(zzazzVar, zzavmVar);
        }
        if (zzbnvVar.zzL.get()) {
            return new zzbnj(this);
        }
        zzbnn zzbnnVar = new zzbnn(this, zzawu.zzo(), zzazzVar, zzavmVar);
        zzbcoVar.zzc(new zzbnk(this, zzbnnVar));
        zzbcoVar.zzb();
        return zzbnnVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzavn
    public final String zzb() {
        return this.zzc;
    }

    public final void zzf() {
        if (this.zzb.get() == zzbnv.zzg) {
            zzbnv zzbnvVar = this.zza;
            if (zzbnvVar.zzW == null) {
                zzg(null);
                return;
            }
            zzg(zzbnvVar.zzW.zza());
            zzbnvVar.zzV = zzbnvVar.zzW;
            zzbnvVar.zzS.zza(4, "Initial Name Resolution error, using default service config");
        }
    }

    public final void zzg(@Nullable zzaxx zzaxxVar) {
        AtomicReference atomicReference = this.zzb;
        zzaxx zzaxxVar2 = (zzaxx) atomicReference.get();
        atomicReference.set(zzaxxVar);
        if (zzaxxVar2 == zzbnv.zzg) {
            zzbnv zzbnvVar = this.zza;
            if (zzbnvVar.zzH != null) {
                Iterator it = zzbnvVar.zzH.iterator();
                while (it.hasNext()) {
                    ((zzbnn) it.next()).zzn();
                }
            }
        }
    }
}
