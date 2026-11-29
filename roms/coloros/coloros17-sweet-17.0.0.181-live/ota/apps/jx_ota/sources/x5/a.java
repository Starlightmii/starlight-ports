package x5;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.google.android.material.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13562f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13564b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13565e;

    public a(Context context) {
        TypedValue typedValueU = e9.a.U(R$attr.elevationOverlayEnabled, context);
        boolean z10 = (typedValueU == null || typedValueU.type != 18 || typedValueU.data == 0) ? false : true;
        int iX = e9.a.x(context, R$attr.elevationOverlayColor, 0);
        int iX2 = e9.a.x(context, R$attr.elevationOverlayAccentColor, 0);
        int iX3 = e9.a.x(context, R$attr.colorSurface, 0);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f13563a = z10;
        this.f13564b = iX;
        this.c = iX2;
        this.d = iX3;
        this.f13565e = f3;
    }

    public final int a(float f3, int i9) {
        int i10;
        float f10 = this.f13565e;
        float fMin = (f10 <= 0.0f || f3 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f3 / f10)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i9);
        int iL = e9.a.L(u.a.f(i9, 255), this.f13564b, fMin);
        if (fMin > 0.0f && (i10 = this.c) != 0) {
            iL = u.a.c(u.a.f(i10, f13562f), iL);
        }
        return u.a.f(iL, iAlpha);
    }

    public final int b(float f3, int i9) {
        return (this.f13563a && u.a.f(i9, 255) == this.d) ? a(f3, i9) : i9;
    }
}
