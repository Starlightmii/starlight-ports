package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleView;
import com.oplus.systemui.plugins.shared.template.component.media.view.LiveAlertTextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.animatorscenes.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0789x extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C0789x(View view, Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = view;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        switch (this.a) {
            case 1:
                Intrinsics.checkNotNullParameter(animation, "animation");
                LiveAlertTextView liveAlertTextView = (LiveAlertTextView) this.b;
                liveAlertTextView.setVisibility(4);
                liveAlertTextView.setAlpha(0.0f);
                LiveAlertTextView liveAlertTextView2 = (LiveAlertTextView) this.c;
                liveAlertTextView2.setVisibility(0);
                liveAlertTextView2.setAlpha(1.0f);
                com.oplus.systemui.plugins.shared.template.component.media.view.r rVar = (com.oplus.systemui.plugins.shared.template.component.media.view.r) this.d;
                String str = rVar.e;
                if (str == null) {
                    ((com.oplus.systemui.plugins.shared.data.media.model.w) this.e).invoke();
                } else {
                    rVar.e = null;
                    rVar.c(str, false);
                }
                break;
            default:
                super.onAnimationEnd(animation);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0790y c0790y = (C0790y) this.c;
                com.oplus.systemui.livealert.classic.source.d dVar = c0790y.l;
                View view = this.b;
                view.removeCallbacks(dVar);
                com.oplus.systemui.livealert.classic.source.d dVar2 = new com.oplus.systemui.livealert.classic.source.d(14, (CapsuleContainer) this.d, (CapsuleView) this.e);
                c0790y.l = dVar2;
                view.post(dVar2);
                break;
            default:
                Intrinsics.checkNotNullParameter(animation, "animation");
                LiveAlertTextView liveAlertTextView = (LiveAlertTextView) this.b;
                liveAlertTextView.setVisibility(0);
                liveAlertTextView.setAlpha(1.0f);
                LiveAlertTextView liveAlertTextView2 = (LiveAlertTextView) this.c;
                liveAlertTextView2.setVisibility(0);
                liveAlertTextView2.setAlpha(0.0f);
                break;
        }
    }
}
