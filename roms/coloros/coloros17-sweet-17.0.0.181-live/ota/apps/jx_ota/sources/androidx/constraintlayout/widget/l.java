package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SparseIntArray f1288h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1290b;
    public String c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1293g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1288h = sparseIntArray;
        sparseIntArray.append(R$styleable.Motion_motionPathRotate, 1);
        sparseIntArray.append(R$styleable.Motion_pathMotionArc, 2);
        sparseIntArray.append(R$styleable.Motion_transitionEasing, 3);
        sparseIntArray.append(R$styleable.Motion_drawPath, 4);
        sparseIntArray.append(R$styleable.Motion_animate_relativeTo, 5);
        sparseIntArray.append(R$styleable.Motion_motionStagger, 6);
    }

    public final void a(l lVar) {
        this.f1289a = lVar.f1289a;
        this.f1290b = lVar.f1290b;
        this.c = lVar.c;
        this.d = lVar.d;
        this.f1291e = lVar.f1291e;
        this.f1293g = lVar.f1293g;
        this.f1292f = lVar.f1292f;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Motion);
        this.f1289a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            switch (f1288h.get(index)) {
                case 1:
                    this.f1293g = typedArrayObtainStyledAttributes.getFloat(index, this.f1293g);
                    break;
                case 2:
                    this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.c = l.e.c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f1291e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f1290b = o.k(typedArrayObtainStyledAttributes, index, this.f1290b);
                    break;
                case 6:
                    this.f1292f = typedArrayObtainStyledAttributes.getFloat(index, this.f1292f);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
