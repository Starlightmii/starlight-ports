package com.google.android.gms.internal.amapi;

import kotlinx.coroutines.flow.g;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzbup implements g {
    final /* synthetic */ g zza;
    final /* synthetic */ c zzb;

    public zzbup(g gVar, c cVar) {
        this.zza = gVar;
        this.zzb = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r6.emit(r8, r0) == r1) goto L24;
     */
    @Override // kotlinx.coroutines.flow.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.google.android.gms.internal.amapi.zzbuo
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.gms.internal.amapi.zzbuo r0 = (com.google.android.gms.internal.amapi.zzbuo) r0
            int r1 = r0.zzb
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzb = r1
            goto L18
        L13:
            com.google.android.gms.internal.amapi.zzbuo r0 = new com.google.android.gms.internal.amapi.zzbuo
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.zza
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.zzb
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.d.b(r8)
            goto L5a
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.zzc
            kotlinx.coroutines.flow.g r6 = (kotlinx.coroutines.flow.g) r6
            kotlin.d.b(r8)
            goto L4e
        L3a:
            kotlin.d.b(r8)
            kotlinx.coroutines.flow.g r8 = r6.zza
            sf.c r6 = r6.zzb
            r0.zzc = r8
            r0.zzb = r4
            java.lang.Object r6 = r6.invoke(r7, r0)
            if (r6 == r1) goto L5d
            r5 = r8
            r8 = r6
            r6 = r5
        L4e:
            r7 = 0
            r0.zzc = r7
            r0.zzb = r3
            java.lang.Object r6 = r6.emit(r8, r0)
            if (r6 != r1) goto L5a
            goto L5d
        L5a:
            kotlin.n r6 = kotlin.n.f10928a
            return r6
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbup.emit(java.lang.Object, kotlin.coroutines.c):java.lang.Object");
    }
}
