package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends z.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a1 f879h;

    public w0(a1 a1Var, int i7, int i10, WeakReference weakReference) {
        this.f879h = a1Var;
        this.f876e = i7;
        this.f877f = i10;
        this.f878g = weakReference;
    }

    @Override // z.a
    public final void e(int i7) {
    }

    @Override // z.a
    public final void f(Typeface typeface) {
        int i7 = this.f876e;
        if (i7 != -1) {
            typeface = z0.a(typeface, i7, (this.f877f & 2) != 0);
        }
        a1 a1Var = this.f879h;
        if (a1Var.f654m) {
            a1Var.f653l = typeface;
            TextView textView = (TextView) this.f878g.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new androidx.activity.f(textView, typeface, a1Var.j));
                } else {
                    textView.setTypeface(typeface, a1Var.j);
                }
            }
        }
    }
}
