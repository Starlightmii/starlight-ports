package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1500c;
    public final /* synthetic */ k1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f1501e;

    public d(ViewGroup viewGroup, View view, boolean z10, k1 k1Var, j jVar) {
        this.f1498a = viewGroup;
        this.f1499b = view;
        this.f1500c = z10;
        this.d = k1Var;
        this.f1501e = jVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f1498a;
        View view = this.f1499b;
        viewGroup.endViewTransition(view);
        k1 k1Var = this.d;
        if (this.f1500c) {
            a0.c.a(view, k1Var.f1545a);
        }
        this.f1501e.a();
        if (p0.G(2)) {
            Log.v("FragmentManager", "Animator from operation " + k1Var + " has ended.");
        }
    }
}
