package com.oplus.systemui.plugins.shared.template.section.entity;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.view.ContentSwitchView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d implements com.oplus.systemui.plugins.shared.template.animator.page.e {
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a d;
    public final ViewGroup e;
    public com.oplus.systemui.plugins.shared.template.common.a f;
    public final CustomLottieView g;
    public final com.oplus.systemui.plugins.shared.template.component.module.p h;
    public final com.oplus.systemui.plugins.shared.template.component.module.p i;
    public final com.oplus.systemui.plugins.shared.template.component.module.i j;
    public final com.oplus.systemui.plugins.shared.template.component.module.i k;
    public final LACapsuleSectionStyle l;

    public g(Context context, com.oplus.systemui.plugins.shared.template.section.viewmodel.a vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.d = vm;
        this.e = containerView;
        CustomLottieView imgPrimary = (CustomLottieView) containerView.findViewById(R.id.img_primary);
        this.g = imgPrimary;
        Intrinsics.checkNotNullExpressionValue(imgPrimary, "imgPrimary");
        this.h = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, imgPrimary, vm.c(), "pic");
        View viewFindViewById = containerView.findViewById(R.id.img_secondary);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.i = new com.oplus.systemui.plugins.shared.template.component.module.p(context, containerView, (CustomLottieView) viewFindViewById, vm.c(), "mark");
        View viewFindViewById2 = containerView.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        com.oplus.systemui.plugins.shared.template.component.module.i iVar = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById2, vm.c(), "title");
        iVar.r();
        this.j = iVar;
        View viewFindViewById3 = containerView.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        com.oplus.systemui.plugins.shared.template.component.module.i iVar2 = new com.oplus.systemui.plugins.shared.template.component.module.i(context, containerView, (ContentSwitchView) viewFindViewById3, vm.c(), "content");
        iVar2.r();
        this.k = iVar2;
        this.l = LACapsuleSectionStyle.c;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.l;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.common.a b() {
        super.b();
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(this.e, Nf.a.e, new CapsuleImageTextSection$bind$1(this, null));
        this.f = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final void d() {
        this.k.getClass();
        this.j.getClass();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void dispose() {
        super.dispose();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.f;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final Animator e() {
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimator = (ValueAnimator) this.j.p.d;
        if (valueAnimator != null) {
            arrayList.add(valueAnimator);
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.k.p.d;
        if (valueAnimator2 != null) {
            arrayList.add(valueAnimator2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        return kotlin.collections.a.J(new Pair("pic", this.h), new Pair("mark", this.i), new Pair("title", this.j), new Pair("content", this.k));
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.page.e
    public final void i() {
        this.k.getClass();
        this.j.getClass();
    }
}
