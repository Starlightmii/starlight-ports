package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f1517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1519c;
    public final /* synthetic */ j d;

    public g(View view, ViewGroup viewGroup, j jVar, k1 k1Var) {
        this.f1517a = k1Var;
        this.f1518b = viewGroup;
        this.f1519c = view;
        this.d = jVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f1518b.post(new f(0, this));
        if (p0.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1517a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (p0.G(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1517a + " has reached onAnimationStart.");
        }
    }
}
