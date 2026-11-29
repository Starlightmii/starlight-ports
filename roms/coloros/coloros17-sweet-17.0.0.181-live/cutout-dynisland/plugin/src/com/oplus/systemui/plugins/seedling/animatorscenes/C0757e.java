package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0796e;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0757e extends AbstractC0775n {
    public final Context k;
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0757e(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = context;
        this.l = AnimatorSceneType.APP_TO_CAPSULE;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            if ((c0830d.e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && (hVar = this.j) != null) {
                CapsuleContainer capsuleContainerL = hVar.l();
                CapsuleView capsuleViewF = capsuleContainerL.f(capsuleContainerL.l);
                InterfaceC0831e interfaceC0831e = c0830d.e;
                CapsuleView capsuleViewF2 = capsuleContainerL.f(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().b);
                if (capsuleViewF != null && capsuleViewF2 != null) {
                    return new C0796e(this.k, capsuleContainerL, capsuleViewF, capsuleViewF2, ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().b(), ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f, new C0753c(0, seedlingContext, this)).k();
                }
                com.oplus.systemui.plugins.common.util.o.B("Capsule", "AppToCapsuleSceneBuilder", "createAnimationScene wrong: oldCapsuleView=" + capsuleViewF + " newCapsuleView=" + capsuleViewF2, 8);
            }
        }
        return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        return 1;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0830d) {
            InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
            if ((interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && (hVar = this.j) != null) {
                hVar.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z(), false);
                hVar.l().getLeftMoon().setTranslationX(0.0f);
                hVar.l().getRightMoon().setTranslationX(0.0f);
            }
        }
        super.m(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && ((!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))) && (event instanceof C0830d))) {
            InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
            if ((interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && (hVar = this.j) != null) {
                hVar.s(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().b);
            }
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (event instanceof C0830d) {
            C0830d c0830d = (C0830d) event;
            InterfaceC0831e interfaceC0831e = c0830d.e;
            if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).f);
                this.j = hVarS;
                if (hVarS != null) {
                    AnimatorSceneType animatorSceneType = this.l;
                    hVarS.v(animatorSceneType);
                    hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), true);
                    hVarS.p(animatorSceneType.name(), new C0755d((v0) finish, 0));
                    return;
                }
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
