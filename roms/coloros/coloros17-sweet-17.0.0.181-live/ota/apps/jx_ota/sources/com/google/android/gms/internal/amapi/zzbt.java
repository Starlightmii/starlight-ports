package com.google.android.gms.internal.amapi;

import android.content.Context;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.time.DurationUnit;
import kotlin.time.b;
import o9.e;
import z3.a;
import z3.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzbt {
    private static final zzajh zza = zzajg.zza("WorkAccountManager");
    private static final long zzb;
    private final c zzc;

    static {
        int i9 = b.c;
        zzb = e.m0(1, DurationUnit.SECONDS);
    }

    public zzbt(Context context) {
        j.g(context, "context");
        com.oplus.drs.core.rt.c cVar = a.f13713a;
        this.zzc = new c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzd(a5.b bVar, kotlin.coroutines.c cVar) {
        zzbr zzbrVar;
        if (cVar instanceof zzbr) {
            zzbrVar = (zzbr) cVar;
            int i9 = zzbrVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbrVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzbrVar = new zzbr(this, cVar);
            }
        } else {
            zzbrVar = new zzbr(this, cVar);
        }
        Object objF = zzbrVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbrVar.zzc;
        try {
            if (i10 == 0) {
                d.b(objF);
                zzbrVar.zzc = 1;
                objF = e.f(bVar, zzbrVar);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.b(objF);
            }
            return Result.m48constructorimpl(objF);
        } catch (Throwable th) {
            return Result.m48constructorimpl(d.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
    /* JADX WARN: Code duplicated, block: B:35:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object zzb(com.google.android.gms.internal.amapi.zzee r13, kotlin.coroutines.c r14) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbt.zzb(com.google.android.gms.internal.amapi.zzee, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0090  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:42:0x00f3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object zzc(kotlin.coroutines.c r12) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.amapi.zzbt.zzc(kotlin.coroutines.c):java.lang.Object");
    }
}
