package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.c;
import p.e;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f935i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ConstraintLayout f937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f939n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f945t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f946u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View[] f947v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f951z;

    public Layer(Context context) {
        super(context);
        this.f935i = Float.NaN;
        this.j = Float.NaN;
        this.f936k = Float.NaN;
        this.f938m = 1.0f;
        this.f939n = 1.0f;
        this.f940o = Float.NaN;
        this.f941p = Float.NaN;
        this.f942q = Float.NaN;
        this.f943r = Float.NaN;
        this.f944s = Float.NaN;
        this.f945t = Float.NaN;
        this.f946u = true;
        this.f947v = null;
        this.f948w = 0.0f;
        this.f949x = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(ConstraintLayout constraintLayout) {
        f(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(AttributeSet attributeSet) {
        super.k(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.f950y = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.f951z = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void n() {
        s();
        this.f940o = Float.NaN;
        this.f941p = Float.NaN;
        e constraintWidget = ((c) getLayoutParams()).getConstraintWidget();
        constraintWidget.P(0);
        constraintWidget.M(0);
        r();
        layout(((int) this.f944s) - getPaddingLeft(), ((int) this.f945t) - getPaddingTop(), getPaddingRight() + ((int) this.f942q), getPaddingBottom() + ((int) this.f943r));
        t();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void o(ConstraintLayout constraintLayout) {
        this.f937l = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f936k = rotation;
        } else {
            if (Float.isNaN(this.f936k)) {
                return;
            }
            this.f936k = rotation;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f937l = (ConstraintLayout) getParent();
        if (this.f950y || this.f951z) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i7 = 0; i7 < this.f1077b; i7++) {
                View viewById = this.f937l.getViewById(this.f1076a[i7]);
                if (viewById != null) {
                    if (this.f950y) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f951z && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    public final void r() {
        if (this.f937l == null) {
            return;
        }
        if (this.f946u || Float.isNaN(this.f940o) || Float.isNaN(this.f941p)) {
            if (!Float.isNaN(this.f935i) && !Float.isNaN(this.j)) {
                this.f941p = this.j;
                this.f940o = this.f935i;
                return;
            }
            View[] viewArrJ = j(this.f937l);
            int left = viewArrJ[0].getLeft();
            int top = viewArrJ[0].getTop();
            int right = viewArrJ[0].getRight();
            int bottom = viewArrJ[0].getBottom();
            for (int i7 = 0; i7 < this.f1077b; i7++) {
                View view = viewArrJ[i7];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f942q = right;
            this.f943r = bottom;
            this.f944s = left;
            this.f945t = top;
            if (Float.isNaN(this.f935i)) {
                this.f940o = (left + right) / 2;
            } else {
                this.f940o = this.f935i;
            }
            if (Float.isNaN(this.j)) {
                this.f941p = (top + bottom) / 2;
            } else {
                this.f941p = this.j;
            }
        }
    }

    public final void s() {
        int i7;
        if (this.f937l == null || (i7 = this.f1077b) == 0) {
            return;
        }
        View[] viewArr = this.f947v;
        if (viewArr == null || viewArr.length != i7) {
            this.f947v = new View[i7];
        }
        for (int i10 = 0; i10 < this.f1077b; i10++) {
            this.f947v[i10] = this.f937l.getViewById(this.f1076a[i10]);
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        e();
    }

    @Override // android.view.View
    public void setPivotX(float f2) {
        this.f935i = f2;
        t();
    }

    @Override // android.view.View
    public void setPivotY(float f2) {
        this.j = f2;
        t();
    }

    @Override // android.view.View
    public void setRotation(float f2) {
        this.f936k = f2;
        t();
    }

    @Override // android.view.View
    public void setScaleX(float f2) {
        this.f938m = f2;
        t();
    }

    @Override // android.view.View
    public void setScaleY(float f2) {
        this.f939n = f2;
        t();
    }

    @Override // android.view.View
    public void setTranslationX(float f2) {
        this.f948w = f2;
        t();
    }

    @Override // android.view.View
    public void setTranslationY(float f2) {
        this.f949x = f2;
        t();
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        e();
    }

    public final void t() {
        if (this.f937l == null) {
            return;
        }
        if (this.f947v == null) {
            s();
        }
        r();
        double radians = Float.isNaN(this.f936k) ? 0.0d : Math.toRadians(this.f936k);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f2 = this.f938m;
        float f10 = f2 * fCos;
        float f11 = this.f939n;
        float f12 = (-f11) * fSin;
        float f13 = f2 * fSin;
        float f14 = f11 * fCos;
        for (int i7 = 0; i7 < this.f1077b; i7++) {
            View view = this.f947v[i7];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f15 = right - this.f940o;
            float f16 = bottom - this.f941p;
            float f17 = (((f12 * f16) + (f10 * f15)) - f15) + this.f948w;
            float f18 = (((f14 * f16) + (f15 * f13)) - f16) + this.f949x;
            view.setTranslationX(f17);
            view.setTranslationY(f18);
            view.setScaleY(this.f939n);
            view.setScaleX(this.f938m);
            if (!Float.isNaN(this.f936k)) {
                view.setRotation(this.f936k);
            }
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f935i = Float.NaN;
        this.j = Float.NaN;
        this.f936k = Float.NaN;
        this.f938m = 1.0f;
        this.f939n = 1.0f;
        this.f940o = Float.NaN;
        this.f941p = Float.NaN;
        this.f942q = Float.NaN;
        this.f943r = Float.NaN;
        this.f944s = Float.NaN;
        this.f945t = Float.NaN;
        this.f946u = true;
        this.f947v = null;
        this.f948w = 0.0f;
        this.f949x = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f935i = Float.NaN;
        this.j = Float.NaN;
        this.f936k = Float.NaN;
        this.f938m = 1.0f;
        this.f939n = 1.0f;
        this.f940o = Float.NaN;
        this.f941p = Float.NaN;
        this.f942q = Float.NaN;
        this.f943r = Float.NaN;
        this.f944s = Float.NaN;
        this.f945t = Float.NaN;
        this.f946u = true;
        this.f947v = null;
        this.f948w = 0.0f;
        this.f949x = 0.0f;
    }
}
