package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final SparseIntArray f1192o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1195c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1200i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1204n;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1192o = sparseIntArray;
        sparseIntArray.append(R$styleable.Transform_android_rotation, 1);
        sparseIntArray.append(R$styleable.Transform_android_rotationX, 2);
        sparseIntArray.append(R$styleable.Transform_android_rotationY, 3);
        sparseIntArray.append(R$styleable.Transform_android_scaleX, 4);
        sparseIntArray.append(R$styleable.Transform_android_scaleY, 5);
        sparseIntArray.append(R$styleable.Transform_android_transformPivotX, 6);
        sparseIntArray.append(R$styleable.Transform_android_transformPivotY, 7);
        sparseIntArray.append(R$styleable.Transform_android_translationX, 8);
        sparseIntArray.append(R$styleable.Transform_android_translationY, 9);
        sparseIntArray.append(R$styleable.Transform_android_translationZ, 10);
        sparseIntArray.append(R$styleable.Transform_android_elevation, 11);
        sparseIntArray.append(R$styleable.Transform_transformPivotTarget, 12);
    }

    public final void a(m mVar) {
        this.f1193a = mVar.f1193a;
        this.f1194b = mVar.f1194b;
        this.f1195c = mVar.f1195c;
        this.d = mVar.d;
        this.f1196e = mVar.f1196e;
        this.f1197f = mVar.f1197f;
        this.f1198g = mVar.f1198g;
        this.f1199h = mVar.f1199h;
        this.f1200i = mVar.f1200i;
        this.j = mVar.j;
        this.f1201k = mVar.f1201k;
        this.f1202l = mVar.f1202l;
        this.f1203m = mVar.f1203m;
        this.f1204n = mVar.f1204n;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
        this.f1193a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            switch (f1192o.get(index)) {
                case 1:
                    this.f1194b = typedArrayObtainStyledAttributes.getFloat(index, this.f1194b);
                    break;
                case 2:
                    this.f1195c = typedArrayObtainStyledAttributes.getFloat(index, this.f1195c);
                    break;
                case 3:
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                    break;
                case 4:
                    this.f1196e = typedArrayObtainStyledAttributes.getFloat(index, this.f1196e);
                    break;
                case 5:
                    this.f1197f = typedArrayObtainStyledAttributes.getFloat(index, this.f1197f);
                    break;
                case 6:
                    this.f1198g = typedArrayObtainStyledAttributes.getDimension(index, this.f1198g);
                    break;
                case 7:
                    this.f1199h = typedArrayObtainStyledAttributes.getDimension(index, this.f1199h);
                    break;
                case 8:
                    this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                    break;
                case 9:
                    this.f1201k = typedArrayObtainStyledAttributes.getDimension(index, this.f1201k);
                    break;
                case 10:
                    this.f1202l = typedArrayObtainStyledAttributes.getDimension(index, this.f1202l);
                    break;
                case 11:
                    this.f1203m = true;
                    this.f1204n = typedArrayObtainStyledAttributes.getDimension(index, this.f1204n);
                    break;
                case 12:
                    this.f1200i = n.l(typedArrayObtainStyledAttributes, index, this.f1200i);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
