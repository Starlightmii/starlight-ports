package n6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import i0.o0;
import java.util.WeakHashMap;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f7260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f7262i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ExtendedFloatingActionButton extendedFloatingActionButton, n0 n0Var, f fVar, boolean z10) {
        super(extendedFloatingActionButton, n0Var);
        this.f7262i = extendedFloatingActionButton;
        this.f7260g = fVar;
        this.f7261h = z10;
    }

    @Override // n6.a
    public final AnimatorSet a() {
        c6.e eVar = this.f7245f;
        if (eVar == null) {
            if (this.f7244e == null) {
                this.f7244e = c6.e.b(this.f7241a, c());
            }
            eVar = this.f7244e;
            eVar.getClass();
        }
        boolean zG = eVar.g("width");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7262i;
        f fVar = this.f7260g;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = eVar.e("width");
            propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), fVar.k());
            eVar.h("width", propertyValuesHolderArrE);
        }
        if (eVar.g("height")) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = eVar.e("height");
            propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), fVar.c());
            eVar.h("height", propertyValuesHolderArrE2);
        }
        if (eVar.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = eVar.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
            WeakHashMap weakHashMap = o0.f6329a;
            propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), fVar.h());
            eVar.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (eVar.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = eVar.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
            WeakHashMap weakHashMap2 = o0.f6329a;
            propertyValuesHolder2.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), fVar.d());
            eVar.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (eVar.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = eVar.e("labelOpacity");
            boolean z10 = this.f7261h;
            propertyValuesHolderArrE5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            eVar.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(eVar);
    }

    @Override // n6.a
    public final int c() {
        return this.f7261h ? R$animator.mtrl_extended_fab_change_size_expand_motion_spec : R$animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // n6.a
    public final void e() {
        this.d.f8585a = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7262i;
        extendedFloatingActionButton.D = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        f fVar = this.f7260g;
        layoutParams.width = fVar.l().width;
        layoutParams.height = fVar.l().height;
    }

    @Override // n6.a
    public final void f(Animator animator) {
        n0 n0Var = this.d;
        Animator animator2 = (Animator) n0Var.f8585a;
        if (animator2 != null) {
            animator2.cancel();
        }
        n0Var.f8585a = animator;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7262i;
        extendedFloatingActionButton.C = this.f7261h;
        extendedFloatingActionButton.D = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // n6.a
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7262i;
        extendedFloatingActionButton.C = this.f7261h;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        f fVar = this.f7260g;
        layoutParams.width = fVar.l().width;
        layoutParams.height = fVar.l().height;
        int iH = fVar.h();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int iD = fVar.d();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = o0.f6329a;
        extendedFloatingActionButton.setPaddingRelative(iH, paddingTop, iD, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // n6.a
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7262i;
        return this.f7261h == extendedFloatingActionButton.C || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
