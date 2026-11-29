package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class f1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w1 f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2096b;
    public boolean c;
    public boolean d;

    public f1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2096b = new Rect();
        this.c = true;
        this.d = false;
    }

    public f1(int i9, int i10) {
        super(i9, i10);
        this.f2096b = new Rect();
        this.c = true;
        this.d = false;
    }

    public f1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2096b = new Rect();
        this.c = true;
        this.d = false;
    }

    public f1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2096b = new Rect();
        this.c = true;
        this.d = false;
    }

    public f1(f1 f1Var) {
        super((ViewGroup.LayoutParams) f1Var);
        this.f2096b = new Rect();
        this.c = true;
        this.d = false;
    }
}
