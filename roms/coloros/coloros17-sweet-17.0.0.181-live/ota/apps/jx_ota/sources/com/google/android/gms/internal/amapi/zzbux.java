package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
public class zzbux {
    private final zzavn zza;
    private final zzavm zzb;

    public zzbux(zzavn zzavnVar, zzavm zzavmVar) {
        y.l(zzavnVar, "channel");
        this.zza = zzavnVar;
        y.l(zzavmVar, "callOptions");
        this.zzb = zzavmVar;
    }

    public final zzavm zzo() {
        return this.zzb;
    }

    public final zzavn zzp() {
        return this.zza;
    }
}
