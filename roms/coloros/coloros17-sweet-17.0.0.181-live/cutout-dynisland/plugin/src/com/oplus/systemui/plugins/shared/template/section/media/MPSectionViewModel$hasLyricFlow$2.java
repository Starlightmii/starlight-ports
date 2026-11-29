package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$hasLyricFlow$2", f = "MPSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPSectionViewModel$hasLyricFlow$2 extends SuspendLambda implements Function3<List<? extends com.oplus.systemui.plugins.shared.data.media.model.r>, String, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.data.media.model.r>>, Object> {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(List<? extends com.oplus.systemui.plugins.shared.data.media.model.r> list, String str, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.data.media.model.r>> continuation) {
        MPSectionViewModel$hasLyricFlow$2 mPSectionViewModel$hasLyricFlow$2 = new MPSectionViewModel$hasLyricFlow$2(3, continuation);
        mPSectionViewModel$hasLyricFlow$2.L$0 = list;
        return mPSectionViewModel$hasLyricFlow$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        return (List) this.L$0;
    }
}
