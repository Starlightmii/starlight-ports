package com.oplus.systemui.plugins.shared.template.section.entity;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Ra;
import com.oplus.systemui.plugins.shared.data.media.model.A;
import com.oplus.systemui.plugins.shared.data.media.model.y;
import com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.section.media.k1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        A a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.template.component.model.v model = (com.oplus.systemui.plugins.shared.template.component.model.v) obj;
                com.oplus.systemui.plugins.common.util.o.c("Template", "AbstractSection", null, new com.oplus.systemui.plugins.shared.template.component.module.h((d) obj2, model, 3));
                Map.Entry entry = (Map.Entry) obj3;
                if (model != null) {
                    ((AbstractC0863a) entry.getValue()).n();
                    AbstractC0863a abstractC0863a = (AbstractC0863a) entry.getValue();
                    abstractC0863a.getClass();
                    Intrinsics.checkNotNullParameter(model, "model");
                    abstractC0863a.b(model);
                } else {
                    ((AbstractC0863a) entry.getValue()).l();
                }
                break;
            case 1:
                List list = (List) obj;
                com.oplus.systemui.plugins.common.util.o.t("Template", "CardNormalSection", "moduleNames, " + ((InterfaceC0172f8) obj3) + "@CardNormalSection, " + list);
                s sVar = (s) obj2;
                sVar.q(Boxing.boxBoolean(list.contains(sVar.x.f) || list.contains(sVar.y.f)));
                boolean zContains = list.contains(sVar.A.f);
                ViewGroup viewGroup = sVar.p;
                if (zContains || list.contains(sVar.D.f)) {
                    viewGroup.setVisibility(0);
                } else {
                    viewGroup.setVisibility(8);
                }
                boolean zContains2 = list.contains(sVar.B.f);
                ViewGroup viewGroup2 = sVar.q;
                if (zContains2 || list.contains(sVar.E.f)) {
                    viewGroup2.setVisibility(0);
                } else {
                    viewGroup2.setVisibility(8);
                }
                break;
            default:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                InterfaceC0206ge interfaceC0206ge = s1.B0;
                s1 s1Var = (s1) obj3;
                s1Var.getClass();
                y yVar = oVar != null ? oVar.b : null;
                CustomLottieView customLottieView = (CustomLottieView) obj2;
                customLottieView.setImageDrawable((yVar == null || (a = yVar.a) == null) ? null : a.a);
                customLottieView.setContentDescription(oVar != null ? oVar.g : null);
                k1 k1Var = s1Var.W;
                if (k1Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickCallback");
                    k1Var = null;
                }
                s1Var.t(customLottieView, oVar, null, k1Var);
                break;
        }
        return Unit.a;
    }
}
