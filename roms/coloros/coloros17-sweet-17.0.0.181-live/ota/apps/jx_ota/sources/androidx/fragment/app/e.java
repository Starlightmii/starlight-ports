package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1664b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f1665e;

    public e(ViewGroup viewGroup, View view, boolean z10, w0 w0Var, j jVar) {
        this.f1663a = viewGroup;
        this.f1664b = view;
        this.c = z10;
        this.d = w0Var;
        this.f1665e = jVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f1663a;
        View view = this.f1664b;
        viewGroup.endViewTransition(view);
        if (this.c) {
            this.d.f1778a.applyState(view);
        }
        this.f1665e.b();
    }
}
