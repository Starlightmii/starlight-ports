package c7;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import n6.o;
import r8.y;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2708a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2710c;
    public final /* synthetic */ Object d;

    public b(boolean z10, View view, View view2) {
        this.f2709b = z10;
        this.f2710c = view;
        this.d = view2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2708a) {
            case 0:
                if (!this.f2709b) {
                    ((View) this.f2710c).setVisibility(4);
                    View view = (View) this.d;
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
                break;
            default:
                o oVar = (o) this.d;
                oVar.f7304r = 0;
                oVar.f7298l = null;
                y yVar = (y) this.f2710c;
                if (yVar != null) {
                    ((pa.d) yVar.f8691b).o();
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2708a) {
            case 0:
                if (this.f2709b) {
                    ((View) this.f2710c).setVisibility(0);
                    View view = (View) this.d;
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                }
                break;
            default:
                o oVar = (o) this.d;
                oVar.f7308v.internalSetVisibility(0, this.f2709b);
                oVar.f7304r = 2;
                oVar.f7298l = animator;
                break;
        }
    }

    public b(o oVar, boolean z10, y yVar) {
        this.d = oVar;
        this.f2709b = z10;
        this.f2710c = yVar;
    }
}
