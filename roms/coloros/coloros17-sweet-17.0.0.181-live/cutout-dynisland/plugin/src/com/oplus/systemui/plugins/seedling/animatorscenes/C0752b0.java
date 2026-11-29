package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0752b0 extends C0 {
    public final /* synthetic */ int i;
    public final AnimatorSceneType j;
    public final com.oplus.systemui.plugins.seedling.card.window.i k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0752b0(Context context, int i) {
        super(context);
        this.i = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = AnimatorSceneType.LARGE_INSTANT_CARD_EXPAND_FADEOUT_BY_INTERRUPT;
                this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = AnimatorSceneType.SMALL_DISAPPEAR_AND_LARGE_EXPAND_FADEOUT_BY_INTERRUPT;
                this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = AnimatorSceneType.SMALL_DISAPPEAR_AND_LARGE_SHRINK_FADEOUT_BY_INTERRUPT;
                this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(context, "context");
                super(context);
                this.j = AnimatorSceneType.SMALL_TO_SMALL_DISAPPEAR_BY_INTERRUPT;
                this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
            default:
                Intrinsics.checkNotNullParameter(context, "context");
                this.j = AnimatorSceneType.START_TO_INSTANT_CARD_WITHOUT_ANIM;
                this.k = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final com.oplus.systemui.plugins.seedling.engine.animatorengine.h c(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event) {
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar;
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.s sVar;
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar2;
        View view;
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "InstantCardAppearNoAnim", "createAnimationScene, animatorSceneType " + this.j + ".");
                return new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.j.name(), true);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.k.g;
                InstantContainer instantContainer = eVar != null ? eVar.getInstantContainer() : null;
                if (instantContainer == null || !instantContainer.isAttachedToWindow()) {
                    com.oplus.systemui.plugins.common.util.o.j("CapsuleCard", "LargeInstantCardExpandFadeOutByInterruptSceneBuilder", "buildScene failed: wrong event, instantContainer=" + instantContainer, 8);
                } else {
                    hVar.t(new com.oplus.systemui.plugins.seedling.card.animation.B(instantContainer).k());
                }
                return hVar;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar2 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.j.name(), true);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2 = this.k.g;
                InstantContainer instantContainer2 = eVar2 != null ? eVar2.getInstantContainer() : null;
                if (instantContainer2 != null && instantContainer2.isAttachedToWindow()) {
                    hVar2.t(new com.oplus.systemui.plugins.seedling.card.animation.B(instantContainer2).k());
                }
                return hVar2;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar3 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.j.name(), true);
                com.oplus.systemui.plugins.seedling.card.ui.view.e eVar3 = this.k.g;
                View view2 = null;
                InstantContainer instantContainer3 = eVar3 != null ? eVar3.getInstantContainer() : null;
                if (instantContainer3 != null && instantContainer3.isAttachedToWindow()) {
                    com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVar3 = qVarY != null ? qVarY.i.e : null;
                    if (qVarY != null && (nVar = qVarY.i.e) != null) {
                        view2 = nVar.c;
                    }
                    hVar3.t(new C0555t1(2, nVar3, view2).k()).R(new com.oplus.systemui.plugins.seedling.card.animation.A(instantContainer3, true, instantContainer3.getOldInstantView(), true).k());
                }
                return hVar3;
            default:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar4 = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(this.j.name(), true);
                if (event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y) {
                    com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK = null;
                    hVarK = null;
                    hVarK = null;
                    hVarK = null;
                    com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY2 = event != null ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
                    com.oplus.systemui.plugins.seedling.card.window.f fVar = this.k.h;
                    InstantContainer instantContainer4 = fVar != null ? fVar.r : null;
                    if (instantContainer4 != null && instantContainer4.isAttachedToWindow()) {
                        View oldInstantView = instantContainer4.getOldInstantView();
                        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVarK2 = (oldInstantView == null || oldInstantView.getVisibility() != 0) ? null : new C0555t1(2, instantContainer4.getOldUiState(), oldInstantView).k();
                        if (qVarY2 != null && (nVar2 = (sVar = qVarY2.i).e) != null && (view = nVar2.c) != null && view.getVisibility() == 0) {
                            com.oplus.systemui.plugins.seedling.card.ui.model.n nVar4 = sVar.e;
                            hVarK = new C0555t1(2, nVar4, nVar4 != null ? nVar4.c : null).k();
                        }
                        if (hVarK2 != null) {
                            hVar4.t(hVarK2).U(hVarK);
                        } else if (hVarK != null) {
                            hVar4.t(hVarK);
                        }
                    }
                }
                return hVar4;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final AnimatorSceneType f() {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.j;
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public final int k() {
        switch (this.i) {
            case 0:
                return 4;
            case 1:
                return 5;
            case 2:
                return 4;
            case 3:
                return 4;
            default:
                return 4;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void m(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.i) {
            case 1:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
                iVar.h();
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                if (fVar != null) {
                    InstantContainer instantContainer = fVar.r;
                    instantContainer.setAlpha(0.0f);
                    instantContainer.j();
                    instantContainer.l = null;
                }
                iVar.j(false);
                super.m(seedlingContext, event, finish);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar2 = this.k;
                iVar2.h();
                com.oplus.systemui.plugins.seedling.card.window.f fVar2 = iVar2.h;
                if (fVar2 != null) {
                    InstantContainer instantContainer2 = fVar2.r;
                    instantContainer2.setAlpha(0.0f);
                    instantContainer2.j();
                    instantContainer2.l = null;
                }
                iVar2.j(false);
                super.m(seedlingContext, event, finish);
                break;
            case 3:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
                com.oplus.systemui.plugins.seedling.card.window.i iVar3 = this.k;
                com.oplus.systemui.plugins.seedling.card.window.f fVar3 = iVar3.h;
                if (fVar3 != null) {
                    InstantContainer instantContainer3 = fVar3.r;
                    instantContainer3.setAlpha(0.0f);
                    instantContainer3.j();
                    iVar3.j(false);
                    instantContainer3.i();
                    instantContainer3.l = null;
                    com.oplus.systemui.plugins.seedling.card.window.f.o(fVar3, qVarY != null ? qVarY.i.e : null, 6);
                }
                super.m(seedlingContext, event, finish);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar4 = this.k;
                com.oplus.systemui.plugins.seedling.card.window.f fVar4 = iVar4.h;
                if (fVar4 != null) {
                    com.oplus.systemui.plugins.seedling.card.ui.viewmodel.q qVarY2 = event instanceof com.oplus.systemui.plugins.seedling.statemachine.fluid.y ? ((com.oplus.systemui.plugins.seedling.statemachine.fluid.y) event).e.y() : null;
                    if (qVarY2 != null) {
                        com.oplus.systemui.plugins.seedling.card.window.f.o(fVar4, qVarY2.i.e, 6);
                    }
                    InstantContainer instantContainer4 = fVar4.r;
                    instantContainer4.setAlpha(0.0f);
                    instantContainer4.j();
                    iVar4.j(false);
                }
                super.m(seedlingContext, event, finish);
                break;
            default:
                super.m(seedlingContext, event, finish);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.C0
    public void p(com.oplus.systemui.plugins.seedling.statemachine.event.b seedlingContext, com.oplus.systemui.plugins.seedling.statemachine.fluid.Q event, Function0 finish) {
        switch (this.i) {
            case 0:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.i iVar = this.k;
                iVar.j(true);
                com.oplus.systemui.plugins.seedling.card.window.f fVar = iVar.h;
                if (fVar != null) {
                    InstantContainer instantContainer = fVar.r;
                    instantContainer.setAlpha(1.0f);
                    instantContainer.g();
                    instantContainer.s();
                }
                super.p(seedlingContext, event, finish);
                break;
            case 4:
                Intrinsics.checkNotNullParameter(seedlingContext, "seedlingContext");
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(finish, "finish");
                com.oplus.systemui.plugins.seedling.card.window.f fVar2 = this.k.h;
                if (fVar2 != null) {
                    ArrayList arrayList = new ArrayList();
                    InstantContainer instantContainer2 = fVar2.r;
                    int childCount = instantContainer2.getChildCount();
                    int i = 0;
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = instantContainer2.getChildAt(i2);
                        if (childAt.getVisibility() != 0 || !childAt.isShown()) {
                            arrayList.add(childAt);
                        }
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        instantContainer2.removeView((View) obj);
                    }
                }
                super.p(seedlingContext, event, finish);
                break;
            default:
                super.p(seedlingContext, event, finish);
                break;
        }
    }
}
