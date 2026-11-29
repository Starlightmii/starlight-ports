package com.google.android.gms.internal.amapi;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.n;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.y;
import sf.b;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbun extends SuspendLambda implements c {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ b zze;
    final /* synthetic */ f zzf;
    final /* synthetic */ zzbuf zzg;
    final /* synthetic */ zzbbj zzh;
    private /* synthetic */ Object zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbun(b bVar, f fVar, zzbuf zzbufVar, zzbbj zzbbjVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zze = bVar;
        this.zzf = fVar;
        this.zzg = zzbufVar;
        this.zzh = zzbbjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzbun zzbunVar = new zzbun(this.zze, this.zzf, this.zzg, this.zzh, cVar);
        zzbunVar.zzi = obj;
        return zzbunVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbun) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        if (r12.collect(r8, r11) != r0) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbun.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
