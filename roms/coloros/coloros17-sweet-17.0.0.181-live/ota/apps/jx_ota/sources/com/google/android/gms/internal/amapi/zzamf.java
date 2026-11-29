package com.google.android.gms.internal.amapi;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzamf {
    private static final zzama zza = new zzamd();
    private static final zzalz zzb = new zzame();

    public static zzalx zza(Set set) {
        zzalx zzalxVar = new zzalx(zza, null);
        zzalxVar.zza(zzb);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzalxVar.zzg((zzakv) it.next());
        }
        return zzalxVar;
    }
}
