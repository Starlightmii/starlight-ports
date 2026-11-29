package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1382c;

    public f(a1 a1Var) {
        this.f1380a = Integer.MIN_VALUE;
        this.f1382c = new Rect();
        this.f1381b = a1Var;
    }

    public static f a(a1 a1Var, int i7) {
        if (i7 == 0) {
            return new i0(a1Var, 0);
        }
        if (i7 == 1) {
            return new i0(a1Var, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i7);

    public f(h hVar) {
        this.f1380a = 0;
        this.f1382c = new c();
        this.f1381b = hVar;
    }
}
