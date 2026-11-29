package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.r8.Wj;
import com.oplus.systemui.plugins.seedling.capsule.animation.C0800i;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0763h extends AbstractC0775n {
    public final Context k;
    public final boolean l;
    public final AnimatorSceneType m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0763h(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = context;
        this.l = z;
        this.m = AnimatorSceneType.CAPSULE_APPEAR;
    }

    public static com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o t(com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q) {
        if ((q instanceof C0830d) || (q instanceof C0833g)) {
            com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = q.h();
            if (xVarH instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                return (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) xVarH;
            }
        } else if (q instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N) {
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.q qVar = ((com.oplus.systemui.plugins.seedling.statemachine.fluid.N) q).e;
            if (qVar == null) {
                qVar = null;
            }
            com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVar = qVar != null ? qVar.c : null;
            if (oVar != null) {
                return oVar;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(final com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (AbstractC0751b.a() && !(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N) && !(event instanceof C0833g) && oVarT != null && oVarT.g.t()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        if (!AbstractC0751b.a() && oVarT != null && oVarT.g.t()) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        boolean z = oVarT != null ? oVarT.f : false;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
        Context context = this.k;
        com.oplus.systemui.plugins.seedling.capsule.h hVarI = cVar.u(context).i(z);
        CapsuleContainer capsuleContainerL = hVarI != null ? hVarI.l() : null;
        if (oVarT == null) {
            if (!(event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.L)) {
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            }
            if (capsuleContainerL != null && capsuleContainerL.j()) {
                return new Wj(context, false).k();
            }
            final int i = 1;
            return new C0800i(this.k, false, false, new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i) {
                        case 0:
                            seedlingContext.f(this.m);
                            break;
                        default:
                            seedlingContext.f(this.m);
                            break;
                    }
                    return Unit.a;
                }
            }, 12).k();
        }
        if (capsuleContainerL != null && capsuleContainerL.j()) {
            return new Wj(context, oVarT.f).k();
        }
        if (capsuleContainerL != null && capsuleContainerL.m == ContentState.d) {
            return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        }
        final int i2 = 0;
        return new C0800i(this.k, oVarT.f, this.l, new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        seedlingContext.f(this.m);
                        break;
                    default:
                        seedlingContext.f(this.m);
                        break;
                }
                return Unit.a;
            }
        }, 4).k();
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        return this.m;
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
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && ((!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))) && (hVar = this.j) != null)) {
            hVar.l().setAlpha(1.0f);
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
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && ((!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N))) && (hVar = this.j) != null)) {
            hVar.t();
        }
        super.n(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.h hVar;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        if (oVarT != null && (hVar = this.j) != null) {
            hVar.s(oVarT.z().b);
        }
        super.o(seedlingContext, event, finish);
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o oVarT = t(event);
        AnimatorSceneType animatorSceneType = this.m;
        if (oVarT != null) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarS = s(oVarT.f);
            this.j = hVarS;
            if (hVarS != null) {
                hVarS.v(animatorSceneType);
                hVarS.y(true, false);
                hVarS.z(oVarT.z(), false);
                if (!this.l) {
                    hVarS.x();
                }
                hVarS.p(animatorSceneType.name(), new C0755d((v0) finish, 2));
                return;
            }
        } else if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.L) {
            com.oplus.systemui.plugins.seedling.capsule.h hVarS2 = s(false);
            this.j = hVarS2;
            if (hVarS2 != null) {
                hVarS2.v(animatorSceneType);
                hVarS2.y(true, false);
                hVarS2.x();
                hVarS2.p(animatorSceneType.name(), new C0755d((v0) finish, 3));
                return;
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
