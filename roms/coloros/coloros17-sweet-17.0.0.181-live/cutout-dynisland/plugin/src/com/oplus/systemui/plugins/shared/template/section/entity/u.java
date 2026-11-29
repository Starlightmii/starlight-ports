package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class u extends x {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final com.oplus.systemui.plugins.shared.template.component.module.n m;
    public final com.oplus.systemui.plugins.shared.template.component.module.p n;
    public final LACardSectionStyle o;

    public u(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        View viewFindViewById = containerView.findViewById(R.id.component_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.m = new com.oplus.systemui.plugins.shared.template.component.module.n(context, containerView, (IconLabelView) viewFindViewById, vm.c(), "labelModule");
        View viewFindViewById2 = containerView.findViewById(R.id.component_pic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.n = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById2, vm.c(), "picModule");
        this.o = LACardSectionStyle.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.o;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.n nVar = this.m;
        Pair pair = new Pair(nVar.f, nVar);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar = this.n;
        return kotlin.collections.a.J(pair, new Pair(pVar.f, pVar));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }
}
