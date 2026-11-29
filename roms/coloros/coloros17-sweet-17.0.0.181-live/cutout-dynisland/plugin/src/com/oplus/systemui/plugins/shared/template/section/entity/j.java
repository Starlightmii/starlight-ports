package com.oplus.systemui.plugins.shared.template.section.entity;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.ButtonListView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j extends x {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final ButtonListView m;
    public final com.oplus.systemui.plugins.shared.template.component.module.c n;
    public final LACardSectionStyle o;
    public final List p;

    public j(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        View viewFindViewById = containerView.findViewById(R.id.button_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ButtonListView buttonListView = (ButtonListView) viewFindViewById;
        this.m = buttonListView;
        this.n = new com.oplus.systemui.plugins.shared.template.component.module.c(context, vm.c(), buttonListView, 5, "buttonList", tVar);
        this.o = LACardSectionStyle.f;
        this.p = AbstractC0324kl.B(buttonListView);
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
        com.oplus.systemui.plugins.shared.template.component.module.c cVar = this.n;
        return kotlin.collections.a.I(new Pair(cVar.g, cVar));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final Animator n(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.m || child == this.l) {
            return x.m();
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final List p() {
        return this.p;
    }
}
