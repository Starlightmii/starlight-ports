package n6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import r8.n0;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f7242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7243c = new ArrayList();
    public final n0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c6.e f7244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c6.e f7245f;

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, n0 n0Var) {
        this.f7242b = extendedFloatingActionButton;
        this.f7241a = extendedFloatingActionButton.getContext();
        this.d = n0Var;
    }

    public AnimatorSet a() {
        c6.e eVar = this.f7245f;
        if (eVar == null) {
            if (this.f7244e == null) {
                this.f7244e = c6.e.b(this.f7241a, c());
            }
            eVar = this.f7244e;
            eVar.getClass();
        }
        return b(eVar);
    }

    public final AnimatorSet b(c6.e eVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = eVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f7242b;
        if (zG) {
            arrayList.add(eVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (eVar.g("scale")) {
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (eVar.g("width")) {
            arrayList.add(eVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.H));
        }
        if (eVar.g("height")) {
            arrayList.add(eVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.I));
        }
        if (eVar.g("paddingStart")) {
            arrayList.add(eVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.J));
        }
        if (eVar.g("paddingEnd")) {
            arrayList.add(eVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.K));
        }
        if (eVar.g("labelOpacity")) {
            arrayList.add(eVar.d("labelOpacity", extendedFloatingActionButton, new androidx.transition.b(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        b0.w(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract int c();

    public void d() {
        this.d.f8585a = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
