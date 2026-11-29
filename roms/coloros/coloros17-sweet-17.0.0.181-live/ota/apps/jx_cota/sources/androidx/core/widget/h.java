package androidx.core.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.r1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1317r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f1319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ListView f1320c;
    public a8.m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f1321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f1322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1325i;
    public final float[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f1326k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1327l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1328m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1329n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1330o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1331p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r1 f1332q;

    public h(r1 r1Var) {
        a aVar = new a();
        aVar.f1310e = Long.MIN_VALUE;
        aVar.f1312g = -1L;
        aVar.f1311f = 0L;
        this.f1318a = aVar;
        this.f1319b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f1321e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1322f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1325i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1326k = fArr5;
        this.f1320c = r1Var;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((int) ((1575.0f * f2) + 0.5f)) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((int) ((f2 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f1323g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f1324h = f1317r;
        aVar.f1307a = 500;
        aVar.f1308b = 500;
        this.f1332q = r1Var;
    }

    public static float b(float f2, float f10, float f11) {
        if (f2 > f11) {
            return f11;
        }
        return f2 < f10 ? f10 : f2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i7, float f2, float f10, float f11) {
        float fB;
        float interpolation;
        float fB2 = b(this.f1321e[i7] * f10, 0.0f, this.f1322f[i7]);
        float fC = c(f10 - f2, fB2) - c(f2, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f1319b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f12 = this.f1325i[i7];
            float f13 = this.j[i7];
            float f14 = this.f1326k[i7];
            float f15 = f12 * f11;
            return fB > 0.0f ? b(fB * f15, f13, f14) : -b((-fB) * f15, f13, f14);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f16 = this.f1325i[i7];
        float f17 = this.j[i7];
        float f18 = this.f1326k[i7];
        float f19 = f16 * f11;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f2, float f10) {
        if (f10 != 0.0f) {
            int i7 = this.f1323g;
            if (i7 == 0 || i7 == 1) {
                if (f2 < f10) {
                    if (f2 >= 0.0f) {
                        return 1.0f - (f2 / f10);
                    }
                    if (this.f1330o && i7 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i7 == 2 && f2 < 0.0f) {
                return f2 / (-f10);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i7 = 0;
        if (this.f1328m) {
            this.f1330o = false;
            return;
        }
        a aVar = this.f1318a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i10 = (int) (jCurrentAnimationTimeMillis - aVar.f1310e);
        int i11 = aVar.f1308b;
        if (i10 > i11) {
            i7 = i11;
        } else if (i10 >= 0) {
            i7 = i10;
        }
        aVar.f1314i = i7;
        aVar.f1313h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f1312g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        r1 r1Var;
        int count;
        a aVar = this.f1318a;
        float f2 = aVar.d;
        int iAbs = (int) (f2 / Math.abs(f2));
        Math.abs(aVar.f1309c);
        if (iAbs != 0 && (count = (r1Var = this.f1332q).getCount()) != 0) {
            int childCount = r1Var.getChildCount();
            int firstVisiblePosition = r1Var.getFirstVisiblePosition();
            int i7 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && r1Var.getChildAt(0).getTop() >= 0)) : !(i7 >= count && r1Var.getChildAt(childCount - 1).getBottom() <= r1Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r1 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            r0 = 2
            boolean r1 = r7.f1331p
            r2 = 0
            if (r1 != 0) goto L8
            goto L7c
        L8:
            int r1 = r9.getActionMasked()
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 == r0) goto L1f
            r8 = 3
            if (r1 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r2
        L1b:
            r7.f1329n = r3
            r7.f1327l = r2
        L1f:
            float r1 = r9.getX()
            int r4 = r8.getWidth()
            float r4 = (float) r4
            android.widget.ListView r5 = r7.f1320c
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r1 = r7.a(r2, r1, r4, r6)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r8 = r7.a(r3, r9, r8, r4)
            androidx.core.widget.a r9 = r7.f1318a
            r9.f1309c = r1
            r9.d = r8
            boolean r8 = r7.f1330o
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            a8.m r8 = r7.d
            if (r8 != 0) goto L60
            a8.m r8 = new a8.m
            r8.<init>(r0, r7)
            r7.d = r8
        L60:
            r7.f1330o = r3
            r7.f1328m = r3
            boolean r8 = r7.f1327l
            if (r8 != 0) goto L75
            int r8 = r7.f1324h
            if (r8 <= 0) goto L75
            a8.m r9 = r7.d
            long r0 = (long) r8
            java.util.WeakHashMap r8 = i0.o0.f6329a
            r5.postOnAnimationDelayed(r9, r0)
            goto L7a
        L75:
            a8.m r8 = r7.d
            r8.run()
        L7a:
            r7.f1327l = r3
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.h.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
