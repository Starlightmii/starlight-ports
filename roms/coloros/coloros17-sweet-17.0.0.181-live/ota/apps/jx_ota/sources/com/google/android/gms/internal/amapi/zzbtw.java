package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes.dex */
public final class zzbtw {
    public static final Object zza(zzavn zzavnVar, zzazz zzazzVar, Object obj, zzavm zzavmVar, zzazu zzazuVar, c cVar) {
        if (zzazzVar.zzb() == zzazx.UNARY) {
            return h.f(zzbuc.zzb(new e2(new zzbtv(zzavmVar, zzavnVar, zzazzVar, zzazuVar, new zzbto(obj), null)), "request", zzazzVar), cVar);
        }
        zzazzVar.toString();
        throw new IllegalArgumentException("Expected a unary RPC method, but got ".concat(zzazzVar.toString()));
    }
}
