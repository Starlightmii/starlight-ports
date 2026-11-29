package com.oplus.systemui.plugins.r8;

import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R6 implements Function2 {
    public final /* synthetic */ int b;

    public /* synthetic */ R6(int i) {
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i;
        switch (this.b) {
            case 0:
                return CombinedContext.toString$lambda$2((String) obj, (CoroutineContext.Element) obj2);
            case 1:
                return CoroutineContext.DefaultImpls.plus$lambda$0((CoroutineContext) obj, (CoroutineContext.Element) obj2);
            case 2:
                CapsuleContainer asyncInvoke = (CapsuleContainer) obj;
                com.oplus.systemui.plugins.seedling.engine.utils.a invokeTracer = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj2;
                Intrinsics.checkNotNullParameter(asyncInvoke, "$this$asyncInvoke");
                Intrinsics.checkNotNullParameter(invokeTracer, "invokeTracer");
                if (!asyncInvoke.isLaidOut() || asyncInvoke.isLayoutRequested()) {
                    asyncInvoke.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.e(invokeTracer, 0));
                } else {
                    invokeTracer.a();
                }
                return Unit.a;
            case 3:
                CardContainer asyncInvoke2 = (CardContainer) obj;
                com.oplus.systemui.plugins.seedling.engine.utils.a invokeTracer2 = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj2;
                Intrinsics.checkNotNullParameter(asyncInvoke2, "$this$asyncInvoke");
                Intrinsics.checkNotNullParameter(invokeTracer2, "invokeTracer");
                if (!asyncInvoke2.isLaidOut() || asyncInvoke2.isLayoutRequested()) {
                    asyncInvoke2.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.e(invokeTracer2, 1));
                } else {
                    invokeTracer2.a();
                }
                return Unit.a;
            case 4:
                InstantContainer asyncInvoke3 = (InstantContainer) obj;
                com.oplus.systemui.plugins.seedling.engine.utils.a invokeTracer3 = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj2;
                Intrinsics.checkNotNullParameter(asyncInvoke3, "$this$asyncInvoke");
                Intrinsics.checkNotNullParameter(invokeTracer3, "invokeTracer");
                if (!asyncInvoke3.isLaidOut() || asyncInvoke3.isLayoutRequested()) {
                    asyncInvoke3.addOnLayoutChangeListener(new com.oplus.systemui.plugins.seedling.capsule.e(invokeTracer3, 2));
                } else {
                    invokeTracer3.a();
                }
                return Unit.a;
            default:
                com.oplus.systemui.plugins.seedling.data.interactor.n a = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj;
                com.oplus.systemui.plugins.seedling.data.interactor.n b = (com.oplus.systemui.plugins.seedling.data.interactor.n) obj2;
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(b, "b");
                if ((!a.a() || b.a()) && b.c() - a.c() >= 0.0f) {
                    i = (a.a() || !b.a() || b.c() - a.c() <= 0.0f) ? 0 : 1;
                } else {
                    i = -1;
                }
                return Integer.valueOf(i);
        }
    }
}
