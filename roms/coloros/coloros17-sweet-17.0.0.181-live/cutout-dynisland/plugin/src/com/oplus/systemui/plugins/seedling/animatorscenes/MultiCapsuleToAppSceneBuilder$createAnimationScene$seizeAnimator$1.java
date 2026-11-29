package com.oplus.systemui.plugins.seedling.animatorscenes;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class MultiCapsuleToAppSceneBuilder$createAnimationScene$seizeAnimator$1 extends FunctionReferenceImpl implements Function1<C0822a, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C0822a c0822a) {
        C0822a c0822a2 = c0822a;
        ((t0) this.receiver).getClass();
        return Boolean.valueOf((c0822a2 instanceof C0829c) || (c0822a2 instanceof C0832f) || (c0822a2 instanceof C0833g) || (AbstractC0751b.a() && ((c0822a2 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) || (c0822a2 instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))));
    }
}
