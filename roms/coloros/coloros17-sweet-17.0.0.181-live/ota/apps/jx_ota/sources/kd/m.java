package kd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.oplus.otaui.activity.fragment.FragmentBusy;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f10830b;
    public final /* synthetic */ FragmentBusy c;
    public final /* synthetic */ AnimatorListenerAdapter d;

    public /* synthetic */ m(FragmentBusy fragmentBusy, View view, AnimatorListenerAdapter animatorListenerAdapter, int i9) {
        this.f10829a = i9;
        this.c = fragmentBusy;
        this.f10830b = view;
        this.d = animatorListenerAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f10829a) {
            case 0:
                FragmentBusy fragmentBusy = this.c;
                if (fragmentBusy.D == animator) {
                    fragmentBusy.D = null;
                }
                View view = this.f10830b;
                if (view.getLayerType() == 2) {
                    view.setLayerType(0, null);
                }
                break;
            default:
                FragmentBusy fragmentBusy2 = this.c;
                if (fragmentBusy2.D == animator) {
                    fragmentBusy2.D = null;
                }
                View view2 = this.f10830b;
                if (view2.getLayerType() == 2) {
                    view2.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f10829a) {
            case 0:
                FragmentBusy fragmentBusy = this.c;
                if (fragmentBusy.D == animator) {
                    fragmentBusy.D = null;
                    View view = this.f10830b;
                    if (view.getLayerType() == 2) {
                        view.setLayerType(0, null);
                    }
                    ((l) this.d).onAnimationEnd(animator);
                    break;
                }
                break;
            default:
                FragmentBusy fragmentBusy2 = this.c;
                if (fragmentBusy2.D == animator) {
                    fragmentBusy2.D = null;
                    View view2 = this.f10830b;
                    if (view2.getLayerType() == 2) {
                        view2.setLayerType(0, null);
                    }
                    ((l) this.d).onAnimationEnd(animator);
                    break;
                }
                break;
        }
    }
}
