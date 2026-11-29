package i6;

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
    public static final j f9838m = new j(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v6.a f9839a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v6.a f9840b = new k();
    public v6.a c = new k();
    public v6.a d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f9841e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f9842f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f9843g = new a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f9844h = new a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f9845i = new e(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f9846j = new e(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f9847k = new e(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f9848l = new e(0);

    public static l a(Context context, int i9, int i10, c cVar) {
        if (i10 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i9);
            i9 = i10;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, R$styleable.ShapeAppearance);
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
            v6.a aVarN = a.a.n(i12);
            lVar.f9828a = aVarN;
            l.b(aVarN);
            lVar.f9830e = cVarD2;
            v6.a aVarN2 = a.a.n(i13);
            lVar.f9829b = aVarN2;
            l.b(aVarN2);
            lVar.f9831f = cVarD3;
            v6.a aVarN3 = a.a.n(i14);
            lVar.c = aVarN3;
            l.b(aVarN3);
            lVar.f9832g = cVarD4;
            v6.a aVarN4 = a.a.n(i15);
            lVar.d = aVarN4;
            l.b(aVarN4);
            lVar.f9833h = cVarD5;
            return lVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static l b(Context context, AttributeSet attributeSet, int i9, int i10) {
        return c(context, attributeSet, i9, i10, new a(0));
    }

    public static l c(Context context, AttributeSet attributeSet, int i9, int i10, c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i9, i10);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, cVar);
    }

    public static c d(TypedArray typedArray, int i9, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i9);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i10 = typedValuePeekValue.type;
        if (i10 == 5) {
            return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i10 == 6 ? new j(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public final boolean e(RectF rectF) {
        boolean z10 = this.f9848l.getClass().equals(e.class) && this.f9846j.getClass().equals(e.class) && this.f9845i.getClass().equals(e.class) && this.f9847k.getClass().equals(e.class);
        float fA = this.f9841e.a(rectF);
        return z10 && ((this.f9842f.a(rectF) > fA ? 1 : (this.f9842f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f9844h.a(rectF) > fA ? 1 : (this.f9844h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f9843g.a(rectF) > fA ? 1 : (this.f9843g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f9840b instanceof k) && (this.f9839a instanceof k) && (this.c instanceof k) && (this.d instanceof k));
    }

    public final l f() {
        l lVar = new l();
        lVar.f9828a = this.f9839a;
        lVar.f9829b = this.f9840b;
        lVar.c = this.c;
        lVar.d = this.d;
        lVar.f9830e = this.f9841e;
        lVar.f9831f = this.f9842f;
        lVar.f9832g = this.f9843g;
        lVar.f9833h = this.f9844h;
        lVar.f9834i = this.f9845i;
        lVar.f9835j = this.f9846j;
        lVar.f9836k = this.f9847k;
        lVar.f9837l = this.f9848l;
        return lVar;
    }
}
