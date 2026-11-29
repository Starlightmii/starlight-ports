package t;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import androidx.constraintlayout.widget.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9308c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9313i;
    public final a0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b0 f9315l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f9316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f9318o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9319p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9320q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f9321r;

    public z(a0 a0Var, z zVar) {
        this.f9306a = -1;
        this.f9307b = false;
        this.f9308c = -1;
        this.d = -1;
        this.f9309e = 0;
        this.f9310f = null;
        this.f9311g = -1;
        this.f9312h = 400;
        this.f9313i = 0.0f;
        this.f9314k = new ArrayList();
        this.f9315l = null;
        this.f9316m = new ArrayList();
        this.f9317n = 0;
        this.f9318o = false;
        this.f9319p = -1;
        this.f9320q = 0;
        this.f9321r = 0;
        this.j = a0Var;
        this.f9312h = a0Var.j;
        if (zVar != null) {
            this.f9319p = zVar.f9319p;
            this.f9309e = zVar.f9309e;
            this.f9310f = zVar.f9310f;
            this.f9311g = zVar.f9311g;
            this.f9312h = zVar.f9312h;
            this.f9314k = zVar.f9314k;
            this.f9313i = zVar.f9313i;
            this.f9320q = zVar.f9320q;
        }
    }

    public z(a0 a0Var, int i7, int i10) {
        this.f9306a = -1;
        this.f9307b = false;
        this.f9308c = -1;
        this.d = -1;
        this.f9309e = 0;
        this.f9310f = null;
        this.f9311g = -1;
        this.f9312h = 400;
        this.f9313i = 0.0f;
        this.f9314k = new ArrayList();
        this.f9315l = null;
        this.f9316m = new ArrayList();
        this.f9317n = 0;
        this.f9318o = false;
        this.f9319p = -1;
        this.f9320q = 0;
        this.f9321r = 0;
        this.f9306a = -1;
        this.j = a0Var;
        this.d = i7;
        this.f9308c = i10;
        this.f9312h = a0Var.j;
        this.f9320q = a0Var.f9121k;
    }

    public z(a0 a0Var, Context context, XmlResourceParser xmlResourceParser) {
        this.f9306a = -1;
        this.f9307b = false;
        this.f9308c = -1;
        this.d = -1;
        this.f9309e = 0;
        this.f9310f = null;
        this.f9311g = -1;
        this.f9312h = 400;
        this.f9313i = 0.0f;
        this.f9314k = new ArrayList();
        this.f9315l = null;
        this.f9316m = new ArrayList();
        this.f9317n = 0;
        this.f9318o = false;
        this.f9319p = -1;
        this.f9320q = 0;
        this.f9321r = 0;
        this.f9312h = a0Var.j;
        this.f9320q = a0Var.f9121k;
        this.j = a0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Transition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            int i10 = R$styleable.Transition_constraintSetEnd;
            SparseArray sparseArray = a0Var.f9118g;
            if (index == i10) {
                this.f9308c = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f9308c);
                if ("layout".equals(resourceTypeName)) {
                    androidx.constraintlayout.widget.n nVar = new androidx.constraintlayout.widget.n();
                    nVar.j(context, this.f9308c);
                    sparseArray.append(this.f9308c, nVar);
                } else if ("xml".equals(resourceTypeName)) {
                    this.f9308c = a0Var.j(context, this.f9308c);
                }
            } else if (index == R$styleable.Transition_constraintSetStart) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
                String resourceTypeName2 = context.getResources().getResourceTypeName(this.d);
                if ("layout".equals(resourceTypeName2)) {
                    androidx.constraintlayout.widget.n nVar2 = new androidx.constraintlayout.widget.n();
                    nVar2.j(context, this.d);
                    sparseArray.append(this.d, nVar2);
                } else if ("xml".equals(resourceTypeName2)) {
                    this.d = a0Var.j(context, this.d);
                }
            } else if (index == R$styleable.Transition_motionInterpolator) {
                int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i11 == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f9311g = resourceId;
                    if (resourceId != -1) {
                        this.f9309e = -2;
                    }
                } else if (i11 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f9310f = string;
                    if (string != null) {
                        if (string.indexOf("/") > 0) {
                            this.f9311g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f9309e = -2;
                        } else {
                            this.f9309e = -1;
                        }
                    }
                } else {
                    this.f9309e = typedArrayObtainStyledAttributes.getInteger(index, this.f9309e);
                }
            } else if (index == R$styleable.Transition_duration) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f9312h);
                this.f9312h = i12;
                if (i12 < 8) {
                    this.f9312h = 8;
                }
            } else if (index == R$styleable.Transition_staggered) {
                this.f9313i = typedArrayObtainStyledAttributes.getFloat(index, this.f9313i);
            } else if (index == R$styleable.Transition_autoTransition) {
                this.f9317n = typedArrayObtainStyledAttributes.getInteger(index, this.f9317n);
            } else if (index == R$styleable.Transition_android_id) {
                this.f9306a = typedArrayObtainStyledAttributes.getResourceId(index, this.f9306a);
            } else if (index == R$styleable.Transition_transitionDisable) {
                this.f9318o = typedArrayObtainStyledAttributes.getBoolean(index, this.f9318o);
            } else if (index == R$styleable.Transition_pathMotionArc) {
                this.f9319p = typedArrayObtainStyledAttributes.getInteger(index, -1);
            } else if (index == R$styleable.Transition_layoutDuringTransition) {
                this.f9320q = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.Transition_transitionFlags) {
                this.f9321r = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.d == -1) {
            this.f9307b = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
