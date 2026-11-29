package com.coui.appcompat.poplist;

import a8.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import r7.c;
import t8.a;
import x4.b;
import x4.e;
import x4.i0;
import x4.j;
import x4.l;
import x4.s0;
import x4.u0;
import x4.w;
import x4.y0;

/* JADX INFO: loaded from: classes.dex */
public class COUIPopupMenuRootView extends FrameLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f3398w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f3400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f3401c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View.OnClickListener f3404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u0 f3405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f3406i;
    public RoundFrameLayout j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RoundFrameLayout f3407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3409m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3410n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b f3412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y0 f3413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public w f3414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public l f3415s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f3416t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i0 f3417u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f3418v;

    static {
        f3398w = w4.a.f10032b || Log.isLoggable("COUIPopupMenuRootView", 3);
    }

    public COUIPopupMenuRootView(Context context) {
        super(context, null, 0, 0);
        this.f3399a = false;
        this.f3400b = null;
        this.f3401c = null;
        this.d = false;
        this.f3402e = false;
        this.f3403f = false;
        this.f3404g = null;
        this.f3405h = null;
        this.f3406i = new a(this);
        this.j = null;
        this.f3407k = null;
        this.f3408l = 0;
        this.f3409m = 0;
        this.f3410n = 0;
        this.f3411o = 0;
        this.f3416t = new Paint(1);
        this.f3418v = new Rect();
        if (f3398w) {
            setWillNotDraw(false);
        }
        setFocusable(false);
        setLayerType(2, null);
    }

    public static void a(ViewGroup viewGroup, boolean z10) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).f3422k = z10;
            } else if (childAt instanceof COUITouchRecyclerView) {
                ((COUITouchRecyclerView) childAt).f3449p = z10;
            }
        }
    }

    public static void b(ViewGroup viewGroup, boolean z10) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).f3423l = z10;
            }
        }
    }

    public final void c(boolean z10) {
        RoundFrameLayout roundFrameLayout = this.f3407k;
        if (roundFrameLayout != null) {
            if (z10 && this.f3402e) {
                this.f3403f = true;
            }
            if (!z10) {
                this.f3412p.i(false);
                return;
            }
            View childAt = roundFrameLayout.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).smoothScrollToPosition(0);
            }
            this.f3412p.i(true);
        }
    }

    public final void d() {
        RoundFrameLayout roundFrameLayout = this.f3407k;
        if (roundFrameLayout != null) {
            removeView(roundFrameLayout);
            this.f3407k = null;
            this.f3412p.a();
            this.f3412p.e(null);
            this.f3399a = true;
            this.d = false;
            this.f3402e = false;
            u0 u0Var = this.f3405h;
            if (u0Var != null) {
                u0Var.f10666p = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i0 i0Var;
        RoundFrameLayout roundFrameLayout;
        int actionMasked = motionEvent.getActionMasked();
        u0 u0Var = this.f3405h;
        if (u0Var != null && u0Var.j) {
            int actionMasked2 = motionEvent.getActionMasked();
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            if (actionMasked2 == 0) {
                u0Var.c(x5, y5);
            } else if (actionMasked2 == 1) {
                u0Var.f10667q = null;
                u0Var.f10668r = -1;
                u0Var.d();
            } else if (actionMasked2 == 2) {
                int i7 = u0Var.f10661k;
                if (i7 != 2) {
                    if (i7 == 0) {
                        u0Var.c(x5, y5);
                    } else if (u0Var.f10662l != null) {
                        e eVar = u0Var.f10659h;
                        if (eVar != null && eVar.a()) {
                            u0Var.d();
                        } else if (u0Var.a(x5, y5)) {
                            int i10 = u0Var.f10661k;
                            if (i10 == 1 && u0Var.f10664n && u0Var.f10666p) {
                                u0Var.f10666p = false;
                                u0Var.b();
                            } else if (i10 == 1 && u0Var.f10665o == null) {
                                u0Var.b();
                            }
                        } else {
                            u0Var.f10666p = false;
                            s0 s0Var = u0Var.f10665o;
                            if (s0Var != null) {
                                u0Var.f10653a.removeCallbacks(s0Var);
                                u0Var.f10665o = null;
                            }
                            u0Var.f10661k = 0;
                            u0Var.f10662l = null;
                            c cVar = u0Var.f10658g;
                            if (cVar != null) {
                                ((j) cVar.f8511a).T = null;
                            }
                        }
                    }
                }
            } else if (actionMasked2 == 3) {
                u0Var.f10667q = null;
                u0Var.f10668r = -1;
                u0Var.d();
            }
        }
        if (this.f3399a) {
            this.f3399a = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            if (motionEvent.getActionMasked() == 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
            motionEventObtain2.setAction(0);
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEventObtain2);
            motionEventObtain2.recycle();
            return zDispatchTouchEvent;
        }
        boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
        if (this.f3403f && actionMasked == 1 && (roundFrameLayout = this.j) != null) {
            a(roundFrameLayout, true);
            this.f3403f = false;
        }
        if (!zDispatchTouchEvent2 && !this.f3399a && this.f3407k != null && this.f3417u != null && this.f3402e) {
            float x7 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (this.f3407k != null && (i0Var = this.f3417u) != null) {
                Rect rect = i0Var.f10545f;
                if (x7 >= rect.left && x7 <= rect.right && y6 >= rect.top && y6 <= rect.bottom) {
                    if (!this.d) {
                        float[] fArrE = e(x7, y6);
                        MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, fArrE[0], fArrE[1], motionEvent.getMetaState());
                        boolean zDispatchTouchEvent3 = this.f3407k.dispatchTouchEvent(motionEventObtain3);
                        motionEventObtain3.recycle();
                        if (!zDispatchTouchEvent3) {
                            return false;
                        }
                        this.d = true;
                    }
                    float[] fArrE2 = e(x7, y6);
                    float f2 = fArrE2[0];
                    float f10 = fArrE2[1];
                    MotionEvent motionEventObtain4 = MotionEvent.obtain(motionEvent);
                    motionEventObtain4.setLocation(f2, f10);
                    boolean zDispatchTouchEvent4 = this.f3407k.dispatchTouchEvent(motionEventObtain4);
                    if (motionEventObtain4 != motionEvent) {
                        motionEventObtain4.recycle();
                    }
                    if (actionMasked != 1 && actionMasked != 3) {
                        return zDispatchTouchEvent4;
                    }
                    if (this.d && actionMasked == 3) {
                        float[] fArrE3 = e(motionEvent.getX(), motionEvent.getY());
                        MotionEvent motionEventObtain5 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, fArrE3[0], fArrE3[1], motionEvent.getMetaState());
                        this.f3407k.dispatchTouchEvent(motionEventObtain5);
                        motionEventObtain5.recycle();
                    }
                    this.d = false;
                    return zDispatchTouchEvent4;
                }
            }
            if (this.d) {
                float[] fArrE4 = e(x7, y6);
                MotionEvent motionEventObtain6 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, fArrE4[0], fArrE4[1], motionEvent.getMetaState());
                this.f3407k.dispatchTouchEvent(motionEventObtain6);
                motionEventObtain6.recycle();
                this.d = false;
            }
        }
        return zDispatchTouchEvent2;
    }

    public final float[] e(float f2, float f10) {
        i0 i0Var;
        float[] fArr = new float[2];
        if (this.f3407k == null || (i0Var = this.f3417u) == null) {
            fArr[0] = f2;
            fArr[1] = f10;
            return fArr;
        }
        Rect rect = i0Var.f10545f;
        fArr[0] = f2 - rect.left;
        fArr[1] = f10 - rect.top;
        return fArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisibility(0);
        RoundFrameLayout roundFrameLayout = this.j;
        if (roundFrameLayout == null || this.f3417u == null) {
            return;
        }
        roundFrameLayout.setVisibility(8);
        this.f3412p.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f3401c;
        if (mVar != null) {
            removeCallbacks(mVar);
            this.f3401c = null;
        }
        this.f3412p.j();
        this.j.setFocusable(false);
        this.j.setClickable(false);
        this.j.setOnClickListener(null);
        a(this.j, true);
        b(this.f3407k, false);
        this.f3404g = null;
        d();
        this.f3400b = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (f3398w) {
            RoundFrameLayout roundFrameLayout = this.j;
            if (roundFrameLayout != null) {
                roundFrameLayout.setAlpha(0.5f);
            }
            RoundFrameLayout roundFrameLayout2 = this.f3407k;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setAlpha(0.5f);
            }
            Paint paint = this.f3416t;
            paint.setColor(Color.parseColor("#33FF0000"));
            canvas.save();
            i0 i0Var = this.f3417u;
            Rect rect = this.f3418v;
            i0Var.p(rect);
            canvas.clipOutRect(rect);
            canvas.drawRect(this.f3417u.f10542b, paint);
            canvas.restore();
            paint.setColor(Color.parseColor("#330000FF"));
            canvas.save();
            rect.set(this.f3417u.f10543c);
            canvas.clipOutRect(rect);
            this.f3417u.o(rect);
            canvas.drawRect(rect, paint);
            canvas.restore();
            paint.setColor(Color.parseColor("#3300FF00"));
            rect.set(this.f3417u.f10543c);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33FF00FF"));
            rect.set(this.f3417u.d);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33FFFF00"));
            rect.set(this.f3417u.f10547h);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#3300FFFF"));
            rect.set(this.f3417u.f10544e);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33000000"));
            rect.set(this.f3417u.f10545f);
            canvas.drawRect(rect, paint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        RoundFrameLayout roundFrameLayout = this.j;
        if (roundFrameLayout != null) {
            Rect rect = this.f3417u.d;
            roundFrameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
        RoundFrameLayout roundFrameLayout2 = this.f3407k;
        if (roundFrameLayout2 != null) {
            Rect rect2 = this.f3417u.f10545f;
            roundFrameLayout2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        RoundFrameLayout roundFrameLayout = this.j;
        if (roundFrameLayout != null) {
            roundFrameLayout.measure(View.MeasureSpec.makeMeasureSpec(this.f3408l, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3409m, 1073741824));
            b bVar = this.f3412p;
            if (bVar != null) {
                bVar.f10460a.n(this.f3408l, this.f3409m);
            }
        }
        RoundFrameLayout roundFrameLayout2 = this.f3407k;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.measure(View.MeasureSpec.makeMeasureSpec(this.f3410n, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3411o, 1073741824));
            b bVar2 = this.f3412p;
            if (bVar2 != null) {
                bVar2.f10461b.n(this.f3410n, this.f3411o);
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i10));
    }

    public void setDomain(i0 i0Var) {
        this.f3417u = i0Var;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), this.f3417u.f10542b.width())) {
            if (this.f3413q == null) {
                this.f3413q = new y0(getContext());
            }
            this.f3412p = this.f3413q;
        } else {
            if (this.f3414r == null) {
                w wVar = new w();
                wVar.f10674r = false;
                wVar.f10675s = false;
                wVar.f10676t = 0.0f;
                wVar.f10677u = 0.0f;
                wVar.f10678v = 0.9f;
                wVar.f10679w = 0.7f;
                this.f3414r = wVar;
            }
            this.f3412p = this.f3414r;
        }
        this.f3412p.f10470m = this.f3417u;
        invalidate();
    }

    public void setOnSubMenuStateChangedListener(l lVar) {
        this.f3415s = lVar;
    }

    public void setRegionBasedLongPressDetector(u0 u0Var) {
        this.f3405h = u0Var;
    }
}
