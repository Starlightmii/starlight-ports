package n6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f7270c;
    public final /* synthetic */ o d;

    public h(o oVar, boolean z10, y yVar) {
        this.d = oVar;
        this.f7269b = z10;
        this.f7270c = yVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7268a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.d;
        oVar.f7304r = 0;
        oVar.f7298l = null;
        if (this.f7268a) {
            return;
        }
        boolean z10 = this.f7269b;
        oVar.f7308v.internalSetVisibility(z10 ? 8 : 4, z10);
        y yVar = this.f7270c;
        if (yVar != null) {
            ((pa.d) yVar.f8691b).n((FloatingActionButton) yVar.f8692c);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        o oVar = this.d;
        oVar.f7308v.internalSetVisibility(0, this.f7269b);
        oVar.f7304r = 1;
        oVar.f7298l = animator;
        this.f7268a = false;
    }
}
