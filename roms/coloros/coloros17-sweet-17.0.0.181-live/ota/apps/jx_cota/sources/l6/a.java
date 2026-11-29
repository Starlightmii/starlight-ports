package l6;

import a0.d;
import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.google.android.material.R$attr;
import pa.e;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7002f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7005c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7006e;

    public a(Context context) {
        TypedValue typedValueZ = b0.z(context, R$attr.elevationOverlayEnabled);
        boolean z10 = (typedValueZ == null || typedValueZ.type != 18 || typedValueZ.data == 0) ? false : true;
        int iJ = e.j(context, R$attr.elevationOverlayColor, 0);
        int iJ2 = e.j(context, R$attr.elevationOverlayAccentColor, 0);
        int iJ3 = e.j(context, R$attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f7003a = z10;
        this.f7004b = iJ;
        this.f7005c = iJ2;
        this.d = iJ3;
        this.f7006e = f2;
    }

    public final int a(float f2, int i7) {
        int i10;
        if (!this.f7003a || d.f(i7, 255) != this.d) {
            return i7;
        }
        float f10 = this.f7006e;
        float fMin = (f10 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f10)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i7);
        int iX = e.x(d.f(i7, 255), this.f7004b, fMin);
        if (fMin > 0.0f && (i10 = this.f7005c) != 0) {
            iX = d.c(d.f(i10, f7002f), iX);
        }
        return d.f(iX, iAlpha);
    }
}
