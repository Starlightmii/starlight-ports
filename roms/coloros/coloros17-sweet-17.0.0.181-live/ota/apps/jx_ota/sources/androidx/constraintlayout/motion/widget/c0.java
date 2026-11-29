package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f974b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p0 f982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f983m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f984n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f985o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f986p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f987q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f988r;

    public c0(d0 d0Var, c0 c0Var) {
        this.f973a = -1;
        this.f974b = false;
        this.c = -1;
        this.d = -1;
        this.f975e = 0;
        this.f976f = null;
        this.f977g = -1;
        this.f978h = 400;
        this.f979i = 0.0f;
        this.f981k = new ArrayList();
        this.f982l = null;
        this.f983m = new ArrayList();
        this.f984n = 0;
        this.f985o = false;
        this.f986p = -1;
        this.f987q = 0;
        this.f988r = 0;
        this.f980j = d0Var;
        if (c0Var != null) {
            this.f986p = c0Var.f986p;
            this.f975e = c0Var.f975e;
            this.f976f = c0Var.f976f;
            this.f977g = c0Var.f977g;
            this.f978h = c0Var.f978h;
            this.f981k = c0Var.f981k;
            this.f979i = c0Var.f979i;
            this.f987q = c0Var.f987q;
        }
    }

    public c0(d0 d0Var, Context context, XmlResourceParser xmlResourceParser) {
        this.f973a = -1;
        this.f974b = false;
        this.c = -1;
        this.d = -1;
        this.f975e = 0;
        this.f976f = null;
        this.f977g = -1;
        this.f978h = 400;
        this.f979i = 0.0f;
        this.f981k = new ArrayList();
        this.f982l = null;
        this.f983m = new ArrayList();
        this.f984n = 0;
        this.f985o = false;
        this.f986p = -1;
        this.f987q = 0;
        this.f988r = 0;
        this.f978h = d0Var.f997j;
        this.f987q = d0Var.f998k;
        this.f980j = d0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Transition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            int i10 = R$styleable.Transition_constraintSetEnd;
            SparseArray sparseArray = d0Var.f994g;
            if (index == i10) {
                this.c = typedArrayObtainStyledAttributes.getResourceId(index, this.c);
                if ("layout".equals(context.getResources().getResourceTypeName(this.c))) {
                    androidx.constraintlayout.widget.o oVar = new androidx.constraintlayout.widget.o();
                    oVar.i(this.c, context);
                    sparseArray.append(this.c, oVar);
                }
            } else if (index == R$styleable.Transition_constraintSetStart) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
                if ("layout".equals(context.getResources().getResourceTypeName(this.d))) {
                    androidx.constraintlayout.widget.o oVar2 = new androidx.constraintlayout.widget.o();
                    oVar2.i(this.d, context);
                    sparseArray.append(this.d, oVar2);
                }
            } else if (index == R$styleable.Transition_motionInterpolator) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f977g = resourceId;
                    if (resourceId != -1) {
                        this.f975e = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f976f = string;
                    if (string.indexOf("/") > 0) {
                        this.f977g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f975e = -2;
                    } else {
                        this.f975e = -1;
                    }
                } else {
                    this.f975e = typedArrayObtainStyledAttributes.getInteger(index, this.f975e);
                }
            } else if (index == R$styleable.Transition_duration) {
                this.f978h = typedArrayObtainStyledAttributes.getInt(index, this.f978h);
            } else if (index == R$styleable.Transition_staggered) {
                this.f979i = typedArrayObtainStyledAttributes.getFloat(index, this.f979i);
            } else if (index == R$styleable.Transition_autoTransition) {
                this.f984n = typedArrayObtainStyledAttributes.getInteger(index, this.f984n);
            } else if (index == R$styleable.Transition_android_id) {
                this.f973a = typedArrayObtainStyledAttributes.getResourceId(index, this.f973a);
            } else if (index == R$styleable.Transition_transitionDisable) {
                this.f985o = typedArrayObtainStyledAttributes.getBoolean(index, this.f985o);
            } else if (index == R$styleable.Transition_pathMotionArc) {
                this.f986p = typedArrayObtainStyledAttributes.getInteger(index, -1);
            } else if (index == R$styleable.Transition_layoutDuringTransition) {
                this.f987q = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.Transition_transitionFlags) {
                this.f988r = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.d == -1) {
            this.f974b = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
