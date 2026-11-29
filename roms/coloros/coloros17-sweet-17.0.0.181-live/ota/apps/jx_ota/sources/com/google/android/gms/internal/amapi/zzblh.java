package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@NotThreadSafe
public abstract class zzblh {
    private final Set zza = Collections.newSetFromMap(new IdentityHashMap());

    public abstract void zza();

    public abstract void zzb();

    public final void zzc(Object obj, boolean z10) {
        Set set = this.zza;
        int size = set.size();
        if (z10) {
            set.add(obj);
            if (size == 0) {
                zza();
                return;
            }
            return;
        }
        if (set.remove(obj) && size == 1) {
            zzb();
        }
    }

    public final boolean zzd(Object... objArr) {
        for (int i9 = 0; i9 < 2; i9++) {
            if (this.zza.contains(objArr[i9])) {
                return true;
            }
        }
        return false;
    }

    public final boolean zze() {
        return !this.zza.isEmpty();
    }
}
