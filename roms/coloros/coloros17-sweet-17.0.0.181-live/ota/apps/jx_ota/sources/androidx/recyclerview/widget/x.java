package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.p2;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x extends b1 implements i1 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final u B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2241b;
    public final StateListDrawable c;
    public final Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f2244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f2245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2252o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2253p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f2256s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f2262z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2254q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2255r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2257t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2258u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2259v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2260w = 0;
    public final int[] x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f2261y = new int[2];

    public x(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i9, int i10, int i11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2262z = valueAnimatorOfFloat;
        this.A = 0;
        u uVar = new u(this, 0);
        this.B = uVar;
        v vVar = new v(this);
        this.c = stateListDrawable;
        this.d = drawable;
        this.f2244g = stateListDrawable2;
        this.f2245h = drawable2;
        this.f2242e = Math.max(i9, stateListDrawable.getIntrinsicWidth());
        this.f2243f = Math.max(i9, drawable.getIntrinsicWidth());
        this.f2246i = Math.max(i9, stateListDrawable2.getIntrinsicWidth());
        this.f2247j = Math.max(i9, drawable2.getIntrinsicWidth());
        this.f2240a = i10;
        this.f2241b = i11;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new p2(this, 1));
        valueAnimatorOfFloat.addUpdateListener(new w(this));
        RecyclerView recyclerView2 = this.f2256s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f2256s.removeOnItemTouchListener(this);
            this.f2256s.removeOnScrollListener(vVar);
            this.f2256s.removeCallbacks(uVar);
        }
        this.f2256s = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(this);
            this.f2256s.addOnItemTouchListener(this);
            this.f2256s.addOnScrollListener(vVar);
        }
    }

    public static int h(float f3, float f10, int[] iArr, int i9, int i10, int i11) {
        int i12 = iArr[1] - iArr[0];
        if (i12 == 0) {
            return 0;
        }
        int i13 = i9 - i11;
        int i14 = (int) (((f10 - f3) / i12) * i13);
        int i15 = i10 + i14;
        if (i15 >= i13 || i15 < 0) {
            return 0;
        }
        return i14;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Canvas canvas, RecyclerView recyclerView) {
        int i9 = this.f2254q;
        RecyclerView recyclerView2 = this.f2256s;
        if (i9 != recyclerView2.getWidth() || this.f2255r != recyclerView2.getHeight()) {
            this.f2254q = recyclerView2.getWidth();
            this.f2255r = recyclerView2.getHeight();
            i(0);
            return;
        }
        if (this.A != 0) {
            if (this.f2257t) {
                int i10 = this.f2254q;
                int i11 = this.f2242e;
                int i12 = i10 - i11;
                int i13 = this.f2249l;
                int i14 = this.f2248k;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable = this.c;
                stateListDrawable.setBounds(0, 0, i11, i14);
                int i16 = this.f2255r;
                int i17 = this.f2243f;
                Drawable drawable = this.d;
                drawable.setBounds(0, 0, i17, i16);
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                if (androidx.core.view.f0.d(recyclerView2) == 1) {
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
            if (this.f2258u) {
                int i18 = this.f2255r;
                int i19 = this.f2246i;
                int i20 = i18 - i19;
                int i21 = this.f2252o;
                int i22 = this.f2251n;
                int i23 = i21 - (i22 / 2);
                StateListDrawable stateListDrawable2 = this.f2244g;
                stateListDrawable2.setBounds(0, 0, i22, i19);
                int i24 = this.f2254q;
                int i25 = this.f2247j;
                Drawable drawable2 = this.f2245h;
                drawable2.setBounds(0, 0, i24, i25);
                canvas.translate(0.0f, i20);
                drawable2.draw(canvas);
                canvas.translate(i23, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i23, -i20);
            }
        }
    }

    public final boolean d(float f3, float f10) {
        if (f10 >= this.f2255r - this.f2246i) {
            int i9 = this.f2252o;
            int i10 = this.f2251n;
            if (f3 >= i9 - (i10 / 2) && f3 <= (i10 / 2) + i9) {
                return true;
            }
        }
        return false;
    }

    public final boolean e(float f3, float f10) {
        RecyclerView recyclerView = this.f2256s;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        boolean z10 = androidx.core.view.f0.d(recyclerView) == 1;
        int i9 = this.f2242e;
        if (z10) {
            if (f3 > i9) {
                return false;
            }
        } else if (f3 < this.f2254q - i9) {
            return false;
        }
        int i10 = this.f2249l;
        int i11 = this.f2248k / 2;
        return f10 >= ((float) (i10 - i11)) && f10 <= ((float) (i11 + i10));
    }

    public final boolean f(MotionEvent motionEvent) {
        int i9 = this.f2259v;
        if (i9 == 1) {
            boolean zE = e(motionEvent.getX(), motionEvent.getY());
            boolean zD = d(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zE && !zD) {
                return false;
            }
            if (zD) {
                this.f2260w = 1;
                this.f2253p = (int) motionEvent.getX();
            } else if (zE) {
                this.f2260w = 2;
                this.f2250m = (int) motionEvent.getY();
            }
            i(2);
        } else if (i9 != 2) {
            return false;
        }
        return true;
    }

    public final void g(MotionEvent motionEvent) {
        if (this.f2259v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zE = e(motionEvent.getX(), motionEvent.getY());
            boolean zD = d(motionEvent.getX(), motionEvent.getY());
            if (zE || zD) {
                if (zD) {
                    this.f2260w = 1;
                    this.f2253p = (int) motionEvent.getX();
                } else if (zE) {
                    this.f2260w = 2;
                    this.f2250m = (int) motionEvent.getY();
                }
                i(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f2259v == 2) {
            this.f2250m = 0.0f;
            this.f2253p = 0.0f;
            i(1);
            this.f2260w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f2259v == 2) {
            j();
            int i9 = this.f2260w;
            int i10 = this.f2241b;
            if (i9 == 1) {
                float x = motionEvent.getX();
                int[] iArr = this.f2261y;
                iArr[0] = i10;
                int i11 = this.f2254q - i10;
                iArr[1] = i11;
                float fMax = Math.max(i10, Math.min(i11, x));
                if (Math.abs(this.f2252o - fMax) >= 2.0f) {
                    int iH = h(this.f2253p, fMax, iArr, this.f2256s.computeHorizontalScrollRange(), this.f2256s.computeHorizontalScrollOffset(), this.f2254q);
                    if (iH != 0) {
                        this.f2256s.scrollBy(iH, 0);
                    }
                    this.f2253p = fMax;
                }
            }
            if (this.f2260w == 2) {
                float y6 = motionEvent.getY();
                int[] iArr2 = this.x;
                iArr2[0] = i10;
                int i12 = this.f2255r - i10;
                iArr2[1] = i12;
                float fMax2 = Math.max(i10, Math.min(i12, y6));
                if (Math.abs(this.f2249l - fMax2) < 2.0f) {
                    return;
                }
                int iH2 = h(this.f2250m, fMax2, iArr2, this.f2256s.computeVerticalScrollRange(), this.f2256s.computeVerticalScrollOffset(), this.f2255r);
                if (iH2 != 0) {
                    this.f2256s.scrollBy(0, iH2);
                }
                this.f2250m = fMax2;
            }
        }
    }

    public final void i(int i9) {
        u uVar = this.B;
        StateListDrawable stateListDrawable = this.c;
        if (i9 == 2 && this.f2259v != 2) {
            stateListDrawable.setState(C);
            this.f2256s.removeCallbacks(uVar);
        }
        if (i9 == 0) {
            this.f2256s.invalidate();
        } else {
            j();
        }
        if (this.f2259v == 2 && i9 != 2) {
            stateListDrawable.setState(D);
            this.f2256s.removeCallbacks(uVar);
            this.f2256s.postDelayed(uVar, 1200);
        } else if (i9 == 1) {
            this.f2256s.removeCallbacks(uVar);
            this.f2256s.postDelayed(uVar, 1500);
        }
        this.f2259v = i9;
    }

    public final void j() {
        int i9 = this.A;
        ValueAnimator valueAnimator = this.f2262z;
        if (i9 != 0) {
            if (i9 != 3) {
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
}
