package o6;

import aa.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import z5.o;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12013a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f12014b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public b(boolean z10, View view, View view2) {
        this.f12014b = z10;
        this.c = view;
        this.d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f12013a) {
            case 0:
                if (!this.f12014b) {
                    ((View) this.c).setVisibility(4);
                    View view = (View) this.d;
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            default:
                o oVar = (o) this.d;
                oVar.f13774r = 0;
                oVar.f13768l = null;
                g gVar = (g) this.c;
                if (gVar != null) {
                    ((hg.c) gVar.f195b).K();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f12013a) {
            case 0:
                if (this.f12014b) {
                    ((View) this.c).setVisibility(0);
                    View view = (View) this.d;
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
                break;
            default:
                o oVar = (o) this.d;
                oVar.f13778v.internalSetVisibility(0, this.f12014b);
                oVar.f13774r = 2;
                oVar.f13768l = animator;
                break;
        }
    }

    public b(o oVar, boolean z10, g gVar) {
        this.d = oVar;
        this.f12014b = z10;
        this.c = gVar;
    }
}
