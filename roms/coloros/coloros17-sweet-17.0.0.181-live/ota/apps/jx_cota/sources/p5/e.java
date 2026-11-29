package p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.coui.appcompat.tablayout.COUISlidingTabStrip;
import com.coui.appcompat.tablayout.COUITabView;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ COUITabView f8204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ COUITabView f8205c;
    public final /* synthetic */ COUISlidingTabStrip d;

    public e(COUISlidingTabStrip cOUISlidingTabStrip, int i7, COUITabView cOUITabView, COUITabView cOUITabView2) {
        this.d = cOUISlidingTabStrip;
        this.f8203a = i7;
        this.f8204b = cOUITabView;
        this.f8205c = cOUITabView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i7 = this.f8203a;
        COUISlidingTabStrip cOUISlidingTabStrip = this.d;
        cOUISlidingTabStrip.j = i7;
        cOUISlidingTabStrip.f3970k = 0.0f;
        COUITabView cOUITabView = this.f8204b;
        if (cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().setTextColor(cOUISlidingTabStrip.f3983x.O);
        }
        COUITabView cOUITabView2 = this.f8205c;
        if (cOUITabView2.getTextView() != null) {
            cOUITabView2.getTextView().setTextColor(cOUISlidingTabStrip.f3983x.N);
        }
    }
}
