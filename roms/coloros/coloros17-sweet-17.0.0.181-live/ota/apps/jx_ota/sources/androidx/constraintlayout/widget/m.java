package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1295b;
    public int c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1296e;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
        this.f1294a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.PropertySet_android_alpha) {
                this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
            } else if (index == R$styleable.PropertySet_android_visibility) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f1295b);
                this.f1295b = i10;
                this.f1295b = o.d[i10];
            } else if (index == R$styleable.PropertySet_visibilityMode) {
                this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
            } else if (index == R$styleable.PropertySet_motionProgress) {
                this.f1296e = typedArrayObtainStyledAttributes.getFloat(index, this.f1296e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
