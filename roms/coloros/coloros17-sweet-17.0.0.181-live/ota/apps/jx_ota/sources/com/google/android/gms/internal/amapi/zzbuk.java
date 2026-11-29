package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.n;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.flow.g;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbuk extends SuspendLambda implements c {
    Object zza;
    int zzb;
    final /* synthetic */ AtomicBoolean zzc;
    final /* synthetic */ zzbbj zzd;
    final /* synthetic */ h zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbuk(AtomicBoolean atomicBoolean, zzbbj zzbbjVar, h hVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzc = atomicBoolean;
        this.zzd = zzbbjVar;
        this.zze = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzbuk zzbukVar = new zzbuk(this.zzc, this.zzd, this.zze, cVar);
        zzbukVar.zzf = obj;
        return zzbukVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbuk) create((g) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: Exception -> 0x006c, TryCatch #0 {Exception -> 0x006c, blocks: (B:6:0x0011, B:23:0x0066, B:15:0x003d, B:18:0x004c, B:20:0x0054, B:9:0x001e, B:14:0x0037), top: B:34:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0063 -> B:7:0x0014). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.zzb
            r2 = 1
            if (r1 == 0) goto L22
            if (r1 == r2) goto L16
            java.lang.Object r1 = r6.zza
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r3 = r6.zzf
            kotlinx.coroutines.flow.g r3 = (kotlinx.coroutines.flow.g) r3
            kotlin.d.b(r7)     // Catch: java.lang.Exception -> L6c
        L14:
            r7 = r3
            goto L66
        L16:
            java.lang.Object r1 = r6.zza
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r3 = r6.zzf
            kotlinx.coroutines.flow.g r3 = (kotlinx.coroutines.flow.g) r3
            kotlin.d.b(r7)     // Catch: java.lang.Exception -> L6c
            goto L4c
        L22:
            kotlin.d.b(r7)
            java.lang.Object r7 = r6.zzf
            kotlinx.coroutines.flow.g r7 = (kotlinx.coroutines.flow.g) r7
            java.util.concurrent.atomic.AtomicBoolean r1 = r6.zzc
            r3 = 0
            boolean r1 = r1.compareAndSet(r3, r2)
            if (r1 == 0) goto L87
            com.google.android.gms.internal.amapi.zzbbj r1 = r6.zzd
            r1.zzd(r2)
            kotlinx.coroutines.channels.h r1 = r6.zze     // Catch: java.lang.Exception -> L6c
            kotlinx.coroutines.channels.d r1 = r1.iterator()     // Catch: java.lang.Exception -> L6c
        L3d:
            r6.zzf = r7     // Catch: java.lang.Exception -> L6c
            r6.zza = r1     // Catch: java.lang.Exception -> L6c
            r6.zzb = r2     // Catch: java.lang.Exception -> L6c
            java.lang.Object r3 = r1.a(r6)     // Catch: java.lang.Exception -> L6c
            if (r3 == r0) goto L71
            r5 = r3
            r3 = r7
            r7 = r5
        L4c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L6c
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Exception -> L6c
            if (r7 == 0) goto L6e
            java.lang.Object r7 = r1.c()     // Catch: java.lang.Exception -> L6c
            r6.zzf = r3     // Catch: java.lang.Exception -> L6c
            r6.zza = r1     // Catch: java.lang.Exception -> L6c
            r4 = 2
            r6.zzb = r4     // Catch: java.lang.Exception -> L6c
            java.lang.Object r7 = r3.emit(r7, r6)     // Catch: java.lang.Exception -> L6c
            if (r7 != r0) goto L14
            return r0
        L66:
            com.google.android.gms.internal.amapi.zzbbj r3 = r6.zzd     // Catch: java.lang.Exception -> L6c
            r3.zzd(r2)     // Catch: java.lang.Exception -> L6c
            goto L3d
        L6c:
            r7 = move-exception
            goto L72
        L6e:
            kotlin.n r6 = kotlin.n.f10928a
            return r6
        L71:
            return r0
        L72:
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Exception thrown while collecting requests"
            r0.<init>(r1)
            r0.initCause(r7)
            kotlinx.coroutines.channels.h r1 = r6.zze
            r1.b(r0)
            com.google.android.gms.internal.amapi.zzbbj r6 = r6.zzd
            r6.zzd(r2)
            throw r7
        L87:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "requests flow can only be collected once"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbuk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
