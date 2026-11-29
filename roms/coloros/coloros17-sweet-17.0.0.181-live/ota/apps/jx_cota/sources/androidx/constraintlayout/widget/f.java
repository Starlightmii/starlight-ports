package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1112c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f1114f;

    public f(Context context, XmlResourceParser xmlResourceParser) {
        this.f1110a = Float.NaN;
        this.f1111b = Float.NaN;
        this.f1112c = Float.NaN;
        this.d = Float.NaN;
        this.f1113e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == R$styleable.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1113e);
                this.f1113e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    n nVar = new n();
                    this.f1114f = nVar;
                    nVar.e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == R$styleable.Variant_region_heightLessThan) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == R$styleable.Variant_region_heightMoreThan) {
                this.f1111b = typedArrayObtainStyledAttributes.getDimension(index, this.f1111b);
            } else if (index == R$styleable.Variant_region_widthLessThan) {
                this.f1112c = typedArrayObtainStyledAttributes.getDimension(index, this.f1112c);
            } else if (index == R$styleable.Variant_region_widthMoreThan) {
                this.f1110a = typedArrayObtainStyledAttributes.getDimension(index, this.f1110a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f10) {
        float f11 = this.f1110a;
        if (!Float.isNaN(f11) && f2 < f11) {
            return false;
        }
        float f12 = this.f1111b;
        if (!Float.isNaN(f12) && f10 < f12) {
            return false;
        }
        float f13 = this.f1112c;
        if (!Float.isNaN(f13) && f2 > f13) {
            return false;
        }
        float f14 = this.d;
        return Float.isNaN(f14) || f10 <= f14;
    }
}
