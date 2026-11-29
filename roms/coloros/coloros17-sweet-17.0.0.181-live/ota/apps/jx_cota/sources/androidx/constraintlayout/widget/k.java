package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f1176n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1179c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1184i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f1185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1187m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1176n = sparseIntArray;
        sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
        sparseIntArray.append(R$styleable.Motion_pathMotionArc, 2);
        sparseIntArray.append(R$styleable.Motion_transitionEasing, 3);
        sparseIntArray.append(R$styleable.Motion_drawPath, 4);
        sparseIntArray.append(R$styleable.Motion_animateRelativeTo, 5);
        sparseIntArray.append(R$styleable.Motion_animateCircleAngleTo, 6);
        sparseIntArray.append(R$styleable.Motion_motionStagger, 7);
        sparseIntArray.append(R$styleable.Motion_quantizeMotionSteps, 8);
        sparseIntArray.append(R$styleable.Motion_quantizeMotionPhase, 9);
        sparseIntArray.append(R$styleable.Motion_quantizeMotionInterpolator, 10);
    }

    public final void a(k kVar) {
        this.f1177a = kVar.f1177a;
        this.f1178b = kVar.f1178b;
        this.d = kVar.d;
        this.f1180e = kVar.f1180e;
        this.f1181f = kVar.f1181f;
        this.f1183h = kVar.f1183h;
        this.f1182g = kVar.f1182g;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
        this.f1177a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (f1176n.get(index)) {
                case 1:
                    this.f1183h = typedArrayObtainStyledAttributes.getFloat(index, this.f1183h);
                    break;
                case 2:
                    this.f1180e = typedArrayObtainStyledAttributes.getInt(index, this.f1180e);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.d = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.d = o.e.d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f1181f = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f1178b = n.l(typedArrayObtainStyledAttributes, index, this.f1178b);
                    break;
                case 6:
                    this.f1179c = typedArrayObtainStyledAttributes.getInteger(index, this.f1179c);
                    break;
                case 7:
                    this.f1182g = typedArrayObtainStyledAttributes.getFloat(index, this.f1182g);
                    break;
                case 8:
                    this.j = typedArrayObtainStyledAttributes.getInteger(index, this.j);
                    break;
                case 9:
                    this.f1184i = typedArrayObtainStyledAttributes.getFloat(index, this.f1184i);
                    break;
                case 10:
                    int i10 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i10 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f1187m = resourceId;
                        if (resourceId != -1) {
                            this.f1186l = -2;
                        }
                    } else if (i10 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f1185k = string;
                        if (string.indexOf("/") > 0) {
                            this.f1187m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f1186l = -2;
                        } else {
                            this.f1186l = -1;
                        }
                    } else {
                        this.f1186l = typedArrayObtainStyledAttributes.getInteger(index, this.f1187m);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
