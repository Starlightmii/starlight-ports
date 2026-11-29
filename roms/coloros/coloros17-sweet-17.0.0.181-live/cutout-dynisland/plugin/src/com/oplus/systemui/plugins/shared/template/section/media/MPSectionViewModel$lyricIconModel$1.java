package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$lyricIconModel$1", f = "MPSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPSectionViewModel$lyricIconModel$1 extends SuspendLambda implements Function6<Boolean, com.oplus.systemui.plugins.shared.data.media.model.t, com.oplus.systemui.plugins.shared.data.model.h, Boolean, Boolean, Continuation<? super com.oplus.systemui.plugins.shared.template.section.model.media.m>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    public MPSectionViewModel$lyricIconModel$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Boolean bool, com.oplus.systemui.plugins.shared.data.media.model.t tVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Boolean bool2, Boolean bool3, Continuation<? super com.oplus.systemui.plugins.shared.template.section.model.media.m> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        boolean zBooleanValue3 = bool3.booleanValue();
        MPSectionViewModel$lyricIconModel$1 mPSectionViewModel$lyricIconModel$1 = new MPSectionViewModel$lyricIconModel$1(continuation);
        mPSectionViewModel$lyricIconModel$1.Z$0 = zBooleanValue;
        mPSectionViewModel$lyricIconModel$1.L$0 = tVar;
        mPSectionViewModel$lyricIconModel$1.L$1 = hVar;
        mPSectionViewModel$lyricIconModel$1.Z$1 = zBooleanValue2;
        mPSectionViewModel$lyricIconModel$1.Z$2 = zBooleanValue3;
        return mPSectionViewModel$lyricIconModel$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        boolean z = this.Z$0;
        com.oplus.systemui.plugins.shared.data.media.model.t tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        com.oplus.systemui.plugins.shared.template.section.model.media.l lVar = com.oplus.systemui.plugins.shared.template.section.model.media.l.a;
        if (z && !hVar.C && tVar != null && tVar.q) {
            LinkedHashMap linkedHashMap = tVar.g;
            if (z3 && z2) {
                Integer num = (Integer) linkedHashMap.get("topRightImmersiveIconOffToOn");
                if (num != null) {
                    return new com.oplus.systemui.plugins.shared.template.section.model.media.k(num.intValue());
                }
            } else if (z3) {
                Integer num2 = (Integer) linkedHashMap.get("topRightImmersiveIconOnToOff");
                if (num2 != null) {
                    return new com.oplus.systemui.plugins.shared.template.section.model.media.k(num2.intValue());
                }
            } else {
                Integer num3 = (Integer) linkedHashMap.get("topRightImmersiveIconDisable");
                if (num3 != null) {
                    return new com.oplus.systemui.plugins.shared.template.section.model.media.j(num3.intValue());
                }
            }
        }
        return lVar;
    }
}
