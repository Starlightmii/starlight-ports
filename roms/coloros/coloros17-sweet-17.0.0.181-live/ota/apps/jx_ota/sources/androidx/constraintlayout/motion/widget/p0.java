package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final float[][] f1070v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float[][] f1071w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1073b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1080k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f1081l = new float[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MotionLayout f1084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f1085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f1086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f1088s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1089t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f1090u;

    public p0(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f1072a = 0;
        this.f1073b = 0;
        this.c = 0;
        this.d = -1;
        this.f1074e = -1;
        this.f1075f = -1;
        this.f1076g = 0.5f;
        this.f1077h = 0.5f;
        this.f1078i = 0.0f;
        this.f1079j = 1.0f;
        this.f1085p = 4.0f;
        this.f1086q = 1.2f;
        this.f1087r = true;
        this.f1088s = 1.0f;
        this.f1089t = 0;
        this.f1090u = 10.0f;
        this.f1084o = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.OnSwipe);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.OnSwipe_touchAnchorId) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
            } else if (index == R$styleable.OnSwipe_touchAnchorSide) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f1072a);
                this.f1072a = i10;
                float[] fArr = f1070v[i10];
                this.f1077h = fArr[0];
                this.f1076g = fArr[1];
            } else if (index == R$styleable.OnSwipe_dragDirection) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f1073b);
                this.f1073b = i11;
                float[] fArr2 = f1071w[i11];
                this.f1078i = fArr2[0];
                this.f1079j = fArr2[1];
            } else if (index == R$styleable.OnSwipe_maxVelocity) {
                this.f1085p = typedArrayObtainStyledAttributes.getFloat(index, this.f1085p);
            } else if (index == R$styleable.OnSwipe_maxAcceleration) {
                this.f1086q = typedArrayObtainStyledAttributes.getFloat(index, this.f1086q);
            } else if (index == R$styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f1087r = typedArrayObtainStyledAttributes.getBoolean(index, this.f1087r);
            } else if (index == R$styleable.OnSwipe_dragScale) {
                this.f1088s = typedArrayObtainStyledAttributes.getFloat(index, this.f1088s);
            } else if (index == R$styleable.OnSwipe_dragThreshold) {
                this.f1090u = typedArrayObtainStyledAttributes.getFloat(index, this.f1090u);
            } else if (index == R$styleable.OnSwipe_touchRegionId) {
                this.f1074e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1074e);
            } else if (index == R$styleable.OnSwipe_onTouchUp) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            } else if (index == R$styleable.OnSwipe_nestedScrollFlags) {
                this.f1089t = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.OnSwipe_limitBoundsTo) {
                this.f1075f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(MotionLayout motionLayout, RectF rectF) {
        View viewFindViewById;
        int i9 = this.f1074e;
        if (i9 == -1 || (viewFindViewById = motionLayout.findViewById(i9)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void b(boolean z10) {
        float[][] fArr = f1070v;
        float[][] fArr2 = f1071w;
        if (z10) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f1072a];
        this.f1077h = fArr3[0];
        this.f1076g = fArr3[1];
        float[] fArr4 = fArr2[this.f1073b];
        this.f1078i = fArr4[0];
        this.f1079j = fArr4[1];
    }

    public final String toString() {
        return this.f1078i + " , " + this.f1079j;
    }
}
