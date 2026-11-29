package com.google.android.gms.internal.amapi;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.google.common.base.y;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzbhk extends zzbku {
    private final zzbig zza;
    private final AtomicInteger zzb;
    private volatile zzbcf zzc;

    public zzbhk(zzbhl zzbhlVar, zzbig zzbigVar, String str) {
        Objects.requireNonNull(zzbhlVar);
        this.zzb = new AtomicInteger(-2147483647);
        y.l(zzbigVar, "delegate");
        this.zza = zzbigVar;
        y.l(str, "authority");
    }

    @Override // com.google.android.gms.internal.amapi.zzbku
    public final zzbig zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzbku, com.google.android.gms.internal.amapi.zzbib
    public final zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        return this.zzb.get() >= 0 ? new zzbkn(this.zzc, zzbhz.PROCESSED, zzavzVarArr) : this.zza.zze(zzazzVar, zzazuVar, zzavmVar, zzavzVarArr);
    }

    @Override // com.google.android.gms.internal.amapi.zzbku, com.google.android.gms.internal.amapi.zzboj
    public final void zzr(zzbcf zzbcfVar) {
        y.l(zzbcfVar, ClientDataEntity.COL_STATUS);
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = this.zzb;
                if (atomicInteger.get() < 0) {
                    this.zzc = zzbcfVar;
                    atomicInteger.addAndGet(CborTagType.MAX_VALUE);
                    if (atomicInteger.get() != 0) {
                        return;
                    }
                    super.zzr(zzbcfVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
