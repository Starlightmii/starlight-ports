package b4;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2588c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f2593i;

    public final float a() {
        w wVar;
        c4.a aVar;
        float f2;
        int i7 = this.f2591g;
        if (i7 > 0 && (aVar = (wVar = this.f2593i).d) != null) {
            if (this.f2590f) {
                float f10 = this.f2586a;
                if (i7 <= 0 || wVar == null || aVar == null) {
                    f2 = 0.0f;
                } else {
                    float f11 = i7 * 0.5f;
                    float f12 = aVar.d;
                    float f13 = f11 - f12;
                    float f14 = this.f2588c - 1.0f;
                    f2 = f13 * f14;
                    if (p.f2594n) {
                        Log.d("TouchMotionAnimator", "computePivotCompensationX: defaultPivotX=" + f11 + " actualPivotX=" + f12 + " pivotDelta=" + f13 + " scaleDelta=" + f14 + " compensation=" + f2);
                    }
                }
                return f10 + f2;
            }
            boolean z10 = p.f2594n;
        }
        return this.f2586a;
    }

    public final float b() {
        w wVar;
        c4.a aVar;
        float f2;
        int i7 = this.f2592h;
        if (i7 > 0 && (aVar = (wVar = this.f2593i).d) != null) {
            if (this.f2590f) {
                float f10 = this.f2587b;
                if (i7 <= 0 || wVar == null || aVar == null) {
                    f2 = 0.0f;
                } else {
                    float f11 = i7 * 0.5f;
                    float f12 = aVar.f2679e;
                    float f13 = f11 - f12;
                    float f14 = this.d - 1.0f;
                    f2 = f13 * f14;
                    if (p.f2594n) {
                        Log.d("TouchMotionAnimator", "computePivotCompensationY: defaultPivotY=" + f11 + " actualPivotY=" + f12 + " pivotDelta=" + f13 + " scaleDelta=" + f14 + " compensation=" + f2);
                    }
                }
                return f10 + f2;
            }
            boolean z10 = p.f2594n;
        }
        return this.f2587b;
    }

    public final void c(float f2, int i7) {
        int iC = n.f.c(i7);
        if (iC == 0) {
            this.f2586a += f2;
            return;
        }
        if (iC == 1) {
            this.f2587b += f2;
            return;
        }
        if (iC == 3) {
            this.f2588c *= f2;
        } else if (iC == 4) {
            this.d *= f2;
        } else {
            if (iC != 5) {
                return;
            }
            this.f2589e *= f2;
        }
    }

    public final void d() {
        this.f2589e = 1.0f;
        this.f2586a = 0.0f;
        this.f2587b = 0.0f;
        this.f2588c = 1.0f;
        this.d = 1.0f;
    }
}
