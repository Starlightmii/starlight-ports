package z5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.google.android.material.R$animator;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f13736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13737h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f13738i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ExtendedFloatingActionButton extendedFloatingActionButton, androidx.core.view.h hVar, g gVar, boolean z10) {
        super(extendedFloatingActionButton, hVar);
        this.f13738i = extendedFloatingActionButton;
        this.f13736g = gVar;
        this.f13737h = z10;
    }

    @Override // z5.a
    public final AnimatorSet a() {
        n5.e eVar = this.f13720f;
        if (eVar == null) {
            if (this.f13719e == null) {
                this.f13719e = n5.e.b(c(), this.f13717a);
            }
            eVar = this.f13719e;
            eVar.getClass();
        }
        boolean zG = eVar.g(Fields.WIDTH_FIELD);
        g gVar = this.f13736g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13738i;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = eVar.e(Fields.WIDTH_FIELD);
            propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), gVar.j());
            eVar.h(Fields.WIDTH_FIELD, propertyValuesHolderArrE);
        }
        if (eVar.g(Fields.HEIGHT_FIELD)) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = eVar.e(Fields.HEIGHT_FIELD);
            propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), gVar.c());
            eVar.h(Fields.HEIGHT_FIELD, propertyValuesHolderArrE2);
        }
        if (eVar.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = eVar.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
            WeakHashMap weakHashMap = t0.f1408a;
            propertyValuesHolder.setFloatValues(f0.f(extendedFloatingActionButton), gVar.g());
            eVar.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (eVar.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = eVar.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
            WeakHashMap weakHashMap2 = t0.f1408a;
            propertyValuesHolder2.setFloatValues(f0.e(extendedFloatingActionButton), gVar.e());
            eVar.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (eVar.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = eVar.e("labelOpacity");
            boolean z10 = this.f13737h;
            propertyValuesHolderArrE5[0].setFloatValues(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            eVar.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(eVar);
    }

    @Override // z5.a
    public final int c() {
        return this.f13737h ? R$animator.mtrl_extended_fab_change_size_expand_motion_spec : R$animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // z5.a
    public final void e() {
        this.d.f1387a = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13738i;
        extendedFloatingActionButton.J = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        g gVar = this.f13736g;
        layoutParams.width = gVar.k().width;
        layoutParams.height = gVar.k().height;
    }

    @Override // z5.a
    public final void f(Animator animator) {
        androidx.core.view.h hVar = this.d;
        Animator animator2 = (Animator) hVar.f1387a;
        if (animator2 != null) {
            animator2.cancel();
        }
        hVar.f1387a = animator;
        boolean z10 = this.f13737h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13738i;
        extendedFloatingActionButton.I = z10;
        extendedFloatingActionButton.J = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // z5.a
    public final void g() {
        boolean z10 = this.f13737h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13738i;
        extendedFloatingActionButton.I = z10;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        g gVar = this.f13736g;
        layoutParams.width = gVar.k().width;
        layoutParams.height = gVar.k().height;
        int iG = gVar.g();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int iE = gVar.e();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        f0.k(extendedFloatingActionButton, iG, paddingTop, iE, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // z5.a
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13738i;
        return this.f13737h == extendedFloatingActionButton.I || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
