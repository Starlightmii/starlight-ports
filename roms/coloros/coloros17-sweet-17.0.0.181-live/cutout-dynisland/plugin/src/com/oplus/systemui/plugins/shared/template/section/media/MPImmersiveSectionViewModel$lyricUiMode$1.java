package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$lyricUiMode$1", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPImmersiveSectionViewModel$lyricUiMode$1 extends SuspendLambda implements Function5<Boolean, com.oplus.systemui.plugins.shared.data.media.model.t, com.oplus.systemui.plugins.shared.data.model.h, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Boolean bool, com.oplus.systemui.plugins.shared.data.media.model.t tVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Boolean bool2, Continuation<? super Boolean> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        MPImmersiveSectionViewModel$lyricUiMode$1 mPImmersiveSectionViewModel$lyricUiMode$1 = new MPImmersiveSectionViewModel$lyricUiMode$1(5, continuation);
        mPImmersiveSectionViewModel$lyricUiMode$1.Z$0 = zBooleanValue;
        mPImmersiveSectionViewModel$lyricUiMode$1.L$0 = tVar;
        mPImmersiveSectionViewModel$lyricUiMode$1.L$1 = hVar;
        mPImmersiveSectionViewModel$lyricUiMode$1.Z$1 = zBooleanValue2;
        return mPImmersiveSectionViewModel$lyricUiMode$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        boolean z2 = this.Z$0;
        com.oplus.systemui.plugins.shared.data.media.model.t tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        boolean z3 = this.Z$1;
        if (!hVar.C && z3 && z2 && tVar != null) {
            z = tVar.q;
        }
        return Boxing.boxBoolean(z);
    }
}
