package kotlinx.coroutines.channels;

import com.heytap.backup.sdk.common.utils.ModuleType;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.channels.v;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {514, ModuleType.TYPE_CALLRECORD}, m = "filterNotNullTo")
final class ChannelsKt__DeprecatedKt$filterNotNullTo$3<E, C extends v> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$filterNotNullTo$3(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$filterNotNullTo$3> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x005c, B:16:0x003f, B:18:0x0047, B:20:0x004d, B:15:0x003c), top: B:37:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[Catch: all -> 0x0025, TryCatch #1 {all -> 0x0025, blocks: (B:8:0x0021, B:23:0x005c, B:16:0x003f, B:18:0x0047, B:20:0x004d, B:15:0x003c), top: B:37:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004b -> B:23:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0059 -> B:23:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            r7.result = r8
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r7.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r2 = 0
            if (r0 == 0) goto L70
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L30
            if (r0 != r3) goto L28
            java.lang.Object r0 = r7.L$2
            kotlinx.coroutines.channels.d r0 = (kotlinx.coroutines.channels.d) r0
            java.lang.Object r5 = r7.L$1
            kotlinx.coroutines.channels.u r5 = (kotlinx.coroutines.channels.u) r5
            java.lang.Object r6 = r7.L$0
            kotlinx.coroutines.channels.v r6 = (kotlinx.coroutines.channels.v) r6
            kotlin.d.b(r8)     // Catch: java.lang.Throwable -> L25
            goto L5c
        L25:
            r7 = move-exception
            r2 = r5
            goto L75
        L28:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L30:
            java.lang.Object r0 = r7.L$2
            kotlinx.coroutines.channels.d r0 = (kotlinx.coroutines.channels.d) r0
            java.lang.Object r5 = r7.L$1
            kotlinx.coroutines.channels.u r5 = (kotlinx.coroutines.channels.u) r5
            java.lang.Object r6 = r7.L$0
            kotlinx.coroutines.channels.v r6 = (kotlinx.coroutines.channels.v) r6
            kotlin.d.b(r8)     // Catch: java.lang.Throwable -> L25
        L3f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L25
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L25
            if (r8 == 0) goto L6b
            java.lang.Object r8 = r0.c()     // Catch: java.lang.Throwable -> L25
            if (r8 == 0) goto L5c
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L25
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L25
            r7.L$2 = r0     // Catch: java.lang.Throwable -> L25
            r7.label = r3     // Catch: java.lang.Throwable -> L25
            java.lang.Object r8 = r6.v(r8, r7)     // Catch: java.lang.Throwable -> L25
            if (r8 != r1) goto L5c
            goto L6f
        L5c:
            r7.L$0 = r6     // Catch: java.lang.Throwable -> L25
            r7.L$1 = r5     // Catch: java.lang.Throwable -> L25
            r7.L$2 = r0     // Catch: java.lang.Throwable -> L25
            r7.label = r4     // Catch: java.lang.Throwable -> L25
            java.lang.Object r8 = r0.a(r7)     // Catch: java.lang.Throwable -> L25
            if (r8 != r1) goto L3f
            goto L6f
        L6b:
            r5.b(r2)
            r1 = r6
        L6f:
            return r1
        L70:
            kotlin.d.b(r8)
            throw r2     // Catch: java.lang.Throwable -> L74
        L74:
            r7 = move-exception
        L75:
            throw r7     // Catch: java.lang.Throwable -> L76
        L76:
            r8 = move-exception
            kotlinx.coroutines.channels.n.e(r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
