package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.r8.T3;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.engine.taskengine.SequenceTask$InterruptStrategy;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.view.JankManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class C0 implements com.oplus.systemui.plugins.seedling.statemachine.animation.c {
    public final Context a;
    public final Handler b;
    public int c;
    public SimpleSceneBuilder$JankState d;
    public boolean e;
    public final v0 f;
    public final boolean g;
    public final z0 h;

    public C0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new Handler(Looper.getMainLooper());
        this.c = -1;
        this.d = SimpleSceneBuilder$JankState.b;
        this.e = true;
        this.f = new v0(3, this);
        this.g = true;
        this.h = new z0(this);
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.animation.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.oplus.systemui.plugins.seedling.engine.taskengine.q a(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.state.q.i;
        com.oplus.systemui.plugins.seedling.state.q qVarD = eVar.D();
        boolean z = eVar.D().c.d >= 1.0f;
        com.oplus.systemui.plugins.baseservice.g gVar = qVarD.c;
        com.oplus.systemui.plugins.common.util.o.c("Base", "SimpleSceneBuilder", null, new x0(gVar, z, 0));
        this.e = (gVar.c && z) ? false : true;
        C0822a c0822aA = seedlingContext.a();
        com.oplus.systemui.plugins.seedling.engine.taskengine.q qVar = new com.oplus.systemui.plugins.seedling.engine.taskengine.q(getName(), SequenceTask$InterruptStrategy.d, 4);
        if (!(c0822aA instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.Q)) {
            com.oplus.systemui.plugins.common.util.o.B("StatusBar", "SimpleSceneBuilder", "buildScene event type is wrong!", 8);
            return qVar;
        }
        com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q = (com.oplus.systemui.plugins.seedling.statemachine.fluid.Q) c0822aA;
        boolean z2 = q.h().h() != 3;
        if (this.e) {
            CallHandler.Companion.getInstance().schedForAnimation(getName() + "-" + c0822aA, true, z2);
            this.c = com.oplus.systemui.plugins.common.util.o.a();
            com.heytap.log.strategy.f.f = com.heytap.log.strategy.f.f + 1;
            com.heytap.log.strategy.f.J();
            Method method = com.heytap.log.strategy.f.d;
            if (method != null) {
                try {
                    method.invoke(com.heytap.log.strategy.f.c, 2, 1000);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    com.oplus.systemui.plugins.common.util.o.i("call Gc supression error, " + e.getMessage());
                }
            }
            com.oplus.systemui.plugins.seedling.util.a.a(Integer.valueOf(hashCode()), f(), -1);
        }
        com.oplus.systemui.plugins.common.util.o.c("CapsuleCard", "SimpleSceneBuilder", null, new u0(0, this, (com.oplus.systemui.plugins.seedling.statemachine.fluid.Q) c0822aA, z2));
        qVar.t(e(seedlingContext, q));
        qVar.u("StartPlay", new w0(0, seedlingContext, this));
        com.oplus.systemui.plugins.seedling.statemachine.animation.b bVar = new com.oplus.systemui.plugins.seedling.statemachine.animation.b(getName(), new B0(this, seedlingContext, q));
        qVar.t(bVar);
        qVar.u("EndPlay", new w0(bVar, seedlingContext));
        qVar.t(new com.oplus.systemui.plugins.seedling.engine.taskengine.g(com.heytap.log.a.f(getName(), "_after"), new y0(this, seedlingContext, q, 0)));
        T3 exceptionHandler = new T3(13);
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        qVar.d = exceptionHandler;
        return qVar;
    }

    public abstract com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b bVar, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q q);

    public final void d() {
        this.d = SimpleSceneBuilder$JankState.d;
        JankManager.getInstance().gfxSceneEnd(this.a, f().b());
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).b(this.h);
    }

    public com.oplus.systemui.plugins.seedling.engine.taskengine.g e(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        q(k(), false);
        return new com.oplus.systemui.plugins.seedling.engine.taskengine.g(com.heytap.log.a.f(getName(), "_pre"), new y0(this, seedlingContext, event, 1));
    }

    public abstract AnimatorSceneType f();

    public boolean g() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.seedling.statemachine.animation.c
    public final String getName() {
        return f().name();
    }

    public long h() {
        return 0L;
    }

    public int i() {
        return 7;
    }

    public int j() {
        return 0;
    }

    public abstract int k();

    public long l() {
        return -1L;
    }

    public void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        com.oplus.systemui.plugins.seedling.capsule.data.model.c cVar;
        Animator animator;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        com.oplus.systemui.plugins.seedling.statemachine.fluid.x xVarH = event.h();
        com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A a = xVarH instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A ? (com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.A) xVarH : null;
        if (a != null && (animator = (cVar = a.c).c) != null && !cVar.e) {
            animator.setDuration(0L);
            animator.start();
        }
        finish.invoke();
    }

    public void n(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        m(seedlingContext, event, new C0781q(this, seedlingContext, finish, 2));
    }

    public void o(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, v0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        m(seedlingContext, event, new C0753c(9, this, finish));
    }

    public void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        finish.invoke();
    }

    public final void q(int i, boolean z) {
        InstantContainer instantContainer;
        InstantContainer instantContainer2;
        InstantContainer instantContainer3;
        InstantContainer instantContainer4;
        CardContainer cardContainer;
        CardContainer cardContainer2;
        CapsuleContainer capsuleContainerL;
        CapsuleContainer capsuleContainerL2;
        int i2 = i & 1;
        Context context = this.a;
        if (i2 != 0) {
            com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.seedling.capsule.i.e;
            com.oplus.systemui.plugins.seedling.capsule.n nVar = cVar.u(context).c;
            if (nVar != null && (capsuleContainerL2 = nVar.l()) != null) {
                if (z) {
                    capsuleContainerL2.a(false);
                    capsuleContainerL2.c(false);
                } else {
                    capsuleContainerL2.c(true);
                    capsuleContainerL2.a(true);
                }
            }
            com.oplus.systemui.plugins.seedling.capsule.o oVar = cVar.u(context).d;
            if (oVar != null && (capsuleContainerL = oVar.l()) != null) {
                if (z) {
                    capsuleContainerL.a(false);
                    capsuleContainerL.c(false);
                } else {
                    capsuleContainerL.c(true);
                    capsuleContainerL.a(true);
                }
            }
        }
        int i3 = i & 2;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = com.oplus.systemui.plugins.seedling.card.window.i.o;
        if (i3 != 0) {
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g;
            if (eVar2 != null && (cardContainer2 = eVar2.getCardContainer()) != null) {
                cardContainer2.c(!z);
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar3 = eVar.s(context, null).g;
            if (eVar3 != null && (cardContainer = eVar3.getCardContainer()) != null) {
                cardContainer.a(!z);
            }
        }
        if ((i & 4) != 0) {
            if (z) {
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar4 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g;
                if (eVar4 != null && (instantContainer4 = eVar4.getInstantContainer()) != null) {
                    instantContainer4.a(!z);
                }
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar5 = eVar.s(context, null).g;
                if (eVar5 == null || (instantContainer3 = eVar5.getInstantContainer()) == null) {
                    return;
                }
                instantContainer3.c(!z);
                return;
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar6 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g;
            if (eVar6 != null && (instantContainer2 = eVar6.getInstantContainer()) != null) {
                instantContainer2.c(!z);
            }
            com.oplus.systemui.plugins.seedling.card.ui.view.e eVar7 = eVar.s(context, null).g;
            if (eVar7 == null || (instantContainer = eVar7.getInstantContainer()) == null) {
                return;
            }
            instantContainer.a(!z);
        }
    }

    public boolean r(C0822a c0822a) {
        return false;
    }
}
