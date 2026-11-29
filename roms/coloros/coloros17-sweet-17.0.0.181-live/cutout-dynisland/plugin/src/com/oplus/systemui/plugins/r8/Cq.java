package com.oplus.systemui.plugins.r8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class Cq extends AnimatorListenerAdapter implements InterfaceC0355lo {
    public final ViewGroup a;
    public final View b;
    public final View c;
    public boolean d = true;
    public final /* synthetic */ C0536sa e;

    public Cq(C0536sa c0536sa, ViewGroup viewGroup, View view, View view2) {
        this.e = c0536sa;
        this.a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void a(AbstractC0383mo abstractC0383mo) {
        if (this.d) {
            g();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void b() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void c() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void d(AbstractC0383mo abstractC0383mo) {
        abstractC0383mo.y(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0355lo
    public final void e(AbstractC0383mo abstractC0383mo) {
    }

    public final void g() {
        this.c.setTag(R.id.save_overlay_view, null);
        this.a.getOverlay().remove(this.b);
        this.d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.a.getOverlay().remove(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.b;
        if (view.getParent() == null) {
            this.a.getOverlay().add(view);
            return;
        }
        AbstractC0383mo abstractC0383mo = this.e;
        ArrayList arrayList = abstractC0383mo.q;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(abstractC0383mo.r);
        abstractC0383mo.r = AbstractC0383mo.z;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator2 = animatorArr[i];
            animatorArr[i] = null;
            animator2.cancel();
        }
        abstractC0383mo.r = animatorArr;
        abstractC0383mo.w(abstractC0383mo, T3.d);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.c;
            View view2 = this.b;
            view.setTag(R.id.save_overlay_view, view2);
            this.a.getOverlay().add(view2);
            this.d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        g();
    }
}
