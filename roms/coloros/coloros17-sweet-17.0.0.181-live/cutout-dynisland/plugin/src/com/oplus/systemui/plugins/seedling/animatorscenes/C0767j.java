package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.widget.ImageView;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.C0822a;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0828b;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0829c;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0830d;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0832f;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.C0833g;
import com.oplus.systemui.plugins.seedling.statemachine.fluid.InterfaceC0831e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0767j extends AbstractC0775n {
    public final Context k;
    public final AnimatorSceneType l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0767j(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = context;
        this.l = AnimatorSceneType.CAPSULE_BUBBLE_SWITCH;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event instanceof C0828b;
        Context context = this.k;
        if (z && ((C0828b) event).e.b.g.c == ContentState.c) {
            return new com.oplus.systemui.plugins.seedling.capsule.animation.J(context).k();
        }
        if (z && ((C0828b) event).e.b.g.c == ContentState.b) {
            return new com.oplus.systemui.plugins.seedling.capsule.animation.D(context).k();
        }
        if (event instanceof C0830d) {
            InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
            if ((interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().c == ContentState.b) {
                return new com.oplus.systemui.plugins.seedling.capsule.animation.D(context).k();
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
        C0822a c0822a = seedlingContext.g;
        if (!(c0822a instanceof C0829c) && !(c0822a instanceof C0832f) && !(c0822a instanceof C0833g) && (!AbstractC0751b.a() || (!(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) && !(c0822a instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.N)))) {
            if (event instanceof C0828b) {
                com.oplus.systemui.plugins.seedling.capsule.h hVar2 = this.j;
                if (hVar2 != null) {
                    hVar2.z(((C0828b) event).e.b.g, false);
                    hVar2.l().getLeftMoon().setTranslationX(0.0f);
                    hVar2.l().getRightMoon().setTranslationX(0.0f);
                }
            } else if (event instanceof C0830d) {
                InterfaceC0831e interfaceC0831e = ((C0830d) event).e;
                if ((interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && (hVar = this.j) != null) {
                    hVar.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z(), false);
                    hVar.l().getLeftMoon().setTranslationX(0.0f);
                    hVar.l().getRightMoon().setTranslationX(0.0f);
                }
            }
        }
        super.m(seedlingContext, event, finish);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0089  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:38:0x0125  */
    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.AbstractC0775n, com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        C0830d c0830d;
        InterfaceC0831e interfaceC0831e;
        final com.oplus.systemui.plugins.seedling.capsule.h hVarS;
        final CapsuleView capsuleViewF;
        C0828b c0828b;
        final com.oplus.systemui.plugins.seedling.capsule.h hVarS2;
        final CapsuleView capsuleViewF2;
        Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(finish, "finish");
        boolean z = event instanceof C0828b;
        AnimatorSceneType animatorSceneType = this.l;
        if (z) {
            C0828b c0828b2 = (C0828b) event;
            if (c0828b2.e.b.g.c == ContentState.c) {
                com.oplus.systemui.plugins.seedling.capsule.h hVarS3 = s(false);
                this.j = hVarS3;
                if (hVarS3 != null) {
                    hVarS3.v(animatorSceneType);
                    if (hVarS3.l().getLeftMoon().getVisibility() != 0) {
                        hVarS3.l().getLeftMoon().setAlpha(0.0f);
                        hVarS3.l().getRightMoon().setAlpha(0.0f);
                    }
                    hVarS3.z(c0828b2.e.b.g, false);
                    CapsuleContainer capsuleContainerL = hVarS3.l();
                    CapsuleView capsuleViewF3 = capsuleContainerL.f(capsuleContainerL.l);
                    if (capsuleViewF3 != null) {
                        capsuleViewF3.setHidden(false);
                    }
                    hVarS3.l().getMiniView().setAlpha(0.0f);
                    hVarS3.p(animatorSceneType.name(), new C0755d((v0) finish, 4));
                    return;
                }
            } else if (z) {
                c0828b = (C0828b) event;
                if (c0828b.e.b.g.c == ContentState.b) {
                    hVarS2 = s(false);
                    this.j = hVarS2;
                    if (hVarS2 != null) {
                        hVarS2.v(animatorSceneType);
                        hVarS2.z(c0828b.e.b.g, false);
                        hVarS2.l().setCapsuleMiniViewShown(true);
                        hVarS2.l().setMoonViewShown(true);
                        CapsuleContainer capsuleContainerL2 = hVarS2.l();
                        capsuleViewF2 = capsuleContainerL2.f(capsuleContainerL2.l);
                        if (capsuleViewF2 != null) {
                            capsuleViewF2.setAlpha(0.0f);
                        }
                        final v0 v0Var = (v0) finish;
                        final int i = 0;
                        hVarS2.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i) {
                                    case 0:
                                        CapsuleView capsuleView = capsuleViewF2;
                                        int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS2;
                                        int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon = hVar.l().getLeftMoon();
                                        leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                        ImageView rightMoon = hVar.l().getRightMoon();
                                        rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                        v0Var.invoke();
                                        break;
                                    default:
                                        CapsuleView capsuleView2 = capsuleViewF2;
                                        int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS2;
                                        int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                        leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                        ImageView rightMoon2 = hVar2.l().getRightMoon();
                                        rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                        v0Var.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    }
                } else if (event instanceof C0830d) {
                    c0830d = (C0830d) event;
                    interfaceC0831e = c0830d.e;
                    if ((interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) && ((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) interfaceC0831e).z().c == ContentState.b) {
                        hVarS = s(false);
                        this.j = hVarS;
                        if (hVarS != null) {
                            hVarS.v(animatorSceneType);
                            hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), false);
                            hVarS.l().setCapsuleMiniViewShown(true);
                            hVarS.l().setMoonViewShown(true);
                            CapsuleContainer capsuleContainerL3 = hVarS.l();
                            capsuleViewF = capsuleContainerL3.f(capsuleContainerL3.l);
                            if (capsuleViewF != null) {
                                capsuleViewF.setAlpha(0.0f);
                            }
                            final v0 v0Var2 = (v0) finish;
                            final int i2 = 1;
                            hVarS.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (i2) {
                                        case 0:
                                            CapsuleView capsuleView = capsuleViewF;
                                            int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                            com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS;
                                            int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                            ImageView leftMoon = hVar.l().getLeftMoon();
                                            leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                            ImageView rightMoon = hVar.l().getRightMoon();
                                            rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                            v0Var2.invoke();
                                            break;
                                        default:
                                            CapsuleView capsuleView2 = capsuleViewF;
                                            int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                            com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS;
                                            int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                            ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                            leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                            ImageView rightMoon2 = hVar2.l().getRightMoon();
                                            rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                            v0Var2.invoke();
                                            break;
                                    }
                                    return Unit.a;
                                }
                            });
                            return;
                        }
                    }
                }
            } else if (event instanceof C0830d) {
                c0830d = (C0830d) event;
                interfaceC0831e = c0830d.e;
                if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                    hVarS = s(false);
                    this.j = hVarS;
                    if (hVarS != null) {
                        hVarS.v(animatorSceneType);
                        hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), false);
                        hVarS.l().setCapsuleMiniViewShown(true);
                        hVarS.l().setMoonViewShown(true);
                        CapsuleContainer capsuleContainerL4 = hVarS.l();
                        capsuleViewF = capsuleContainerL4.f(capsuleContainerL4.l);
                        if (capsuleViewF != null) {
                            capsuleViewF.setAlpha(0.0f);
                        }
                        final v0 v0Var3 = (v0) finish;
                        final int i3 = 1;
                        hVarS.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i3) {
                                    case 0:
                                        CapsuleView capsuleView = capsuleViewF;
                                        int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS;
                                        int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon = hVar.l().getLeftMoon();
                                        leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                        ImageView rightMoon = hVar.l().getRightMoon();
                                        rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                        v0Var3.invoke();
                                        break;
                                    default:
                                        CapsuleView capsuleView2 = capsuleViewF;
                                        int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS;
                                        int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                        leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                        ImageView rightMoon2 = hVar2.l().getRightMoon();
                                        rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                        v0Var3.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    }
                }
            }
        } else if (z) {
            c0828b = (C0828b) event;
            if (c0828b.e.b.g.c == ContentState.b) {
                hVarS2 = s(false);
                this.j = hVarS2;
                if (hVarS2 != null) {
                    hVarS2.v(animatorSceneType);
                    hVarS2.z(c0828b.e.b.g, false);
                    hVarS2.l().setCapsuleMiniViewShown(true);
                    hVarS2.l().setMoonViewShown(true);
                    CapsuleContainer capsuleContainerL5 = hVarS2.l();
                    capsuleViewF2 = capsuleContainerL5.f(capsuleContainerL5.l);
                    if (capsuleViewF2 != null) {
                        capsuleViewF2.setAlpha(0.0f);
                    }
                    final v0 v0Var4 = (v0) finish;
                    final int i4 = 0;
                    hVarS2.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i4) {
                                case 0:
                                    CapsuleView capsuleView = capsuleViewF2;
                                    int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                    com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS2;
                                    int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                    ImageView leftMoon = hVar.l().getLeftMoon();
                                    leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                    ImageView rightMoon = hVar.l().getRightMoon();
                                    rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                    v0Var4.invoke();
                                    break;
                                default:
                                    CapsuleView capsuleView2 = capsuleViewF2;
                                    int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                    com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS2;
                                    int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                    ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                    leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                    ImageView rightMoon2 = hVar2.l().getRightMoon();
                                    rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                    v0Var4.invoke();
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                    return;
                }
            } else if (event instanceof C0830d) {
                c0830d = (C0830d) event;
                interfaceC0831e = c0830d.e;
                if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                    hVarS = s(false);
                    this.j = hVarS;
                    if (hVarS != null) {
                        hVarS.v(animatorSceneType);
                        hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), false);
                        hVarS.l().setCapsuleMiniViewShown(true);
                        hVarS.l().setMoonViewShown(true);
                        CapsuleContainer capsuleContainerL6 = hVarS.l();
                        capsuleViewF = capsuleContainerL6.f(capsuleContainerL6.l);
                        if (capsuleViewF != null) {
                            capsuleViewF.setAlpha(0.0f);
                        }
                        final v0 v0Var5 = (v0) finish;
                        final int i5 = 1;
                        hVarS.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i5) {
                                    case 0:
                                        CapsuleView capsuleView = capsuleViewF;
                                        int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS;
                                        int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon = hVar.l().getLeftMoon();
                                        leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                        ImageView rightMoon = hVar.l().getRightMoon();
                                        rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                        v0Var5.invoke();
                                        break;
                                    default:
                                        CapsuleView capsuleView2 = capsuleViewF;
                                        int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                        com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS;
                                        int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                        ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                        leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                        ImageView rightMoon2 = hVar2.l().getRightMoon();
                                        rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                        v0Var5.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        });
                        return;
                    }
                }
            }
        } else if (event instanceof C0830d) {
            c0830d = (C0830d) event;
            interfaceC0831e = c0830d.e;
            if (interfaceC0831e instanceof com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) {
                hVarS = s(false);
                this.j = hVarS;
                if (hVarS != null) {
                    hVarS.v(animatorSceneType);
                    hVarS.z(((com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.o) c0830d.e).z(), false);
                    hVarS.l().setCapsuleMiniViewShown(true);
                    hVarS.l().setMoonViewShown(true);
                    CapsuleContainer capsuleContainerL7 = hVarS.l();
                    capsuleViewF = capsuleContainerL7.f(capsuleContainerL7.l);
                    if (capsuleViewF != null) {
                        capsuleViewF.setAlpha(0.0f);
                    }
                    final v0 v0Var6 = (v0) finish;
                    final int i6 = 1;
                    hVarS.p(animatorSceneType.name(), new Function0() { // from class: com.oplus.systemui.plugins.seedling.animatorscenes.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i6) {
                                case 0:
                                    CapsuleView capsuleView = capsuleViewF;
                                    int measuredWidth = capsuleView != null ? capsuleView.getMeasuredWidth() : 0;
                                    com.oplus.systemui.plugins.seedling.capsule.h hVar = hVarS;
                                    int measuredWidth2 = hVar.l().getMiniView().getMeasuredWidth();
                                    ImageView leftMoon = hVar.l().getLeftMoon();
                                    leftMoon.setTranslationX(((measuredWidth - measuredWidth2) / 2.0f) + leftMoon.getTranslationX());
                                    ImageView rightMoon = hVar.l().getRightMoon();
                                    rightMoon.setTranslationX(((measuredWidth2 - measuredWidth) / 2.0f) + rightMoon.getTranslationX());
                                    v0Var6.invoke();
                                    break;
                                default:
                                    CapsuleView capsuleView2 = capsuleViewF;
                                    int measuredWidth3 = capsuleView2 != null ? capsuleView2.getMeasuredWidth() : 0;
                                    com.oplus.systemui.plugins.seedling.capsule.h hVar2 = hVarS;
                                    int measuredWidth4 = hVar2.l().getMiniView().getMeasuredWidth();
                                    ImageView leftMoon2 = hVar2.l().getLeftMoon();
                                    leftMoon2.setTranslationX(((measuredWidth3 - measuredWidth4) / 2.0f) + leftMoon2.getTranslationX());
                                    ImageView rightMoon2 = hVar2.l().getRightMoon();
                                    rightMoon2.setTranslationX(((measuredWidth4 - measuredWidth3) / 2.0f) + rightMoon2.getTranslationX());
                                    v0Var6.invoke();
                                    break;
                            }
                            return Unit.a;
                        }
                    });
                    return;
                }
            }
        }
        super.p(seedlingContext, event, finish);
    }
}
