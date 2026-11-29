package com.oplus.systemui.plugins.shared.template.page.entity;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.template.component.model.F;
import com.oplus.systemui.plugins.shared.template.page.view.PageBackgroundView;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import com.oplus.systemui.plugins.shared.template.section.entity.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        LayoutTransition layoutTransition;
        boolean z = false;
        m mVar = null;
        Object obj2 = this.c;
        switch (this.b) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                q qVar = (q) obj2;
                m mVar2 = qVar.k;
                if (mVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    mVar2 = null;
                }
                if (mVar2.getItemCount() != iIntValue) {
                    m mVar3 = qVar.k;
                    if (mVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        mVar = mVar3;
                    }
                    mVar.notifyDataSetChanged();
                }
                qVar.k().setUserInputEnabled(iIntValue > 1);
                break;
            case 1:
                List<F> list = (List) obj;
                com.oplus.systemui.plugins.common.util.o.t("Template", "SingleCardPage", "collect setMultiLightParams " + list);
                ((PageBackgroundView) obj2).setMultiLightParams(list);
                break;
            case 2:
                Map map = (Map) obj;
                u uVar = (u) obj2;
                for (String str : uVar.k().keySet()) {
                    w wVar = (w) uVar.k().get(str);
                    if (wVar != null && !map.keySet().contains(str)) {
                        com.oplus.systemui.plugins.common.util.o.t("Template", "SinglePage", "onSectionRemoved: " + str + " " + wVar.a());
                        uVar.l(str);
                    }
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    w wVar2 = (w) uVar.k().get(str2);
                    com.oplus.systemui.plugins.common.util.o.t("Template", "SinglePage", "sectionName: " + str2 + ", style:" + value + ", " + (wVar2 != null ? wVar2.a() : null));
                    if (value != null) {
                        w wVar3 = (w) uVar.k().get(str2);
                        if (!Intrinsics.areEqual(wVar3 != null ? wVar3.a() : null, value)) {
                            w wVar4 = (w) uVar.k().get(str2);
                            if (wVar4 != null) {
                                wVar4.dispose();
                            }
                            uVar.m(str2, value, uVar.c().h(str2));
                            w wVar5 = (w) uVar.k().get(str2);
                            if (wVar5 != null) {
                                wVar5.b();
                            }
                        }
                    }
                }
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                com.heytap.log.a.u("isSetImmersiveClickListener ", "Template", "CardNormalSection", zBooleanValue);
                ((com.oplus.systemui.plugins.shared.template.section.entity.s) obj2).x.d.setClickable(zBooleanValue);
                break;
            case 4:
                x xVar = (x) obj2;
                if (((Boolean) obj).booleanValue() && !xVar.o()) {
                    z = true;
                }
                if (z) {
                    ViewGroup child = xVar.h();
                    C0057b4 c0057b4 = x.j;
                    Intrinsics.checkNotNullParameter(child, "child");
                    Animator animatorN = xVar.n(child);
                    LayoutTransition layoutTransition2 = xVar.f;
                    if (animatorN != null) {
                        layoutTransition2.setAnimator(3, animatorN);
                    }
                    xVar.h().setLayoutTransition(layoutTransition2);
                    ((com.oplus.systemui.plugins.shared.template.animator.transition.c) xVar.g.getValue()).a();
                } else {
                    xVar.h().setLayoutTransition(null);
                    C0057b4 c0057b5 = x.j;
                    ((com.oplus.systemui.plugins.shared.template.animator.transition.c) xVar.g.getValue()).d();
                }
                for (ViewGroup viewGroup : xVar.p()) {
                    if (z) {
                        LinkedHashMap linkedHashMap = xVar.e;
                        Object objL = linkedHashMap.get(viewGroup);
                        if (objL == null) {
                            C0057b4 c0057b6 = x.j;
                            objL = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e.l();
                            linkedHashMap.put(viewGroup, objL);
                        }
                        layoutTransition = (LayoutTransition) objL;
                    } else {
                        layoutTransition = null;
                    }
                    viewGroup.setLayoutTransition(layoutTransition);
                }
                break;
            default:
                com.oplus.systemui.plugins.common.util.n.a(new com.oplus.systemui.plugins.shared.template.wrapper.impl.s((com.oplus.systemui.plugins.shared.template.wrapper.impl.u) obj2, (com.oplus.systemui.plugins.shared.data.model.g) obj, 1));
                break;
        }
        return Unit.a;
    }
}
