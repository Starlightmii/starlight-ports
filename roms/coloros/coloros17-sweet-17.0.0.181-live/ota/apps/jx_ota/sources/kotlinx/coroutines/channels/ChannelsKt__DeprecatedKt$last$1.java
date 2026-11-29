package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {127, 130}, m = "last")
final class ChannelsKt__DeprecatedKt$last$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$last$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$last$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x0030, B:26:0x0068, B:28:0x0070, B:23:0x0059), top: B:43:0x0030 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:26:0x0068). Please report as a decompilation issue!!! */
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
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            r1 = r7 & r0
            if (r1 == 0) goto L11
            int r7 = r7 - r0
            r6.label = r7
            goto L17
        L11:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 r7 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1
            r7.<init>(r6)
            r6 = r7
        L17:
            java.lang.Object r7 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 0
            if (r1 == 0) goto L85
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L3f
            if (r1 != r3) goto L37
            java.lang.Object r1 = r6.L$2
            java.lang.Object r4 = r6.L$1
            kotlinx.coroutines.channels.d r4 = (kotlinx.coroutines.channels.d) r4
            java.lang.Object r5 = r6.L$0
            kotlinx.coroutines.channels.u r5 = (kotlinx.coroutines.channels.u) r5
            kotlin.d.b(r7)     // Catch: java.lang.Throwable -> L34
            goto L68
        L34:
            r6 = move-exception
            r2 = r5
            goto L8a
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            java.lang.Object r1 = r6.L$1
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r4 = r6.L$0
            kotlinx.coroutines.channels.u r4 = (kotlinx.coroutines.channels.u) r4
            kotlin.d.b(r7)     // Catch: java.lang.Throwable -> L7a
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L7a
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L7a
            if (r7 == 0) goto L7d
            java.lang.Object r7 = r1.c()     // Catch: java.lang.Throwable -> L7a
            r5 = r4
            r4 = r1
            r1 = r7
        L59:
            r6.L$0 = r5     // Catch: java.lang.Throwable -> L34
            r6.L$1 = r4     // Catch: java.lang.Throwable -> L34
            r6.L$2 = r1     // Catch: java.lang.Throwable -> L34
            r6.label = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r7 = r4.a(r6)     // Catch: java.lang.Throwable -> L34
            if (r7 != r0) goto L68
            goto L79
        L68:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L34
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r7 == 0) goto L75
            java.lang.Object r1 = r4.c()     // Catch: java.lang.Throwable -> L34
            goto L59
        L75:
            r5.b(r2)
            r0 = r1
        L79:
            return r0
        L7a:
            r6 = move-exception
            r2 = r4
            goto L8a
        L7d:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L7a
            java.lang.String r7 = "ReceiveChannel is empty."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L7a
            throw r6     // Catch: java.lang.Throwable -> L7a
        L85:
            kotlin.d.b(r7)
            throw r2     // Catch: java.lang.Throwable -> L89
        L89:
            r6 = move-exception
        L8a:
            throw r6     // Catch: java.lang.Throwable -> L8b
        L8b:
            r7 = move-exception
            kotlinx.coroutines.channels.n.e(r2, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
