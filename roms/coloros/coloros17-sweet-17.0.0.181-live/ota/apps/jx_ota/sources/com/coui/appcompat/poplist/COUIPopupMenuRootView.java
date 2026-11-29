package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.coui.appcompat.grid.COUIResponsiveUtils;

/* JADX INFO: loaded from: classes.dex */
public class COUIPopupMenuRootView extends FrameLayout {
    public static final boolean L;
    public int A;
    public int B;
    public int C;
    public b D;
    public i1 E;
    public c0 F;
    public o G;
    public final Paint H;
    public s0 I;
    public final Rect J;
    public final float[] K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Runnable f3828b;
    public a2.k c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3834j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3835p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3836r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3837s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.view.b f3838t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View.OnClickListener f3839u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f1 f3840v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ta.d f3841w;
    public RoundFrameLayout x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RoundFrameLayout f3842y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3843z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PopupMenuTouchDispatchResult {
        public static final PopupMenuTouchDispatchResult NOT_APPLICABLE;
        public static final PopupMenuTouchDispatchResult RETURN_FALSE;
        public static final PopupMenuTouchDispatchResult RETURN_TRUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ PopupMenuTouchDispatchResult[] f3844a;

        static {
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult = new PopupMenuTouchDispatchResult("NOT_APPLICABLE", 0);
            NOT_APPLICABLE = popupMenuTouchDispatchResult;
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult2 = new PopupMenuTouchDispatchResult("RETURN_TRUE", 1);
            RETURN_TRUE = popupMenuTouchDispatchResult2;
            PopupMenuTouchDispatchResult popupMenuTouchDispatchResult3 = new PopupMenuTouchDispatchResult("RETURN_FALSE", 2);
            RETURN_FALSE = popupMenuTouchDispatchResult3;
            f3844a = new PopupMenuTouchDispatchResult[]{popupMenuTouchDispatchResult, popupMenuTouchDispatchResult2, popupMenuTouchDispatchResult3};
        }

        public static PopupMenuTouchDispatchResult valueOf(String str) {
            return (PopupMenuTouchDispatchResult) Enum.valueOf(PopupMenuTouchDispatchResult.class, str);
        }

        public static PopupMenuTouchDispatchResult[] values() {
            return (PopupMenuTouchDispatchResult[]) f3844a.clone();
        }
    }

    static {
        L = e2.a.f8630b || Log.isLoggable("COUIPopupMenuRootView", 3);
    }

    public COUIPopupMenuRootView(Context context) {
        super(context, null, 0, 0);
        this.f3827a = false;
        this.f3828b = null;
        this.c = null;
        this.d = false;
        this.f3829e = false;
        this.f3830f = false;
        this.f3831g = true;
        this.f3832h = 500L;
        this.f3833i = 0;
        this.f3834j = false;
        this.f3835p = 0.0f;
        this.f3836r = 0.0f;
        this.f3837s = false;
        this.f3838t = new androidx.view.b(this, 8);
        this.f3839u = null;
        this.f3840v = null;
        this.f3841w = new ta.d(this);
        this.x = null;
        this.f3842y = null;
        this.f3843z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.H = new Paint(1);
        this.J = new Rect();
        this.K = new float[2];
        this.f3833i = ViewConfiguration.get(context).getScaledTouchSlop();
        if (L) {
            setWillNotDraw(false);
        }
        setFocusable(false);
        setLayerType(2, null);
    }

