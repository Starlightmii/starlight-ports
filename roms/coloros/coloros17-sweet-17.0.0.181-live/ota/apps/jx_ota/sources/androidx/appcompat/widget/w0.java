package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends t.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b1 f887h;

    public w0(b1 b1Var, int i9, int i10, WeakReference weakReference) {
        this.f887h = b1Var;
        this.f884e = i9;
        this.f885f = i10;
        this.f886g = weakReference;
    }

    @Override // t.a
    public final void e(int i9) {
    }

    @Override // t.a
    public final void f(Typeface typeface) {
        int i9 = this.f884e;
        if (i9 != -1) {
            typeface = a1.a(typeface, i9, (this.f885f & 2) != 0);
        }
        b1 b1Var = this.f887h;
        if (b1Var.f712m) {
            b1Var.f711l = typeface;
            TextView textView = (TextView) this.f886g.get();
            if (textView != null) {
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                if (androidx.core.view.h0.b(textView)) {
                    textView.post(new androidx.view.f(textView, typeface, b1Var.f709j));
                } else {
                    textView.setTypeface(typeface, b1Var.f709j);
                }
            }
        }
    }
}
