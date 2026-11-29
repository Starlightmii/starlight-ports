package com.oplus.systemui.plugins.seedling.common.transition;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ActivityTransitionAnimator$Runner$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        h hVar = (h) this.receiver;
        hVar.a.getMainExecutor().execute(new com.oplus.systemui.livealert.seedling.origin.x(27, hVar));
        return Unit.a;
    }
}
