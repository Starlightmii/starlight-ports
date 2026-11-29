package com.oplus.systemui.plugins.shared.template.section.entity;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends x {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a k;
    public final ViewGroup l;
    public final com.oplus.systemui.plugins.shared.template.component.module.k m;
    public final LACardSectionStyle n;

    public k(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.k = vm;
        this.l = containerView;
        View viewFindViewById = containerView.findViewById(R.id.remote_parent);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.m = new com.oplus.systemui.plugins.shared.template.component.module.k(context, (FrameLayout) viewFindViewById, vm.c());
        this.n = LACardSectionStyle.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.n;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.k;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        com.oplus.systemui.plugins.shared.template.component.module.k kVar = this.m;
        kVar.getClass();
        return kotlin.collections.a.I(new Pair("customModule", kVar));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.l;
    }
}
