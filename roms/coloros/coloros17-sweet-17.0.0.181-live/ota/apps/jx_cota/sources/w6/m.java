package w6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final j f10098m = new j(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pa.e f10099a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public pa.e f10100b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public pa.e f10101c = new k();
    public pa.e d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10102e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f10103f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f10104g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f10105h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f10106i = new e(0);
    public e j = new e(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f10107k = new e(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f10108l = new e(0);

    public static l a(Context context, int i7, int i10, c cVar) {
        if (i10 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i7);
            i7 = i10;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.ShapeAppearance);
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i11);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i11);
            int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i11);
            int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i11);
            c cVarD = d(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, cVar);
            c cVarD2 = d(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, cVarD);
            c cVarD3 = d(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, cVarD);
            c cVarD4 = d(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, cVarD);
            c cVarD5 = d(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, cVarD);
            l lVar = new l();
            pa.e eVarH = t2.d.h(i12);
            lVar.f10088a = eVarH;
            l.b(eVarH);
            lVar.f10091e = cVarD2;
            pa.e eVarH2 = t2.d.h(i13);
            lVar.f10089b = eVarH2;
            l.b(eVarH2);
            lVar.f10092f = cVarD3;
            pa.e eVarH3 = t2.d.h(i14);
            lVar.f10090c = eVarH3;
            l.b(eVarH3);
            lVar.f10093g = cVarD4;
            pa.e eVarH4 = t2.d.h(i15);
            lVar.d = eVarH4;
            l.b(eVarH4);
            lVar.f10094h = cVarD5;
            return lVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static l b(Context context, AttributeSet attributeSet, int i7, int i10) {
        return c(context, attributeSet, i7, i10, new a(0));
    }

    public static l c(Context context, AttributeSet attributeSet, int i7, int i10, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i7, i10);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c d(TypedArray typedArray, int i7, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i7);
        if (typedValuePeekValue != null) {
            int i10 = typedValuePeekValue.type;
            if (i10 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i10 == 6) {
                return new j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean e(RectF rectF) {
        boolean z10 = this.f10108l.getClass().equals(e.class) && this.j.getClass().equals(e.class) && this.f10106i.getClass().equals(e.class) && this.f10107k.getClass().equals(e.class);
        float fA = this.f10102e.a(rectF);
        return z10 && ((this.f10103f.a(rectF) > fA ? 1 : (this.f10103f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10105h.a(rectF) > fA ? 1 : (this.f10105h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10104g.a(rectF) > fA ? 1 : (this.f10104g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f10100b instanceof k) && (this.f10099a instanceof k) && (this.f10101c instanceof k) && (this.d instanceof k));
    }

    public final l f() {
        l lVar = new l();
        lVar.f10088a = this.f10099a;
        lVar.f10089b = this.f10100b;
        lVar.f10090c = this.f10101c;
        lVar.d = this.d;
        lVar.f10091e = this.f10102e;
        lVar.f10092f = this.f10103f;
        lVar.f10093g = this.f10104g;
        lVar.f10094h = this.f10105h;
        lVar.f10095i = this.f10106i;
        lVar.j = this.j;
        lVar.f10096k = this.f10107k;
        lVar.f10097l = this.f10108l;
        return lVar;
    }
}
