package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f1297n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1299b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1308m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1297n = sparseIntArray;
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
    }

    public final void a(n nVar) {
        this.f1298a = nVar.f1298a;
        this.f1299b = nVar.f1299b;
        this.c = nVar.c;
        this.d = nVar.d;
        this.f1300e = nVar.f1300e;
        this.f1301f = nVar.f1301f;
        this.f1302g = nVar.f1302g;
        this.f1303h = nVar.f1303h;
        this.f1304i = nVar.f1304i;
        this.f1305j = nVar.f1305j;
        this.f1306k = nVar.f1306k;
        this.f1307l = nVar.f1307l;
        this.f1308m = nVar.f1308m;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Transform);
        this.f1298a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            switch (f1297n.get(index)) {
                case 1:
                    this.f1299b = typedArrayObtainStyledAttributes.getFloat(index, this.f1299b);
                    break;
                case 2:
                    this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                    break;
                case 3:
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                    break;
                case 4:
                    this.f1300e = typedArrayObtainStyledAttributes.getFloat(index, this.f1300e);
                    break;
                case 5:
                    this.f1301f = typedArrayObtainStyledAttributes.getFloat(index, this.f1301f);
                    break;
                case 6:
                    this.f1302g = typedArrayObtainStyledAttributes.getDimension(index, this.f1302g);
                    break;
                case 7:
                    this.f1303h = typedArrayObtainStyledAttributes.getDimension(index, this.f1303h);
                    break;
                case 8:
                    this.f1304i = typedArrayObtainStyledAttributes.getDimension(index, this.f1304i);
                    break;
                case 9:
                    this.f1305j = typedArrayObtainStyledAttributes.getDimension(index, this.f1305j);
                    break;
                case 10:
                    this.f1306k = typedArrayObtainStyledAttributes.getDimension(index, this.f1306k);
                    break;
                case 11:
                    this.f1307l = true;
                    this.f1308m = typedArrayObtainStyledAttributes.getDimension(index, this.f1308m);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
