package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.e;
import n.f;

/* JADX INFO: loaded from: classes.dex */
public class Layer extends ConstraintHelper {
    public View[] A;
    public float B;
    public float C;
    public boolean D;
    public boolean E;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f924j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ConstraintLayout f925p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f926r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f927s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f928t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f929u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f930v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f931w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f932y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f933z;

    public Layer(Context context) {
        super(context);
        this.f922h = Float.NaN;
        this.f923i = Float.NaN;
        this.f924j = Float.NaN;
        this.f926r = 1.0f;
        this.f927s = 1.0f;
        this.f928t = Float.NaN;
        this.f929u = Float.NaN;
        this.f930v = Float.NaN;
        this.f931w = Float.NaN;
        this.x = Float.NaN;
        this.f932y = Float.NaN;
        this.f933z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == R$styleable.ConstraintLayout_Layout_android_visibility) {
                    this.D = true;
                } else if (index == R$styleable.ConstraintLayout_Layout_android_elevation) {
                    this.E = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void j() {
        n();
        this.f928t = Float.NaN;
        this.f929u = Float.NaN;
        f constraintWidget = ((e) getLayoutParams()).getConstraintWidget();
        constraintWidget.z(0);
        constraintWidget.w(0);
        m();
        layout(((int) this.x) - getPaddingLeft(), ((int) this.f932y) - getPaddingTop(), getPaddingRight() + ((int) this.f930v), getPaddingBottom() + ((int) this.f931w));
        if (Float.isNaN(this.f924j)) {
            return;
        }
        o();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public final void k(ConstraintLayout constraintLayout) {
        this.f925p = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f924j = rotation;
        } else {
            if (Float.isNaN(this.f924j)) {
                return;
            }
            this.f924j = rotation;
        }
    }

    public final void m() {
        if (this.f925p == null) {
            return;
        }
        if (this.f933z || Float.isNaN(this.f928t) || Float.isNaN(this.f929u)) {
            if (!Float.isNaN(this.f922h) && !Float.isNaN(this.f923i)) {
                this.f929u = this.f923i;
                this.f928t = this.f922h;
                return;
            }
            View[] viewArrF = f(this.f925p);
            int left = viewArrF[0].getLeft();
            int top = viewArrF[0].getTop();
            int right = viewArrF[0].getRight();
            int bottom = viewArrF[0].getBottom();
            for (int i9 = 0; i9 < this.f1220b; i9++) {
                View view = viewArrF[i9];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f930v = right;
            this.f931w = bottom;
            this.x = left;
            this.f932y = top;
            if (Float.isNaN(this.f922h)) {
                this.f928t = (left + right) / 2;
            } else {
                this.f928t = this.f922h;
            }
            if (Float.isNaN(this.f923i)) {
                this.f929u = (top + bottom) / 2;
            } else {
                this.f929u = this.f923i;
            }
        }
    }

    public final void n() {
        int i9;
        if (this.f925p == null || (i9 = this.f1220b) == 0) {
            return;
        }
        View[] viewArr = this.A;
        if (viewArr == null || viewArr.length != i9) {
            this.A = new View[i9];
        }
        for (int i10 = 0; i10 < this.f1220b; i10++) {
            this.A[i10] = this.f925p.getViewById(this.f1219a[i10]);
        }
    }

    public final void o() {
        if (this.f925p == null) {
            return;
        }
        if (this.A == null) {
            n();
        }
        m();
        double radians = Math.toRadians(this.f924j);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f3 = this.f926r;
        float f10 = f3 * fCos;
        float f11 = this.f927s;
        float f12 = (-f11) * fSin;
        float f13 = f3 * fSin;
        float f14 = f11 * fCos;
        for (int i9 = 0; i9 < this.f1220b; i9++) {
            View view = this.A[i9];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f15 = right - this.f928t;
            float f16 = bottom - this.f929u;
            float f17 = (((f12 * f16) + (f10 * f15)) - f15) + this.B;
            float f18 = (((f14 * f16) + (f15 * f13)) - f16) + this.C;
            view.setTranslationX(f17);
            view.setTranslationY(f18);
            view.setScaleY(this.f927s);
            view.setScaleX(this.f926r);
            view.setRotation(this.f924j);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f925p = (ConstraintLayout) getParent();
        if (this.D || this.E) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i9 = 0; i9 < this.f1220b; i9++) {
                View viewById = this.f925p.getViewById(this.f1219a[i9]);
                if (viewById != null) {
                    if (this.D) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.E && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        c();
    }

    @Override // android.view.View
    public void setPivotX(float f3) {
        this.f922h = f3;
        o();
    }

    @Override // android.view.View
    public void setPivotY(float f3) {
        this.f923i = f3;
        o();
    }

    @Override // android.view.View
    public void setRotation(float f3) {
        this.f924j = f3;
        o();
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        this.f926r = f3;
        o();
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        this.f927s = f3;
        o();
    }

    @Override // android.view.View
    public void setTranslationX(float f3) {
        this.B = f3;
        o();
    }

    @Override // android.view.View
    public void setTranslationY(float f3) {
        this.C = f3;
        o();
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        c();
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f922h = Float.NaN;
        this.f923i = Float.NaN;
        this.f924j = Float.NaN;
        this.f926r = 1.0f;
        this.f927s = 1.0f;
        this.f928t = Float.NaN;
        this.f929u = Float.NaN;
        this.f930v = Float.NaN;
        this.f931w = Float.NaN;
        this.x = Float.NaN;
        this.f932y = Float.NaN;
        this.f933z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f922h = Float.NaN;
        this.f923i = Float.NaN;
        this.f924j = Float.NaN;
        this.f926r = 1.0f;
        this.f927s = 1.0f;
        this.f928t = Float.NaN;
        this.f929u = Float.NaN;
        this.f930v = Float.NaN;
        this.f931w = Float.NaN;
        this.x = Float.NaN;
        this.f932y = Float.NaN;
        this.f933z = true;
        this.A = null;
        this.B = 0.0f;
        this.C = 0.0f;
    }
}
