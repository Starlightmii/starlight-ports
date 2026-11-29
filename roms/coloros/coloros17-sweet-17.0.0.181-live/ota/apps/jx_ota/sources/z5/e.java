package z5;

import android.animation.Animator;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f13740h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ExtendedFloatingActionButton extendedFloatingActionButton, androidx.core.view.h hVar) {
        super(extendedFloatingActionButton, hVar);
        this.f13740h = extendedFloatingActionButton;
    }

    @Override // z5.a
    public final int c() {
        return R$animator.mtrl_extended_fab_hide_motion_spec;
    }

    @Override // z5.a
    public final void d() {
        super.d();
        this.f13739g = true;
    }

    @Override // z5.a
    public final void e() {
        this.d.f1387a = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13740h;
        extendedFloatingActionButton.f5564z = 0;
        if (this.f13739g) {
            return;
        }
        extendedFloatingActionButton.setVisibility(8);
    }

    @Override // z5.a
    public final void f(Animator animator) {
        androidx.core.view.h hVar = this.d;
        Animator animator2 = (Animator) hVar.f1387a;
        if (animator2 != null) {
            animator2.cancel();
        }
        hVar.f1387a = animator;
        this.f13739g = false;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13740h;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f5564z = 1;
    }

    @Override // z5.a
    public final void g() {
        this.f13740h.setVisibility(8);
    }

    @Override // z5.a
    public final boolean h() {
        int i9 = ExtendedFloatingActionButton.M;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13740h;
        if (extendedFloatingActionButton.getVisibility() == 0) {
            if (extendedFloatingActionButton.f5564z != 1) {
                return false;
            }
        } else if (extendedFloatingActionButton.f5564z == 2) {
            return false;
        }
        return true;
    }
}
