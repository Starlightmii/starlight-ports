package u3;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9607c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9609f;

    public g(int i7, float f2, float f10, float f11, float f12, float f13) {
        this.f9605a = i7;
        this.f9606b = f2;
        this.f9607c = f10;
        this.d = f11;
        this.f9608e = f12;
        this.f9609f = f13;
    }

    public final float a(Context context) {
        return TypedValue.applyDimension(1, this.f9607c, context.getResources().getDisplayMetrics());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f9605a == gVar.f9605a && Float.compare(this.f9606b, gVar.f9606b) == 0 && Float.compare(this.f9607c, gVar.f9607c) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.d, gVar.d) == 0 && Float.compare(this.f9608e, gVar.f9608e) == 0 && Float.compare(this.f9609f, gVar.f9609f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9609f) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(Integer.hashCode(this.f9605a) * 31, 31, this.f9606b), 31, this.f9607c), 31, 0.0f), 31, this.d), 31, this.f9608e);
    }

    public final String toString() {
        return "StrokeEffectParams(strokeType=" + this.f9605a + ", edgeAlpha=" + this.f9606b + ", edgeWidthDp=" + this.f9607c + ", edgeAngle=0.0, shadowFadeIn=" + this.d + ", shadowFadeOut=" + this.f9608e + ", shadowFadeScale=" + this.f9609f + ')';
    }
}
