package kd;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.otaui.activity.fragment.FragmentBusy;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentBusy f10828b;

    public /* synthetic */ l(FragmentBusy fragmentBusy, int i9) {
        this.f10827a = i9;
        this.f10828b = fragmentBusy;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f10827a) {
            case 0:
                this.f10828b.f8275v = false;
                this.f10828b.t0(4);
                this.f10828b.o0();
                break;
            default:
                this.f10828b.f8275v = false;
                this.f10828b.t0(4);
                this.f10828b.o0();
                break;
        }
    }
}
