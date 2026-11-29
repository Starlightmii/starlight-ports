package com.google.android.gms.internal.amapi;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class zzang extends zzamt {
    private static final Set zza;
    private static final zzamc zzb;
    private static final zzand zzc;
    private final String zzd;
    private final Level zze;
    private final Set zzf;
    private final zzamc zzg;
    private final int zzh;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzakg.zza, zzalh.zza, zzali.zza)));
        zza = setUnmodifiableSet;
        zzb = zzamf.zza(setUnmodifiableSet).zzd();
        zzc = new zzand();
    }

    public /* synthetic */ zzang(String str, String str2, boolean z10, int i9, Level level, Set set, zzamc zzamcVar, zzanf zzanfVar) {
        super(str2);
        this.zzd = zzamy.zza("", str2, true);
        this.zzh = 2;
        this.zze = level;
        this.zzf = set;
        this.zzg = zzamcVar;
    }

    public static zzand zzf() {
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    public static void zzi(zzalo zzaloVar, String str, int i9, Level level, Set set, zzamc zzamcVar) {
        StringBuilder sb2;
        String string;
        Boolean bool = (Boolean) zzaloVar.zzi().zzc(zzali.zza);
        if (bool == null || !bool.booleanValue()) {
            zzamn zzamnVarZzh = zzamn.zzh(zzamq.zzf(), zzaloVar.zzi());
            boolean z10 = zzaloVar.zzl().intValue() < level.intValue();
            if (z10) {
                sb2 = new StringBuilder();
                if (zzalp.zza(2, zzaloVar.zzf(), sb2)) {
                    sb2.append(" ");
                }
                if (z10) {
                    zzalj.zzb(zzaloVar, sb2);
                    int i10 = zzamr.zza;
                    zzaln zzalnVar = new zzaln("[CONTEXT ", " ]", sb2);
                    zzamnVarZzh.zzc(zzamcVar, zzalnVar);
                    zzalnVar.zzb();
                } else {
                    zzalj.zzb(zzaloVar, sb2);
                    int i11 = zzamr.zza;
                    zzaln zzalnVar2 = new zzaln("[CONTEXT ", " ]", sb2);
                    zzamnVarZzh.zzc(zzamcVar, zzalnVar2);
                    zzalnVar2.zzb();
                }
                string = sb2.toString();
            } else {
                int i12 = zzamr.zza;
                if (zzaloVar.zzj() == null && zzamnVarZzh.zza() <= set.size() && set.containsAll(zzamnVarZzh.zzb())) {
                    string = zzals.zza(zzaloVar.zzk());
                } else {
                    sb2 = new StringBuilder();
                    if (zzalp.zza(2, zzaloVar.zzf(), sb2)) {
                        sb2.append(" ");
                    }
                    if (z10 || zzaloVar.zzj() == null) {
                        zzalj.zzb(zzaloVar, sb2);
                        int i13 = zzamr.zza;
                        zzaln zzalnVar3 = new zzaln("[CONTEXT ", " ]", sb2);
                        zzamnVarZzh.zzc(zzamcVar, zzalnVar3);
                        zzalnVar3.zzb();
                    } else {
                        sb2.append("(REDACTED) ");
                        sb2.append(zzaloVar.zzj().zzb());
                    }
                    string = sb2.toString();
                }
            }
            Throwable th = (Throwable) zzaloVar.zzi().zzc(zzakg.zza);
            int iZzb = zzamy.zzb(zzaloVar.zzl());
            if (iZzb == 2) {
                Log.v(str, string, th);
                return;
            }
            if (iZzb == 3) {
                Log.d(str, string, th);
                return;
            }
            if (iZzb == 4) {
                Log.i(str, string, th);
            } else if (iZzb != 5) {
                Log.e(str, string, th);
            } else {
                Log.w(str, string, th);
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public final void zzc(zzalo zzaloVar) {
        zzi(zzaloVar, this.zzd, 2, this.zze, this.zzf, this.zzg);
    }

    @Override // com.google.android.gms.internal.amapi.zzalq
    public final boolean zzd(Level level) {
        String str = this.zzd;
        int iZzb = zzamy.zzb(level);
        return Log.isLoggable(str, iZzb) || Log.isLoggable("all", iZzb);
    }
}
