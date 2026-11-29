package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1190c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1191e;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PropertySet);
        this.f1188a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.PropertySet_android_alpha) {
                this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
            } else if (index == R$styleable.PropertySet_android_visibility) {
                int i10 = typedArrayObtainStyledAttributes.getInt(index, this.f1189b);
                this.f1189b = i10;
                this.f1189b = n.f1205g[i10];
            } else if (index == R$styleable.PropertySet_visibilityMode) {
                this.f1190c = typedArrayObtainStyledAttributes.getInt(index, this.f1190c);
            } else if (index == R$styleable.PropertySet_motionProgress) {
                this.f1191e = typedArrayObtainStyledAttributes.getFloat(index, this.f1191e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
