package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.ButtonListView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends d {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a d;
    public final ViewGroup e;
    public final com.oplus.systemui.plugins.shared.template.component.module.c f;
    public final com.oplus.systemui.plugins.shared.template.component.module.p g;
    public final LACapsuleSectionStyle h;

    public e(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.d = vm;
        this.e = containerView;
        com.oplus.systemui.plugins.shared.template.action.a aVarC = vm.c();
        View viewFindViewById = containerView.findViewById(R.id.button_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f = new com.oplus.systemui.plugins.shared.template.component.module.c(context, aVarC, (ButtonListView) viewFindViewById, 2, "buttonList", null);
        View viewFindViewById2 = containerView.findViewById(R.id.component_pic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.g = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById2, vm.c(), "picModule");
        this.h = LACapsuleSectionStyle.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.c cVar = this.f;
        Pair pair = new Pair(cVar.g, cVar);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar = this.g;
        return kotlin.collections.a.J(pair, new Pair(pVar.f, pVar));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.e;
    }
}
