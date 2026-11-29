package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {450, 452}, m = "maxWith")
final class ChannelsKt__DeprecatedKt$maxWith$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$maxWith$1(kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$maxWith$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[PHI: r4 r5 r6 r9
      0x0066: PHI (r4v4 kotlinx.coroutines.channels.d) = (r4v3 kotlinx.coroutines.channels.d), (r4v6 kotlinx.coroutines.channels.d) binds: [B:23:0x0063, B:31:0x0088] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r5v4 kotlinx.coroutines.channels.u) = (r5v2 kotlinx.coroutines.channels.u), (r5v6 kotlinx.coroutines.channels.u) binds: [B:23:0x0063, B:31:0x0088] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r6v1 java.util.Comparator) = (r6v0 java.util.Comparator), (r6v3 java.util.Comparator) binds: [B:23:0x0063, B:31:0x0088] A[DONT_GENERATE, DONT_INLINE]
      0x0066: PHI (r9v9 java.lang.Object) = (r9v8 java.lang.Object), (r9v14 java.lang.Object) binds: [B:23:0x0063, B:31:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #2 {all -> 0x0038, blocks: (B:12:0x0034, B:28:0x0078, B:30:0x0080, B:25:0x0067), top: B:48:0x0034 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0075 -> B:28:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            r8.result = r9
            int r9 = r8.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r9 | r0
            r8.label = r9
            r1 = r9 & r0
            if (r1 == 0) goto L11
            int r9 = r9 - r0
            r8.label = r9
            goto L17
        L11:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1 r9 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1
            r9.<init>(r8)
            r8 = r9
        L17:
            java.lang.Object r9 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 0
            if (r1 == 0) goto L93
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L43
            if (r1 != r3) goto L3b
            java.lang.Object r1 = r8.L$3
            java.lang.Object r4 = r8.L$2
            kotlinx.coroutines.channels.d r4 = (kotlinx.coroutines.channels.d) r4
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.u r5 = (kotlinx.coroutines.channels.u) r5
            java.lang.Object r6 = r8.L$0
            java.util.Comparator r6 = (java.util.Comparator) r6
            kotlin.d.b(r9)     // Catch: java.lang.Throwable -> L38
            goto L78
        L38:
            r8 = move-exception
            r2 = r5
            goto L98
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            java.lang.Object r1 = r8.L$2
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r4 = r8.L$1
            kotlinx.coroutines.channels.u r4 = (kotlinx.coroutines.channels.u) r4
            java.lang.Object r5 = r8.L$0
            java.util.Comparator r5 = (java.util.Comparator) r5
            kotlin.d.b(r9)     // Catch: java.lang.Throwable -> L90
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L90
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L90
            if (r9 != 0) goto L5f
            r4.b(r2)
            r0 = r2
            goto L8f
        L5f:
            java.lang.Object r9 = r1.c()     // Catch: java.lang.Throwable -> L90
            r6 = r5
            r5 = r4
            r4 = r1
        L66:
            r1 = r9
        L67:
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L38
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L38
            r8.L$2 = r4     // Catch: java.lang.Throwable -> L38
            r8.L$3 = r1     // Catch: java.lang.Throwable -> L38
            r8.label = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r9 = r4.a(r8)     // Catch: java.lang.Throwable -> L38
            if (r9 != r0) goto L78
            goto L8f
        L78:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L38
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r9 == 0) goto L8b
            java.lang.Object r9 = r4.c()     // Catch: java.lang.Throwable -> L38
            int r7 = r6.compare(r1, r9)     // Catch: java.lang.Throwable -> L38
            if (r7 >= 0) goto L67
            goto L66
        L8b:
            r5.b(r2)
            r0 = r1
        L8f:
            return r0
        L90:
            r8 = move-exception
            r2 = r4
            goto L98
        L93:
            kotlin.d.b(r9)
            throw r2     // Catch: java.lang.Throwable -> L97
        L97:
            r8 = move-exception
        L98:
            throw r8     // Catch: java.lang.Throwable -> L99
        L99:
            r9 = move-exception
            kotlinx.coroutines.channels.n.e(r2, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
