package com.oplus.systemui.plugins.shared.template.section.entity;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0057b4;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends d {
    public static final C0057b4 j = new C0057b4(2);
    public com.oplus.systemui.plugins.shared.template.common.a d;
    public final LinkedHashMap e = new LinkedHashMap();
    public final LayoutTransition f;
    public final InterfaceC0206ge g;
    public final kotlinx.coroutines.flow.p h;
    public final EmptyList i;

    public x() {
        LayoutTransition layoutTransitionL = com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e.l();
        this.f = layoutTransitionL;
        this.g = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(12, this));
        this.h = AbstractC0423o8.a(Boolean.FALSE);
        layoutTransitionL.setAnimateParentHierarchy(false);
        layoutTransitionL.enableTransitionType(4);
        layoutTransitionL.addTransitionListener(new com.oplus.systemui.plugins.shared.template.page.entity.a(1, this));
        this.i = EmptyList.b;
    }

    public static AnimatorSet m() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(j);
        animatorSet.playTogether(ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.ALPHA, 1.0f, 0.0f), ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.SCALE_X, 1.0f, 0.8f), ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.SCALE_Y, 1.0f, 0.8f));
        return animatorSet;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public com.oplus.systemui.plugins.shared.template.common.a b() {
        super.b();
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(h(), EmptyCoroutineContext.INSTANCE, new TransitionSection$bind$1(this, null));
        this.d = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public void dispose() {
        super.dispose();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.d;
        if (aVar != null) {
            aVar.dispose();
        }
        h().setLayoutTransition(null);
        Iterator it = p().iterator();
        while (it.hasNext()) {
            ((ViewGroup) it.next()).setLayoutTransition(null);
        }
        this.e.clear();
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.g.getValue()).d();
    }

    public Animator n(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return null;
    }

    public boolean o() {
        return false;
    }

    public List p() {
        return this.i;
    }
}
