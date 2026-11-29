package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.o2;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t extends x0 implements e1 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final q B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f2043c;
    public final Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f2046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f2047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2048i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2049k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2050l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2051m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2052n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2053o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2054p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f2057s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f2064z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2055q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2056r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2058t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2059u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2060v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2061w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f2062x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f2063y = new int[2];

    public t(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i7, int i10, int i11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2064z = valueAnimatorOfFloat;
        this.A = 0;
        q qVar = new q(0, this);
        this.B = qVar;
        r rVar = new r(this);
        this.f2043c = stateListDrawable;
        this.d = drawable;
        this.f2046g = stateListDrawable2;
        this.f2047h = drawable2;
        this.f2044e = Math.max(i7, stateListDrawable.getIntrinsicWidth());
        this.f2045f = Math.max(i7, drawable.getIntrinsicWidth());
        this.f2048i = Math.max(i7, stateListDrawable2.getIntrinsicWidth());
        this.j = Math.max(i7, drawable2.getIntrinsicWidth());
        this.f2041a = i10;
        this.f2042b = i11;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new o2(1, this));
        valueAnimatorOfFloat.addUpdateListener(new s(this));
        RecyclerView recyclerView2 = this.f2057s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f2057s.removeOnItemTouchListener(this);
            this.f2057s.removeOnScrollListener(rVar);
            this.f2057s.removeCallbacks(qVar);
        }
        this.f2057s = recyclerView;
        recyclerView.addItemDecoration(this);
        this.f2057s.addOnItemTouchListener(this);
        this.f2057s.addOnScrollListener(rVar);
    }

    public static int e(float f2, float f10, int[] iArr, int i7, int i10, int i11) {
        int i12 = iArr[1] - iArr[0];
        if (i12 != 0) {
            int i13 = i7 - i11;
            int i14 = (int) (((f10 - f2) / i12) * i13);
            int i15 = i10 + i14;
            if (i15 < i13 && i15 >= 0) {
                return i14;
            }
        }
        return 0;
    }

    public final boolean a(float f2, float f10) {
        if (f10 < this.f2056r - this.f2048i) {
            return false;
        }
        int i7 = this.f2053o;
        int i10 = this.f2052n;
        return f2 >= ((float) (i7 - (i10 / 2))) && f2 <= ((float) ((i10 / 2) + i7));
    }

    public final boolean b(float f2, float f10) {
        RecyclerView recyclerView = this.f2057s;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int i7 = this.f2044e;
        if (!z10 ? f2 >= this.f2055q - i7 : f2 <= i7) {
            int i10 = this.f2050l;
            int i11 = this.f2049k / 2;
            if (f10 >= i10 - i11 && f10 <= i11 + i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i7 = this.f2060v;
        if (i7 != 1) {
            return i7 == 2;
        }
        boolean zB = b(motionEvent.getX(), motionEvent.getY());
        boolean zA = a(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zB && !zA) {
            return false;
        }
        if (zA) {
            this.f2061w = 1;
            this.f2054p = (int) motionEvent.getX();
        } else if (zB) {
            this.f2061w = 2;
            this.f2051m = (int) motionEvent.getY();
        }
        f(2);
        return true;
    }

    public final void d(MotionEvent motionEvent) {
        if (this.f2060v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zB = b(motionEvent.getX(), motionEvent.getY());
            boolean zA = a(motionEvent.getX(), motionEvent.getY());
            if (zB || zA) {
                if (zA) {
                    this.f2061w = 1;
                    this.f2054p = (int) motionEvent.getX();
                } else if (zB) {
                    this.f2061w = 2;
                    this.f2051m = (int) motionEvent.getY();
                }
                f(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f2060v == 2) {
            this.f2051m = 0.0f;
            this.f2054p = 0.0f;
            f(1);
            this.f2061w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f2060v == 2) {
            g();
            int i7 = this.f2061w;
            int i10 = this.f2042b;
            if (i7 == 1) {
                float x5 = motionEvent.getX();
                int[] iArr = this.f2063y;
                iArr[0] = i10;
                int i11 = this.f2055q - i10;
                iArr[1] = i11;
                float fMax = Math.max(i10, Math.min(i11, x5));
                if (Math.abs(this.f2053o - fMax) >= 2.0f) {
                    int iE = e(this.f2054p, fMax, iArr, this.f2057s.computeHorizontalScrollRange(), this.f2057s.computeHorizontalScrollOffset(), this.f2055q);
                    if (iE != 0) {
                        this.f2057s.scrollBy(iE, 0);
                    }
                    this.f2054p = fMax;
                }
            }
            if (this.f2061w == 2) {
                float y5 = motionEvent.getY();
                int[] iArr2 = this.f2062x;
                iArr2[0] = i10;
                int i12 = this.f2056r - i10;
                iArr2[1] = i12;
                float fMax2 = Math.max(i10, Math.min(i12, y5));
                if (Math.abs(this.f2050l - fMax2) < 2.0f) {
                    return;
                }
                int iE2 = e(this.f2051m, fMax2, iArr2, this.f2057s.computeVerticalScrollRange(), this.f2057s.computeVerticalScrollOffset(), this.f2056r);
                if (iE2 != 0) {
                    this.f2057s.scrollBy(0, iE2);
                }
                this.f2051m = fMax2;
            }
        }
    }

    public final void f(int i7) {
        q qVar = this.B;
        StateListDrawable stateListDrawable = this.f2043c;
        if (i7 == 2 && this.f2060v != 2) {
            stateListDrawable.setState(C);
            this.f2057s.removeCallbacks(qVar);
        }
        if (i7 == 0) {
            this.f2057s.invalidate();
        } else {
            g();
        }
        if (this.f2060v == 2 && i7 != 2) {
            stateListDrawable.setState(D);
            this.f2057s.removeCallbacks(qVar);
            this.f2057s.postDelayed(qVar, 1200);
        } else if (i7 == 1) {
            this.f2057s.removeCallbacks(qVar);
            this.f2057s.postDelayed(qVar, 1500);
        }
        this.f2060v = i7;
    }

    public final void g() {
        int i7 = this.A;
        ValueAnimator valueAnimator = this.f2064z;
        if (i7 != 0) {
            if (i7 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.x0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, p1 p1Var) {
        int i7 = this.f2055q;
        RecyclerView recyclerView2 = this.f2057s;
        if (i7 != recyclerView2.getWidth() || this.f2056r != recyclerView2.getHeight()) {
            this.f2055q = recyclerView2.getWidth();
            this.f2056r = recyclerView2.getHeight();
            f(0);
            return;
        }
        if (this.A != 0) {
            if (this.f2058t) {
                int i10 = this.f2055q;
                int i11 = this.f2044e;
                int i12 = i10 - i11;
                int i13 = this.f2050l;
                int i14 = this.f2049k;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable = this.f2043c;
                stateListDrawable.setBounds(0, 0, i11, i14);
                int i16 = this.f2056r;
                int i17 = this.f2045f;
                Drawable drawable = this.d;
                drawable.setBounds(0, 0, i17, i16);
                WeakHashMap weakHashMap = i0.o0.f6329a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i11, i15);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i11, -i15);
                } else {
                    canvas.translate(i12, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i15);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i12, -i15);
                }
            }
            if (this.f2059u) {
                int i18 = this.f2056r;
                int i19 = this.f2048i;
                int i20 = i18 - i19;
                int i21 = this.f2053o;
                int i22 = this.f2052n;
                int i23 = i21 - (i22 / 2);
                StateListDrawable stateListDrawable2 = this.f2046g;
                stateListDrawable2.setBounds(0, 0, i22, i19);
                int i24 = this.f2055q;
                int i25 = this.j;
                Drawable drawable2 = this.f2047h;
                drawable2.setBounds(0, 0, i24, i25);
                canvas.translate(0.0f, i20);
                drawable2.draw(canvas);
                canvas.translate(i23, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i23, -i20);
            }
        }
    }
}