    public static void a(ViewGroup viewGroup, boolean z10) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).f3848p = z10;
            } else if (childAt instanceof COUITouchRecyclerView) {
                ((COUITouchRecyclerView) childAt).f3870v = z10;
            }
        }
    }

    public static void b(ViewGroup viewGroup, boolean z10) {
        if (viewGroup != null) {
            View childAt = viewGroup.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).f3849r = z10;
            } else if (childAt instanceof COUITouchRecyclerView) {
                ((COUITouchRecyclerView) childAt).f3871w = z10;
            }
        }
    }

    public final void c() {
        removeCallbacks(this.f3838t);
        this.f3837s = false;
    }

    public final void d(boolean z10) {
        c();
        RoundFrameLayout roundFrameLayout = this.f3842y;
        if (roundFrameLayout != null) {
            if (z10 && this.f3829e) {
                this.f3830f = true;
            }
            if (!z10) {
                this.D.u(false);
                return;
            }
            View childAt = roundFrameLayout.getChildAt(0);
            if (childAt instanceof COUITouchListView) {
                ((COUITouchListView) childAt).smoothScrollToPosition(0);
            }
            this.D.u(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x011e  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PopupMenuTouchDispatchResult popupMenuTouchDispatchResult;
        PopupMenuTouchDispatchResult popupMenuTouchDispatchResult2;
        s0 s0Var;
        RoundFrameLayout roundFrameLayout;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3831g && this.f3829e && this.f3842y != null) {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (actionMasked == 0) {
                c();
                boolean zE = e(x, y6);
                this.f3834j = zE;
                if (zE) {
                    this.f3835p = x;
                    this.f3836r = y6;
                }
            } else if (actionMasked == 2) {
                boolean zE2 = e(x, y6);
                boolean z10 = this.f3834j;
                long j2 = this.f3832h;
                androidx.view.b bVar = this.f3838t;
                if (z10) {
                    if (!zE2) {
                        c();
                        this.f3834j = false;
                    } else if (!this.f3837s) {
                        float f3 = x - this.f3835p;
                        float f10 = y6 - this.f3836r;
                        float f11 = this.f3833i;
                        if ((f10 * f10) + (f3 * f3) > f11 * f11) {
                            this.f3837s = true;
                            postDelayed(bVar, j2);
                        }
                    }
                } else if (zE2) {
                    this.f3834j = true;
                    this.f3835p = x;
                    this.f3836r = y6;
                    if (!this.f3837s) {
                        this.f3837s = true;
                        postDelayed(bVar, j2);
                    }
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                c();
                this.f3834j = false;
            }
        }
        f1 f1Var = this.f3840v;
        if (f1Var != null && f1Var.f3989j) {
            int actionMasked2 = motionEvent.getActionMasked();
            float x2 = motionEvent.getX();
            float y9 = motionEvent.getY();
            if (actionMasked2 == 0) {
                f1Var.c(x2, y9);
            } else if (actionMasked2 == 1) {
                f1Var.f4000u = null;
                f1Var.f4001v = -1;
                f1Var.f3995p = false;
                f1Var.d();
            } else if (actionMasked2 == 2) {
                int i9 = f1Var.f3990k;
                if (i9 != 2) {
                    if (i9 == 0) {
                        f1Var.c(x2, y9);
                    } else if (f1Var.f3991l != null) {
                        g gVar = f1Var.f3987h;
                        if (gVar != null && gVar.a()) {
                            f1Var.d();
                        } else if (f1Var.a(x2, y9)) {
                            int i10 = f1Var.f3990k;
                            if (i10 == 1 && f1Var.f3993n) {
                                if (!f1Var.f3999t) {
                                    float f12 = x2 - f1Var.f3997r;
                                    float f13 = y9 - f1Var.f3998s;
                                    float f14 = (f13 * f13) + (f12 * f12);
                                    int i11 = f1Var.f3996q;
                                    if (f14 > i11 * i11) {
                                        f1Var.f3999t = true;
                                        if (f1Var.f3995p) {
                                            f1Var.f3995p = false;
                                        }
                                    }
                                }
                                if (f1Var.f3999t && f1Var.f3994o == null) {
                                    f1Var.b();
                                }
                            } else if (i10 == 1 && f1Var.f3994o == null) {
                                f1Var.b();
                            }
                        } else {
                            f1Var.f3995p = false;
                            f1Var.f3999t = false;
                            d1 d1Var = f1Var.f3994o;
                            if (d1Var != null) {
                                f1Var.f3982a.removeCallbacks(d1Var);
                                f1Var.f3994o = null;
                            }
                            f1Var.f3990k = 0;
                            f1Var.f3991l = null;
                            androidx.core.view.h hVar = f1Var.f3986g;
                            if (hVar != null) {
                                ((m) hVar.f1387a).V = null;
                            }
                        }
                    }
                }
            } else if (actionMasked2 == 3) {
                f1Var.f4000u = null;
                f1Var.f4001v = -1;
                f1Var.f3995p = false;
                f1Var.d();
            }
        }
        if (this.f3827a) {
            this.f3827a = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            if (motionEvent.getActionMasked() != 0) {
                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                motionEventObtain2.setAction(0);
                boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
                popupMenuTouchDispatchResult = zDispatchTouchEvent ? PopupMenuTouchDispatchResult.RETURN_TRUE : PopupMenuTouchDispatchResult.RETURN_FALSE;
            } else {
                popupMenuTouchDispatchResult = super.dispatchTouchEvent(motionEvent) ? PopupMenuTouchDispatchResult.RETURN_TRUE : PopupMenuTouchDispatchResult.RETURN_FALSE;
            }
        } else {
            popupMenuTouchDispatchResult = PopupMenuTouchDispatchResult.NOT_APPLICABLE;
        }
        PopupMenuTouchDispatchResult popupMenuTouchDispatchResult3 = PopupMenuTouchDispatchResult.NOT_APPLICABLE;
        if (popupMenuTouchDispatchResult != popupMenuTouchDispatchResult3) {
            return popupMenuTouchDispatchResult == PopupMenuTouchDispatchResult.RETURN_TRUE;
        }
        boolean zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
        if (this.f3830f && actionMasked == 1 && (roundFrameLayout = this.x) != null) {
            a(roundFrameLayout, true);
            this.f3830f = false;
        }
        if (zDispatchTouchEvent2 || this.f3827a || this.f3842y == null || this.I == null || !this.f3829e) {
            popupMenuTouchDispatchResult2 = popupMenuTouchDispatchResult3;
        } else {
            float x4 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (f(x4, y10)) {
                if (!this.d) {
                    float[] fArrH = h(x4, y10);
                    MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, fArrH[0], fArrH[1], motionEvent.getMetaState());
                    boolean zDispatchTouchEvent3 = this.f3842y.dispatchTouchEvent(motionEventObtain3);
                    motionEventObtain3.recycle();
                    if (zDispatchTouchEvent3) {
                        this.d = true;
                    }
                }
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                if (this.f3842y != null && (s0Var = this.I) != null) {
                    Rect rect = s0Var.f4116l;
                    motionEventObtainNoHistory.offsetLocation(-rect.left, -rect.top);
                }
                boolean zDispatchTouchEvent4 = this.f3842y.dispatchTouchEvent(motionEventObtainNoHistory);
                if (motionEventObtainNoHistory != motionEvent) {
                    motionEventObtainNoHistory.recycle();
                }
                if (actionMasked == 1 || actionMasked == 3) {
                    if (this.d && actionMasked == 3) {
                        float[] fArrH2 = h(motionEvent.getX(), motionEvent.getY());
                        MotionEvent motionEventObtain4 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, fArrH2[0], fArrH2[1], motionEvent.getMetaState());
                        this.f3842y.dispatchTouchEvent(motionEventObtain4);
                        motionEventObtain4.recycle();
                    }
                    this.d = false;
                }
                popupMenuTouchDispatchResult2 = zDispatchTouchEvent4 ? PopupMenuTouchDispatchResult.RETURN_TRUE : PopupMenuTouchDispatchResult.RETURN_FALSE;
            } else if (this.d) {
                float[] fArrH3 = h(x4, y10);
                MotionEvent motionEventObtain5 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, fArrH3[0], fArrH3[1], motionEvent.getMetaState());
                this.f3842y.dispatchTouchEvent(motionEventObtain5);
                motionEventObtain5.recycle();
                this.d = false;
            }
            popupMenuTouchDispatchResult2 = popupMenuTouchDispatchResult3;
        }
        if (popupMenuTouchDispatchResult2 != popupMenuTouchDispatchResult3) {
            return popupMenuTouchDispatchResult2 == PopupMenuTouchDispatchResult.RETURN_TRUE;
        }
        return zDispatchTouchEvent2;
    }

    public final boolean e(float f3, float f10) {
        s0 s0Var;
        if (this.x != null && (s0Var = this.I) != null) {
            Rect rect = s0Var.f4114j;
            if (f3 >= rect.left && f3 <= rect.right && f10 >= rect.top && f10 <= rect.bottom && !f(f3, f10)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(float f3, float f10) {
        s0 s0Var;
        if (this.f3842y == null || (s0Var = this.I) == null) {
            return false;
        }
        Rect rect = s0Var.f4116l;
        return f3 >= ((float) rect.left) && f3 <= ((float) rect.right) && f10 >= ((float) rect.top) && f10 <= ((float) rect.bottom);
    }

    public final void g() {
        RoundFrameLayout roundFrameLayout = this.f3842y;
        if (roundFrameLayout != null) {
            removeView(roundFrameLayout);
            this.f3842y = null;
            this.D.g();
            this.D.p(null);
            this.f3827a = true;
            this.d = false;
            this.f3829e = false;
            f1 f1Var = this.f3840v;
            if (f1Var != null) {
                f1Var.f3995p = false;
            }
        }
    }

    public final float[] h(float f3, float f10) {
        s0 s0Var;
        RoundFrameLayout roundFrameLayout = this.f3842y;
        float[] fArr = this.K;
        if (roundFrameLayout == null || (s0Var = this.I) == null) {
            fArr[0] = f3;
            fArr[1] = f10;
            return fArr;
        }
        Rect rect = s0Var.f4116l;
        fArr[0] = f3 - rect.left;
        fArr[1] = f10 - rect.top;
        return fArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisibility(0);
        RoundFrameLayout roundFrameLayout = this.x;
        if (roundFrameLayout == null || this.I == null) {
            return;
        }
        roundFrameLayout.setVisibility(8);
        this.D.r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
        a2.k kVar = this.c;
        if (kVar != null) {
            removeCallbacks(kVar);
            this.c = null;
        }
        b bVar = this.D;
        if (bVar != null) {
            bVar.v();
        }
        this.x.setFocusable(false);
        this.x.setClickable(false);
        this.x.setOnClickListener(null);
        a(this.x, true);
        b(this.f3842y, false);
        this.f3839u = null;
        g();
        this.f3828b = null;
        b bVar2 = this.D;
        if (bVar2 != null) {
            bVar2.v();
            com.coui.appcompat.anim.ability.b bVar3 = bVar2.f3937a;
            if (bVar3 != null) {
                if (!bVar3.f10331v) {
                    bVar3.f10331v = true;
                    bVar3.n();
                }
                bVar2.f3937a = null;
            }
            com.coui.appcompat.anim.ability.b bVar4 = bVar2.f3938b;
            if (bVar4 != null) {
                if (!bVar4.f10331v) {
                    bVar4.f10331v = true;
                    bVar4.n();
                }
                bVar2.f3938b = null;
            }
            bVar2.c = null;
            bVar2.f3941g = null;
            bVar2.d = null;
            bVar2.f3939e = null;
            bVar2.f3940f = null;
            bVar2.f3949o = null;
            bVar2.f3950p = null;
            bVar2.f3951q = null;
            bVar2.f3948n = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (L && this.I != null) {
            RoundFrameLayout roundFrameLayout = this.x;
            if (roundFrameLayout != null) {
                roundFrameLayout.setAlpha(0.2f);
            }
            RoundFrameLayout roundFrameLayout2 = this.f3842y;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setAlpha(0.2f);
            }
            Paint paint = this.H;
            paint.setColor(Color.parseColor("#33FF0000"));
            canvas.save();
            s0 s0Var = this.I;
            Rect rect = this.J;
            s0Var.Z(rect);
            canvas.clipOutRect(rect);
            canvas.drawRect(this.I.f4112h, paint);
            canvas.restore();
            paint.setColor(Color.parseColor("#330000FF"));
            canvas.save();
            rect.set(this.I.f4113i);
            canvas.clipOutRect(rect);
            this.I.Y(rect);
            canvas.drawRect(rect, paint);
            canvas.restore();
            paint.setColor(Color.parseColor("#3300FF00"));
            rect.set(this.I.f4113i);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33FF00FF"));
            rect.set(this.I.f4114j);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33FFFF00"));
            rect.set(this.I.f4118n);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#3300FFFF"));
            rect.set(this.I.f4115k);
            canvas.drawRect(rect, paint);
            paint.setColor(Color.parseColor("#33000000"));
            rect.set(this.I.f4116l);
            canvas.drawRect(rect, paint);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        RoundFrameLayout roundFrameLayout = this.x;
        if (roundFrameLayout != null) {
            Rect rect = this.I.f4114j;
            roundFrameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
        RoundFrameLayout roundFrameLayout2 = this.f3842y;
        if (roundFrameLayout2 != null) {
            Rect rect2 = this.I.f4116l;
            roundFrameLayout2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        RoundFrameLayout roundFrameLayout = this.x;
        if (roundFrameLayout != null) {
            roundFrameLayout.measure(View.MeasureSpec.makeMeasureSpec(this.f3843z, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A, 1073741824));
            b bVar = this.D;
            if (bVar != null) {
                bVar.l(this.f3843z, this.A);
            }
        }
        RoundFrameLayout roundFrameLayout2 = this.f3842y;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.measure(View.MeasureSpec.makeMeasureSpec(this.B, 1073741824), View.MeasureSpec.makeMeasureSpec(this.C, 1073741824));
            b bVar2 = this.D;
            if (bVar2 != null) {
                bVar2.o(this.B, this.C);
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i9), View.MeasureSpec.getSize(i10));
    }

    public void setDomain(s0 s0Var) {
        this.I = s0Var;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), this.I.f4112h.width())) {
            if (this.E == null) {
                this.E = new i1(getContext());
            }
            this.D = this.E;
        } else {
            if (this.F == null) {
                c0 c0Var = new c0();
                c0Var.f3959s = false;
                c0Var.f3960t = false;
                c0Var.f3961u = 0.0f;
                c0Var.f3962v = 0.0f;
                c0Var.f3963w = 0.9f;
                c0Var.x = 0.7f;
                this.F = c0Var;
            }
            this.D = this.F;
        }
        this.D.f3952r = this.I;
        invalidate();
    }

    public void setOnSubMenuStateChangedListener(o oVar) {
        this.G = oVar;
    }

    public void setRegionBasedLongPressDetector(f1 f1Var) {
        this.f3840v = f1Var;
    }
}
