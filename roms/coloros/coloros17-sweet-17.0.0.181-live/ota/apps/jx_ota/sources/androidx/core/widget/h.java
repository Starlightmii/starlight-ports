package androidx.core.widget;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.r1;
import androidx.core.view.e0;
import androidx.core.view.t0;
import com.heytap.msp.okipc.Constants;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements View.OnTouchListener {
    public static final int x = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f1448b;
    public final ListView c;
    public a2.k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f1449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f1450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f1454j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float[] f1455p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1458t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1459u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final r1 f1461w;

    public h(r1 r1Var) {
        a aVar = new a();
        aVar.f1440e = Long.MIN_VALUE;
        aVar.f1442g = -1L;
        aVar.f1441f = 0L;
        this.f1447a = aVar;
        this.f1448b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f1449e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1450f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1453i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f1454j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1455p = fArr5;
        this.c = r1Var;
        float f3 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = ((int) ((1575.0f * f3) + 0.5f)) / 1000.0f;
        fArr5[0] = f10;
        fArr5[1] = f10;
        float f11 = ((int) ((f3 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f11;
        fArr4[1] = f11;
        this.f1451g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f1452h = x;
        aVar.f1438a = Constants.STATUS_INTER_ERROR;
        aVar.f1439b = Constants.STATUS_INTER_ERROR;
        this.f1461w = r1Var;
    }

    public static float b(float f3, float f10, float f11) {
        if (f3 > f11) {
            return f11;
        }
        return f3 < f10 ? f10 : f3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f3, float f10, float f11, int i9) {
        float fB;
        float interpolation;
        float fB2 = b(this.f1449e[i9] * f10, 0.0f, this.f1450f[i9]);
        float fC = c(f10 - f3, fB2) - c(f3, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f1448b;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f12 = this.f1453i[i9];
            float f13 = this.f1454j[i9];
            float f14 = this.f1455p[i9];
            float f15 = f12 * f11;
            return fB > 0.0f ? b(fB * f15, f13, f14) : -b((-fB) * f15, f13, f14);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f16 = this.f1453i[i9];
        float f17 = this.f1454j[i9];
        float f18 = this.f1455p[i9];
        float f19 = f16 * f11;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f3, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i9 = this.f1451g;
        if (i9 == 0 || i9 == 1) {
            if (f3 < f10) {
                if (f3 >= 0.0f) {
                    return 1.0f - (f3 / f10);
                }
                if (this.f1459u && i9 == 1) {
                    return 1.0f;
                }
            }
        } else if (i9 == 2 && f3 < 0.0f) {
            return f3 / (-f10);
        }
        return 0.0f;
    }

    public final void d() {
        int i9 = 0;
        if (this.f1457s) {
            this.f1459u = false;
            return;
        }
        a aVar = this.f1447a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i10 = (int) (jCurrentAnimationTimeMillis - aVar.f1440e);
        int i11 = aVar.f1439b;
        if (i10 > i11) {
            i9 = i11;
        } else if (i10 >= 0) {
            i9 = i10;
        }
        aVar.f1444i = i9;
        aVar.f1443h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f1442g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        r1 r1Var;
        int count;
        a aVar = this.f1447a;
        float f3 = aVar.d;
        int iAbs = (int) (f3 / Math.abs(f3));
        Math.abs(aVar.c);
        if (iAbs == 0 || (count = (r1Var = this.f1461w).getCount()) == 0) {
            return false;
        }
        int childCount = r1Var.getChildCount();
        int firstVisiblePosition = r1Var.getFirstVisiblePosition();
        int i9 = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i9 >= count && r1Var.getChildAt(childCount - 1).getBottom() <= r1Var.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && r1Var.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i9;
        if (!this.f1460v) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    d();
                }
            }
            return false;
        }
        this.f1458t = true;
        this.f1456r = false;
        float x2 = motionEvent.getX();
        float width = view.getWidth();
        ListView listView = this.c;
        float fA = a(x2, width, listView.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), listView.getHeight(), 1);
        a aVar = this.f1447a;
        aVar.c = fA;
        aVar.d = fA2;
        if (!this.f1459u && e()) {
            if (this.d == null) {
                this.d = new a2.k(this, 6);
            }
            this.f1459u = true;
            this.f1457s = true;
            if (this.f1456r || (i9 = this.f1452h) <= 0) {
                this.d.run();
            } else {
                a2.k kVar = this.d;
                long j2 = i9;
                WeakHashMap weakHashMap = t0.f1408a;
                e0.n(listView, kVar, j2);
            }
            this.f1456r = true;
        }
        return false;
    }
}
