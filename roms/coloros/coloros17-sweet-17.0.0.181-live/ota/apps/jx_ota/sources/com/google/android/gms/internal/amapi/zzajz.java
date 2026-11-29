package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzajz extends zzajx implements zzajy {
    final /* synthetic */ zzakc zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzajz(zzakc zzakcVar, Level level, boolean z10) {
        super(level, false);
        Objects.requireNonNull(zzakcVar);
        this.zza = zzakcVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzaki
    public final /* synthetic */ zzajr zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzaki
    public final /* bridge */ /* synthetic */ zzaks zzd() {
        return this;
    }
}
