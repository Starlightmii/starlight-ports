package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbho extends zzavp {
    private final zzbhp zza;

    public zzbho(zzbhp zzbhpVar, zzbtg zzbtgVar) {
        y.l(zzbhpVar, "tracer");
        this.zza = zzbhpVar;
        y.l(zzbtgVar, "time");
    }

    public static void zzc(zzayd zzaydVar, int i9, String str) {
        Level levelZze = zze(i9);
        if (zzbhp.zza.isLoggable(levelZze)) {
            zzbhp.zzb(zzaydVar, levelZze, str);
        }
    }

    public static void zzd(zzayd zzaydVar, int i9, String str, Object... objArr) {
        Level levelZze = zze(2);
        if (zzbhp.zza.isLoggable(levelZze)) {
            zzbhp.zzb(zzaydVar, levelZze, MessageFormat.format(str, objArr));
        }
    }

    private static Level zze(int i9) {
        int i10 = i9 - 1;
        if (i10 != 1) {
            return (i10 == 2 || i10 == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    private final boolean zzf(int i9) {
        if (i9 == 1) {
            return false;
        }
        this.zza.zzd();
        return false;
    }

    @Override // com.google.android.gms.internal.amapi.zzavp
    public final void zza(int i9, String str) {
        zzc(this.zza.zza(), i9, str);
        zzf(i9);
    }

    @Override // com.google.android.gms.internal.amapi.zzavp
    public final void zzb(int i9, String str, Object... objArr) {
        Level levelZze = zze(i9);
        zzf(i9);
        zza(i9, zzbhp.zza.isLoggable(levelZze) ? MessageFormat.format(str, objArr) : null);
    }
}
