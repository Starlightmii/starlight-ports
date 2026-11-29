package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzanc extends zzanh {
    private static final zzanc zza = new zzanc(zzanh.zze());
    private final AtomicReference zzb;

    public zzanc(zzanh zzanhVar) {
        this.zzb = new AtomicReference(zzanhVar);
    }

    public static final zzanc zzb() {
        return zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzanh
    public final zzalu zza() {
        return ((zzanh) this.zzb.get()).zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzanh
    public final zzant zzc() {
        return ((zzanh) this.zzb.get()).zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzanh
    public final boolean zzd(String str, Level level, boolean z10) {
        ((zzanh) this.zzb.get()).zzd(str, level, z10);
        return false;
    }
}
