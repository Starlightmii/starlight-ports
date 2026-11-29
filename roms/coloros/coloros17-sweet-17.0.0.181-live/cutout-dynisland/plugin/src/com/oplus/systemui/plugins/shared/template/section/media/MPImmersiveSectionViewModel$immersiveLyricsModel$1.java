package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$immersiveLyricsModel$1", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPImmersiveSectionViewModel$immersiveLyricsModel$1 extends SuspendLambda implements Function4<com.oplus.systemui.plugins.shared.data.media.model.t, com.oplus.systemui.plugins.shared.data.media.model.v, Boolean, Continuation<? super Triple<? extends com.oplus.systemui.plugins.shared.data.media.model.t, ? extends com.oplus.systemui.plugins.shared.data.media.model.v, ? extends Boolean>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.t tVar, com.oplus.systemui.plugins.shared.data.media.model.v vVar, Boolean bool, Continuation<? super Triple<? extends com.oplus.systemui.plugins.shared.data.media.model.t, ? extends com.oplus.systemui.plugins.shared.data.media.model.v, ? extends Boolean>> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        MPImmersiveSectionViewModel$immersiveLyricsModel$1 mPImmersiveSectionViewModel$immersiveLyricsModel$1 = new MPImmersiveSectionViewModel$immersiveLyricsModel$1(4, continuation);
        mPImmersiveSectionViewModel$immersiveLyricsModel$1.L$0 = tVar;
        mPImmersiveSectionViewModel$immersiveLyricsModel$1.L$1 = vVar;
        mPImmersiveSectionViewModel$immersiveLyricsModel$1.Z$0 = zBooleanValue;
        return mPImmersiveSectionViewModel$immersiveLyricsModel$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        return new Triple((com.oplus.systemui.plugins.shared.data.media.model.t) this.L$0, (com.oplus.systemui.plugins.shared.data.media.model.v) this.L$1, Boxing.boxBoolean(this.Z$0));
    }
}
