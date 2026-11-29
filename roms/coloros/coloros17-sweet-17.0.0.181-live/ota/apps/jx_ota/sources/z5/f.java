package z5;

import android.animation.Animator;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f13741g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ExtendedFloatingActionButton extendedFloatingActionButton, androidx.core.view.h hVar) {
        super(extendedFloatingActionButton, hVar);
        this.f13741g = extendedFloatingActionButton;
    }

    @Override // z5.a
    public final int c() {
        return R$animator.mtrl_extended_fab_show_motion_spec;
    }

    @Override // z5.a
    public final void e() {
        this.d.f1387a = null;
        this.f13741g.f5564z = 0;
    }

    @Override // z5.a
    public final void f(Animator animator) {
        androidx.core.view.h hVar = this.d;
        Animator animator2 = (Animator) hVar.f1387a;
        if (animator2 != null) {
            animator2.cancel();
        }
        hVar.f1387a = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13741g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.f5564z = 2;
    }

    @Override // z5.a
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13741g;
        extendedFloatingActionButton.setVisibility(0);
        extendedFloatingActionButton.setAlpha(1.0f);
        extendedFloatingActionButton.setScaleY(1.0f);
        extendedFloatingActionButton.setScaleX(1.0f);
    }

    @Override // z5.a
    public final boolean h() {
        int i9 = ExtendedFloatingActionButton.M;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13741g;
        if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.f5564z != 2) {
                return false;
            }
        } else if (extendedFloatingActionButton.f5564z == 1) {
            return false;
        }
        return true;
    }
}
