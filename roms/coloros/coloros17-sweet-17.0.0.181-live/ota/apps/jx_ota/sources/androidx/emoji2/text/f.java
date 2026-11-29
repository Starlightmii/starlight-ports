package androidx.emoji2.text;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.m0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1554b;
    public final Object c;

    public f(e1 e1Var) {
        this.f1553a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.f1554b = e1Var;
    }

    public static f a(e1 e1Var, int i9) {
        if (i9 == 0) {
            return new m0(e1Var, 0);
        }
        if (i9 == 1) {
            return new m0(e1Var, 1);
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

    public int m() {
        if (Integer.MIN_VALUE == this.f1553a) {
            return 0;
        }
        return l() - this.f1553a;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i9);

    public f(i iVar) {
        this.f1553a = 0;
        this.c = new c();
        this.f1554b = iVar;
    }
}
