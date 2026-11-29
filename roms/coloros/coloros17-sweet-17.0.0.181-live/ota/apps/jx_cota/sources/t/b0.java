package t;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public static final float[][] E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    public static final float[][] F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    public final float A;
    public final float B;
    public final int C;
    public final int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9132c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9137i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9140m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float[] f9141n = new float[2];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int[] f9142o = new int[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9143p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f9144q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final MotionLayout f9145r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f9146s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f9147t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f9148u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f9149v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9150w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f9151x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f9152y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f9153z;

    public b0(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f9130a = 0;
        this.f9131b = 0;
        this.f9132c = 0;
        this.d = -1;
        this.f9133e = -1;
        this.f9134f = -1;
        this.f9135g = 0.5f;
        this.f9136h = 0.5f;
        this.f9137i = -1;
        this.j = false;
        this.f9138k = 0.0f;
        this.f9139l = 1.0f;
        this.f9146s = 4.0f;
        this.f9147t = 1.2f;
        this.f9148u = true;
        this.f9149v = 1.0f;
        this.f9150w = 0;
        this.f9151x = 10.0f;
        this.f9152y = 10.0f;
        this.f9153z = 1.0f;
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.C = 0;
        this.D = 0;
        this.f9145r = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.OnSwipe);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.OnSwipe_touchAnchorId) {
                this.d = typedArrayObtainStyledAttributes.getResourceId(index, this.d);
            } else if (index == R$styleable.OnSwipe_touchAnchorSide) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f9130a);
                this.f9130a = i10;
                float[] fArr = E[i10];
                this.f9136h = fArr[0];
                this.f9135g = fArr[1];
            } else if (index == R$styleable.OnSwipe_dragDirection) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f9131b);
                this.f9131b = i11;
                if (i11 < 6) {
                    float[] fArr2 = F[i11];
                    this.f9138k = fArr2[0];
                    this.f9139l = fArr2[1];
                } else {
                    this.f9139l = Float.NaN;
                    this.f9138k = Float.NaN;
                    this.j = true;
                }
            } else if (index == R$styleable.OnSwipe_maxVelocity) {
                this.f9146s = typedArrayObtainStyledAttributes.getFloat(index, this.f9146s);
            } else if (index == R$styleable.OnSwipe_maxAcceleration) {
                this.f9147t = typedArrayObtainStyledAttributes.getFloat(index, this.f9147t);
            } else if (index == R$styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f9148u = typedArrayObtainStyledAttributes.getBoolean(index, this.f9148u);
            } else if (index == R$styleable.OnSwipe_dragScale) {
                this.f9149v = typedArrayObtainStyledAttributes.getFloat(index, this.f9149v);
            } else if (index == R$styleable.OnSwipe_dragThreshold) {
                this.f9151x = typedArrayObtainStyledAttributes.getFloat(index, this.f9151x);
            } else if (index == R$styleable.OnSwipe_touchRegionId) {
                this.f9133e = typedArrayObtainStyledAttributes.getResourceId(index, this.f9133e);
            } else if (index == R$styleable.OnSwipe_onTouchUp) {
                this.f9132c = typedArrayObtainStyledAttributes.getInt(index, this.f9132c);
            } else if (index == R$styleable.OnSwipe_nestedScrollFlags) {
                this.f9150w = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == R$styleable.OnSwipe_limitBoundsTo) {
                this.f9134f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == R$styleable.OnSwipe_rotationCenterId) {
                this.f9137i = typedArrayObtainStyledAttributes.getResourceId(index, this.f9137i);
            } else if (index == R$styleable.OnSwipe_springDamping) {
                this.f9152y = typedArrayObtainStyledAttributes.getFloat(index, this.f9152y);
            } else if (index == R$styleable.OnSwipe_springMass) {
                this.f9153z = typedArrayObtainStyledAttributes.getFloat(index, this.f9153z);
            } else if (index == R$styleable.OnSwipe_springStiffness) {
                this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
            } else if (index == R$styleable.OnSwipe_springStopThreshold) {
                this.B = typedArrayObtainStyledAttributes.getFloat(index, this.B);
            } else if (index == R$styleable.OnSwipe_springBoundary) {
                this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
            } else if (index == R$styleable.OnSwipe_autoCompleteMode) {
                this.D = typedArrayObtainStyledAttributes.getInt(index, this.D);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i7 = this.f9134f;
        if (i7 == -1 || (viewFindViewById = viewGroup.findViewById(i7)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final RectF b(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i7 = this.f9133e;
        if (i7 == -1 || (viewFindViewById = viewGroup.findViewById(i7)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void c(boolean z10) {
        float[][] fArr = E;
        float[][] fArr2 = F;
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
        float[] fArr3 = fArr[this.f9130a];
        this.f9136h = fArr3[0];
        this.f9135g = fArr3[1];
        int i7 = this.f9131b;
        if (i7 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i7];
        this.f9138k = fArr4[0];
        this.f9139l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f9138k)) {
            return "rotation";
        }
        return this.f9138k + " , " + this.f9139l;
    }
}
