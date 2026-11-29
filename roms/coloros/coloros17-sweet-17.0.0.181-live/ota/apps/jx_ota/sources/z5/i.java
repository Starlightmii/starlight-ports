package z5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f13745b;
    public final /* synthetic */ aa.g c;
    public final /* synthetic */ o d;

    public i(o oVar, boolean z10, aa.g gVar) {
        this.d = oVar;
        this.f13745b = z10;
        this.c = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f13744a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.d;
        oVar.f13774r = 0;
        oVar.f13768l = null;
        if (this.f13744a) {
            return;
        }
        boolean z10 = this.f13745b;
        oVar.f13778v.internalSetVisibility(z10 ? 8 : 4, z10);
        aa.g gVar = this.c;
        if (gVar != null) {
            ((hg.c) gVar.f195b).J((FloatingActionButton) gVar.c);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        o oVar = this.d;
        oVar.f13778v.internalSetVisibility(0, this.f13745b);
        oVar.f13774r = 1;
        oVar.f13768l = animator;
        this.f13744a = false;
    }
}
