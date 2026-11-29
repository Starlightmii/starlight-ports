package n6;

import android.animation.Animator;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f7265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ExtendedFloatingActionButton extendedFloatingActionButton, n0 n0Var) {
        super(extendedFloatingActionButton, n0Var);
        this.f7265g = extendedFloatingActionButton;
    }

    @Override // n6.a
    public final int c() {
        return R$animator.mtrl_extended_fab_show_motion_spec;
    }

    @Override // n6.a
    public final void e() {
        this.d.f8585a = null;
        this.f7265g.f4520t = 0;
    }

    @Override // n6.a
    public final void f(Animator animator) {
        n0 n0Var = this.d;
        Animator animator2 = (Animator) n0Var.f8585a;
        if (animator2 != null) {
            animator2.cancel();
        }
        n0Var.f8585a = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7265g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f4520t = 2;
    }

    @Override // n6.a
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7265g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.setAlpha(1.0f);
        extendedFloatingActionButton.setScaleY(1.0f);
        extendedFloatingActionButton.setScaleX(1.0f);
    }

    @Override // n6.a
    public final boolean h() {
        int i7 = ExtendedFloatingActionButton.G;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7265g;
        if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f4520t != 2) {
                return false;
            }
        } else if (extendedFloatingActionButton.f4520t == 1) {
            return false;
        }
        return true;
    }
}
