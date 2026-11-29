package p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.LinearLayout;
import com.coui.appcompat.tablayout.COUISlidingTabStrip;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.COUITabView;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f8198c;

    public /* synthetic */ c(LinearLayout linearLayout, int i7, int i10) {
        this.f8196a = i10;
        this.f8198c = linearLayout;
        this.f8197b = i7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8196a) {
            case 0:
                int i7 = this.f8197b;
                COUISlidingTabStrip cOUISlidingTabStrip = (COUISlidingTabStrip) this.f8198c;
                cOUISlidingTabStrip.j = i7;
                cOUISlidingTabStrip.f3970k = 0.0f;
                cOUISlidingTabStrip.h();
                COUITabLayout cOUITabLayout = cOUISlidingTabStrip.f3983x;
                COUISlidingTabStrip cOUISlidingTabStrip2 = cOUITabLayout.J;
                int childCount = cOUISlidingTabStrip2.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = cOUISlidingTabStrip2.getChildAt(i10);
                    if (childAt instanceof COUITabView) {
                        ((COUITabView) childAt).getTextView().setTextColor(cOUITabLayout.U);
                    }
                }
                break;
            default:
                ((z6.e) this.f8198c).f11077b = this.f8197b;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f8196a) {
            case 1:
                ((z6.e) this.f8198c).f11077b = this.f8197b;
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
