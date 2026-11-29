package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class b1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s1 f1860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f1861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1862c;
    public boolean d;

    public b1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1861b = new Rect();
        this.f1862c = true;
        this.d = false;
    }

    public b1(int i7, int i10) {
        super(i7, i10);
        this.f1861b = new Rect();
        this.f1862c = true;
        this.d = false;
    }

    public b1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f1861b = new Rect();
        this.f1862c = true;
        this.d = false;
    }

    public b1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f1861b = new Rect();
        this.f1862c = true;
        this.d = false;
    }

    public b1(b1 b1Var) {
        super((ViewGroup.LayoutParams) b1Var);
        this.f1861b = new Rect();
        this.f1862c = true;
        this.d = false;
    }
}
