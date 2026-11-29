package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.h9;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzapd {
    public abstract zzapd zza(ImmutableSet immutableSet);

    public abstract zzape zzb();

    public final zzape zzc() {
        zzape zzapeVarZzb = zzb();
        ArrayListMultimap arrayListMultimapCreate = ArrayListMultimap.create();
        h9 it = zzapeVarZzb.zza().iterator();
        while (it.hasNext()) {
            zzapc zzapcVar = (zzapc) it.next();
            String strZzc = zzapcVar.zzc();
            zzapcVar.zzb();
            y.q(!arrayListMultimapCreate.containsEntry(strZzc, null));
            String strZzc2 = zzapcVar.zzc();
            zzapcVar.zzb();
            arrayListMultimapCreate.put(strZzc2, null);
        }
        return zzapeVarZzb;
    }
}
