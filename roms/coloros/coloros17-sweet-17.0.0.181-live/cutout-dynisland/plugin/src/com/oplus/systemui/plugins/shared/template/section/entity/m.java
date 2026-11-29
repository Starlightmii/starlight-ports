package com.oplus.systemui.plugins.shared.template.section.entity;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.ButtonListView;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends x {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final com.oplus.systemui.plugins.shared.template.component.module.p m;
    public final com.oplus.systemui.plugins.shared.template.component.module.i n;
    public final com.oplus.systemui.plugins.shared.template.component.module.i o;
    public final ButtonListView p;
    public final com.oplus.systemui.plugins.shared.template.component.module.c q;
    public final com.oplus.systemui.plugins.shared.template.component.module.p r;
    public final List s;

    public m(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        View viewFindViewById = containerView.findViewById(R.id.image_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.m = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById, vm.c(), "image");
        View viewFindViewById2 = containerView.findViewById(R.id.content_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.n = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById2, vm.c(), "content");
        View viewFindViewById3 = containerView.findViewById(R.id.sub_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.o = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById3, vm.c(), "subContent");
        View viewFindViewById4 = containerView.findViewById(R.id.button_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ButtonListView buttonListView = (ButtonListView) viewFindViewById4;
        this.p = buttonListView;
        this.q = new com.oplus.systemui.plugins.shared.template.component.module.c(context, vm.c(), buttonListView, 2, "buttonList", tVar);
        View viewFindViewById5 = containerView.findViewById(R.id.component_pic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.r = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById5, vm.c(), "picModule");
        this.s = AbstractC0324kl.B(buttonListView);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return LACardSectionStyle.i;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.p pVar = this.m;
        Pair pair = new Pair(pVar.f, pVar);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar = this.n;
        Pair pair2 = new Pair(iVar.f, iVar);
        com.oplus.systemui.plugins.shared.template.component.module.i iVar2 = this.o;
        Pair pair3 = new Pair(iVar2.f, iVar2);
        com.oplus.systemui.plugins.shared.template.component.module.c cVar = this.q;
        Pair pair4 = new Pair(cVar.g, cVar);
        com.oplus.systemui.plugins.shared.template.component.module.p pVar2 = this.r;
        return kotlin.collections.a.J(pair, pair2, pair3, pair4, new Pair(pVar2.f, pVar2));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final Animator n(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.p || child == this.l) {
            return x.m();
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final List p() {
        return this.s;
    }
}
