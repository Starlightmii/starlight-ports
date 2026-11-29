package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1230c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1231e;

    public t(Context context, XmlResourceParser xmlResourceParser) {
        this.f1228a = Float.NaN;
        this.f1229b = Float.NaN;
        this.f1230c = Float.NaN;
        this.d = Float.NaN;
        this.f1231e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1231e);
                this.f1231e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == R$styleable.Variant_region_heightLessThan) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == R$styleable.Variant_region_heightMoreThan) {
                this.f1229b = typedArrayObtainStyledAttributes.getDimension(index, this.f1229b);
            } else if (index == R$styleable.Variant_region_widthLessThan) {
                this.f1230c = typedArrayObtainStyledAttributes.getDimension(index, this.f1230c);
            } else if (index == R$styleable.Variant_region_widthMoreThan) {
                this.f1228a = typedArrayObtainStyledAttributes.getDimension(index, this.f1228a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f10) {
        float f11 = this.f1228a;
        if (!Float.isNaN(f11) && f2 < f11) {
            return false;
        }
        float f12 = this.f1229b;
        if (!Float.isNaN(f12) && f10 < f12) {
            return false;
        }
        float f13 = this.f1230c;
        if (!Float.isNaN(f13) && f2 > f13) {
            return false;
        }
        float f14 = this.d;
        return Float.isNaN(f14) || f10 <= f14;
    }
}
