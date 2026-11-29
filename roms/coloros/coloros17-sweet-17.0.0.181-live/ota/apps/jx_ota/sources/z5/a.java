package z5;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f13718b;
    public final ArrayList c = new ArrayList();
    public final androidx.core.view.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n5.e f13719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n5.e f13720f;

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, androidx.core.view.h hVar) {
        this.f13718b = extendedFloatingActionButton;
        this.f13717a = extendedFloatingActionButton.getContext();
        this.d = hVar;
    }

    public AnimatorSet a() {
        n5.e eVar = this.f13720f;
        if (eVar == null) {
            if (this.f13719e == null) {
                this.f13719e = n5.e.b(c(), this.f13717a);
            }
            eVar = this.f13719e;
            eVar.getClass();
        }
        return b(eVar);
    }

    public final AnimatorSet b(n5.e eVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = eVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f13718b;
        if (zG) {
            arrayList.add(eVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (eVar.g("scale")) {
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(eVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (eVar.g(Fields.WIDTH_FIELD)) {
            arrayList.add(eVar.d(Fields.WIDTH_FIELD, extendedFloatingActionButton, ExtendedFloatingActionButton.N));
        }
        if (eVar.g(Fields.HEIGHT_FIELD)) {
            arrayList.add(eVar.d(Fields.HEIGHT_FIELD, extendedFloatingActionButton, ExtendedFloatingActionButton.O));
        }
        if (eVar.g("paddingStart")) {
            arrayList.add(eVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.P));
        }
        if (eVar.g("paddingEnd")) {
            arrayList.add(eVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.Q));
        }
        if (eVar.g("labelOpacity")) {
            arrayList.add(eVar.d("labelOpacity", extendedFloatingActionButton, new androidx.transition.b(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        a.a.G(animatorSet, arrayList);
        return animatorSet;
    }

    public abstract int c();

    public void d() {
        this.d.f1387a = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
