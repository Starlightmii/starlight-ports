package com.google.android.gms.internal.amapi;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.n;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbtu extends SuspendLambda implements c {
    public static final /* synthetic */ int zzj = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzavm zzd;
    final /* synthetic */ zzavn zze;
    final /* synthetic */ zzazz zzf;
    final /* synthetic */ zzazu zzg;
    final /* synthetic */ g zzh;
    final /* synthetic */ zzbtp zzi;
    private /* synthetic */ Object zzk;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbtu(zzavm zzavmVar, zzavn zzavnVar, zzazz zzazzVar, zzazu zzazuVar, g gVar, zzbtp zzbtpVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzd = zzavmVar;
        this.zze = zzavnVar;
        this.zzf = zzazzVar;
        this.zzg = zzazuVar;
        this.zzh = gVar;
        this.zzi = zzbtpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzbtu zzbtuVar = new zzbtu(this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, cVar);
        zzbtuVar.zzk = obj;
        return zzbtuVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbtu) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00be  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c9 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:7:0x0019, B:26:0x00df, B:18:0x00b0, B:21:0x00c1, B:23:0x00c9, B:13:0x0037), top: B:42:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00dd -> B:8:0x001c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbtu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
