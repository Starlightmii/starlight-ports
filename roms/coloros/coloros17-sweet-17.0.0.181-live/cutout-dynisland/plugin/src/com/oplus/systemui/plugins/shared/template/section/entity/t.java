package com.oplus.systemui.plugins.shared.template.section.entity;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.module.B;
import com.oplus.systemui.plugins.shared.template.component.view.ButtonListView;
import com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressBarView;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends x {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final LACardSectionStyle m;
    public final ButtonListView n;
    public final List o;
    public final B p;
    public final com.oplus.systemui.plugins.shared.template.component.module.c q;

    public t(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        this.m = LACardSectionStyle.k;
        View viewFindViewById = containerView.findViewById(R.id.progress_button_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ButtonListView buttonListView = (ButtonListView) viewFindViewById;
        this.n = buttonListView;
        this.o = AbstractC0324kl.B(buttonListView);
        View viewFindViewById2 = containerView.findViewById(R.id.notification_progress_bar_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.p = new B(context, containerView, (NotificationProgressBarView) viewFindViewById2, ((Boolean) vm.g().getValue()).booleanValue());
        this.q = new com.oplus.systemui.plugins.shared.template.component.module.c(context, vm.c(), buttonListView, 3, "progressButtonList", tVar);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.m;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        B b = this.p;
        b.getClass();
        Pair pair = new Pair("progress", b);
        com.oplus.systemui.plugins.shared.template.component.module.c cVar = this.q;
        return kotlin.collections.a.J(pair, new Pair(cVar.g, cVar));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final Animator n(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child == this.n || child == this.l) {
            return x.m();
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.x
    public final List p() {
        return this.o;
    }
}
