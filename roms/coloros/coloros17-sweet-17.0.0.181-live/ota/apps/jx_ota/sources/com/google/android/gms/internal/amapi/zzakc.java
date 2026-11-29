package com.google.android.gms.internal.amapi;

import java.util.logging.Level;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public final class zzakc extends zzajr {
    private static final zzaka zza = new zzaka(null);

    public zzakc(zzalq zzalqVar) {
        super(zzalqVar);
    }

    @Nonnull
    @Deprecated
    public static zzakc zzg(String str) {
        return new zzakc(zzamq.zzd("com.google.frameworks.client.data.android.binder.IoGrpcInterop"));
    }

    @Override // com.google.android.gms.internal.amapi.zzajr
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final zzajy zza(Level level) {
        boolean zZze = zze(level);
        zzamq.zzn(zzc(), level, zZze);
        return !zZze ? zza : new zzajz(this, level, false);
    }
}
