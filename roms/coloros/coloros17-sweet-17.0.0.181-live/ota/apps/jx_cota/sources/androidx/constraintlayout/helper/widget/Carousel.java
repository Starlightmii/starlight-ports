package androidx.constraintlayout.helper.widget;

import a8.m;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;
import java.util.ArrayList;
import r.a;
import t.b0;
import t.z;

/* JADX INFO: loaded from: classes.dex */
public class Carousel extends MotionHelper {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MotionLayout f911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f913q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f914r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f915s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f916t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f917u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f918v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f919w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f920x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f921y;

    public Carousel(Context context) {
        super(context);
        this.f909m = new ArrayList();
        this.f910n = 0;
        this.f912p = -1;
        this.f913q = false;
        this.f914r = -1;
        this.f915s = -1;
        this.f916t = -1;
        this.f917u = -1;
        this.f918v = 0.9f;
        this.f919w = 4;
        this.f920x = 1;
        this.f921y = 2.0f;
        new m(14, this);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, t.v
    public final void a(int i7) {
        int i10 = this.f910n;
        if (i7 == this.f917u) {
            this.f910n = i10 + 1;
        } else if (i7 == this.f916t) {
            this.f910n = i10 - 1;
        }
        if (!this.f913q) {
            throw null;
        }
        throw null;
    }

    public int getCount() {
        return 0;
    }

    public int getCurrentIndex() {
        return this.f910n;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public final void onAttachedToWindow() {
        b0 b0Var;
        b0 b0Var2;
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i7 = 0; i7 < this.f1077b; i7++) {
                this.f909m.add(motionLayout.getViewById(this.f1076a[i7]));
            }
            this.f911o = motionLayout;
            if (this.f920x == 2) {
                z zVarT = motionLayout.t(this.f915s);
                if (zVarT != null && (b0Var2 = zVarT.f9315l) != null) {
                    b0Var2.f9132c = 5;
                }
                z zVarT2 = this.f911o.t(this.f914r);
                if (zVarT2 == null || (b0Var = zVarT2.f9315l) == null) {
                    return;
                }
                b0Var.f9132c = 5;
            }
        }
    }

    public final void s(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Carousel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index == R$styleable.Carousel_carousel_firstView) {
                    this.f912p = typedArrayObtainStyledAttributes.getResourceId(index, this.f912p);
                } else if (index == R$styleable.Carousel_carousel_backwardTransition) {
                    this.f914r = typedArrayObtainStyledAttributes.getResourceId(index, this.f914r);
                } else if (index == R$styleable.Carousel_carousel_forwardTransition) {
                    this.f915s = typedArrayObtainStyledAttributes.getResourceId(index, this.f915s);
                } else if (index == R$styleable.Carousel_carousel_emptyViewsBehavior) {
                    this.f919w = typedArrayObtainStyledAttributes.getInt(index, this.f919w);
                } else if (index == R$styleable.Carousel_carousel_previousState) {
                    this.f916t = typedArrayObtainStyledAttributes.getResourceId(index, this.f916t);
                } else if (index == R$styleable.Carousel_carousel_nextState) {
                    this.f917u = typedArrayObtainStyledAttributes.getResourceId(index, this.f917u);
                } else if (index == R$styleable.Carousel_carousel_touchUp_dampeningFactor) {
                    this.f918v = typedArrayObtainStyledAttributes.getFloat(index, this.f918v);
                } else if (index == R$styleable.Carousel_carousel_touchUpMode) {
                    this.f920x = typedArrayObtainStyledAttributes.getInt(index, this.f920x);
                } else if (index == R$styleable.Carousel_carousel_touchUp_velocityThreshold) {
                    this.f921y = typedArrayObtainStyledAttributes.getFloat(index, this.f921y);
                } else if (index == R$styleable.Carousel_carousel_infinite) {
                    this.f913q = typedArrayObtainStyledAttributes.getBoolean(index, this.f913q);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setAdapter(a aVar) {
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f909m = new ArrayList();
        this.f910n = 0;
        this.f912p = -1;
        this.f913q = false;
        this.f914r = -1;
        this.f915s = -1;
        this.f916t = -1;
        this.f917u = -1;
        this.f918v = 0.9f;
        this.f919w = 4;
        this.f920x = 1;
        this.f921y = 2.0f;
        new m(14, this);
        s(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f909m = new ArrayList();
        this.f910n = 0;
        this.f912p = -1;
        this.f913q = false;
        this.f914r = -1;
        this.f915s = -1;
        this.f916t = -1;
        this.f917u = -1;
        this.f918v = 0.9f;
        this.f919w = 4;
        this.f920x = 1;
        this.f921y = 2.0f;
        new m(14, this);
        s(context, attributeSet);
    }
}
