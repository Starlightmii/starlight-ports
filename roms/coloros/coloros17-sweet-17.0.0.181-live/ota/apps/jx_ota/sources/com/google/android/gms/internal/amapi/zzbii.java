package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@NotThreadSafe
final class zzbii {
    private ArrayList zza = new ArrayList();
    private volatile zzawi zzb = zzawi.IDLE;

    public final void zza(@Nonnull zzawi zzawiVar) {
        y.l(zzawiVar, "newState");
        if (this.zzb == zzawiVar || this.zzb == zzawi.SHUTDOWN) {
            return;
        }
        this.zzb = zzawiVar;
        if (this.zza.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.zza;
        this.zza = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }
}
