package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1326b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1327e;

    public s(Context context, XmlResourceParser xmlResourceParser) {
        this.f1325a = Float.NaN;
        this.f1326b = Float.NaN;
        this.c = Float.NaN;
        this.d = Float.NaN;
        this.f1327e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1327e);
                this.f1327e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == R$styleable.Variant_region_heightLessThan) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == R$styleable.Variant_region_heightMoreThan) {
                this.f1326b = typedArrayObtainStyledAttributes.getDimension(index, this.f1326b);
            } else if (index == R$styleable.Variant_region_widthLessThan) {
                this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
            } else if (index == R$styleable.Variant_region_widthMoreThan) {
                this.f1325a = typedArrayObtainStyledAttributes.getDimension(index, this.f1325a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f3, float f10) {
        float f11 = this.f1325a;
        if (!Float.isNaN(f11) && f3 < f11) {
            return false;
        }
        float f12 = this.f1326b;
        if (!Float.isNaN(f12) && f10 < f12) {
            return false;
        }
        float f13 = this.c;
        if (!Float.isNaN(f13) && f3 > f13) {
            return false;
        }
        float f14 = this.d;
        return Float.isNaN(f14) || f10 <= f14;
    }
}
