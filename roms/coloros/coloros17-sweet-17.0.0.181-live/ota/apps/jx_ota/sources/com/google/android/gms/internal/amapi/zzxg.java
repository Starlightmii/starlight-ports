package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;
import kotlinx.coroutines.flow.c2;
import kotlinx.coroutines.flow.d2;
import kotlinx.coroutines.flow.internal.b;
import kotlinx.coroutines.flow.o2;
import kotlinx.coroutines.flow.p2;

/* JADX INFO: loaded from: classes.dex */
public final class zzxg implements zzyh {
    public static final zzxg zza = new zzxg();
    private static final c2 zzb;
    private static final o2 zzc;

    static {
        Object obj = zzyd.zza;
        if (obj == null) {
            obj = b.f11092b;
        }
        p2 p2Var = new p2(obj);
        zzb = p2Var;
        zzc = new d2(p2Var);
    }

    private zzxg() {
    }

    @Override // com.google.android.gms.internal.amapi.zzyh
    public final o2 zza() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.amapi.zzyh
    public final void zzb(zzyg newState) {
        j.g(newState, "newState");
        ((p2) zzb).i(newState);
    }
}
