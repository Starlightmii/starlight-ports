package n6;

import android.animation.Animator;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f7264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ExtendedFloatingActionButton extendedFloatingActionButton, n0 n0Var) {
        super(extendedFloatingActionButton, n0Var);
        this.f7264h = extendedFloatingActionButton;
    }

    @Override // n6.a
    public final int c() {
        return R$animator.mtrl_extended_fab_hide_motion_spec;
    }

    @Override // n6.a
    public final void d() {
        super.d();
        this.f7263g = true;
    }

    @Override // n6.a
    public final void e() {
        this.d.f8585a = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7264h;
        extendedFloatingActionButton.f4520t = 0;
        if (this.f7263g) {
            return;
        }
        extendedFloatingActionButton.setVisibility(8);
    }

    @Override // n6.a
    public final void f(Animator animator) {
        n0 n0Var = this.d;
        Animator animator2 = (Animator) n0Var.f8585a;
        if (animator2 != null) {
            animator2.cancel();
        }
        n0Var.f8585a = animator;
        this.f7263g = false;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7264h;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f4520t = 1;
    }

    @Override // n6.a
    public final void g() {
        this.f7264h.setVisibility(8);
    }

    @Override // n6.a
    public final boolean h() {
        int i7 = ExtendedFloatingActionButton.G;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7264h;
        if (extendedFloatingActionButton.getVisibility() == 0) {
            if (extendedFloatingActionButton.f4520t != 1) {
                return false;
            }
        } else if (extendedFloatingActionButton.f4520t == 2) {
            return false;
        }
        return true;
    }
}
