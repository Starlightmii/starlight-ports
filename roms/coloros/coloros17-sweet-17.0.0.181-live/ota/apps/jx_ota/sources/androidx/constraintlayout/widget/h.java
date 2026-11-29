package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1245b;
    public final float c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f1247f;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f1244a = Float.NaN;
        this.f1245b = Float.NaN;
        this.c = Float.NaN;
        this.d = Float.NaN;
        this.f1246e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), R$styleable.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            if (index == R$styleable.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1246e);
                this.f1246e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    o oVar = new o();
                    this.f1247f = oVar;
                    oVar.d((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            } else if (index == R$styleable.Variant_region_heightLessThan) {
                this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
            } else if (index == R$styleable.Variant_region_heightMoreThan) {
                this.f1245b = typedArrayObtainStyledAttributes.getDimension(index, this.f1245b);
            } else if (index == R$styleable.Variant_region_widthLessThan) {
                this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
            } else if (index == R$styleable.Variant_region_widthMoreThan) {
                this.f1244a = typedArrayObtainStyledAttributes.getDimension(index, this.f1244a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f3, float f10) {
        float f11 = this.f1244a;
        if (!Float.isNaN(f11) && f3 < f11) {
            return false;
        }
        float f12 = this.f1245b;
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
