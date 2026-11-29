package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$immersiveLyricsModel$2", f = "MPImmersiveSectionViewModel.kt", i = {0, 3, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5}, l = {170, 173, 181, 191, 195, 201, 203}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "progress", "lines", "currentTime", "currentPosition", "$this$transformLatest", "progress", "lines", "currentTime", "$this$transformLatest", "lines", "nextTime"}, s = {"L$0", "L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
final class MPImmersiveSectionViewModel$immersiveLyricsModel$2 extends SuspendLambda implements Function3<Ra, Triple<? extends com.oplus.systemui.plugins.shared.data.media.model.t, ? extends com.oplus.systemui.plugins.shared.data.media.model.v, ? extends Boolean>, Continuation<? super Unit>, Object> {
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C0914q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPImmersiveSectionViewModel$immersiveLyricsModel$2(C0914q c0914q, Continuation continuation) {
        super(3, continuation);
        this.this$0 = c0914q;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Ra ra, Triple<? extends com.oplus.systemui.plugins.shared.data.media.model.t, ? extends com.oplus.systemui.plugins.shared.data.media.model.v, ? extends Boolean> triple, Continuation<? super Unit> continuation) {
        MPImmersiveSectionViewModel$immersiveLyricsModel$2 mPImmersiveSectionViewModel$immersiveLyricsModel$2 = new MPImmersiveSectionViewModel$immersiveLyricsModel$2(this.this$0, continuation);
        mPImmersiveSectionViewModel$immersiveLyricsModel$2.L$0 = ra;
        mPImmersiveSectionViewModel$immersiveLyricsModel$2.L$1 = triple;
        return mPImmersiveSectionViewModel$immersiveLyricsModel$2.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x0140  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0156, code lost:
    
        if (r3.a(r2, r12) == r0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016f, code lost:
    
        if (r8.a(r13, r12) == r0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0196, code lost:
    
        if (r1.a(r13, r12) == r0) goto L74;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$immersiveLyricsModel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
