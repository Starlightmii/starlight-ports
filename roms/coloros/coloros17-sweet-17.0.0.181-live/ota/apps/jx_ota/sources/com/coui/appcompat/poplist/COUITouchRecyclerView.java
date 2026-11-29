package com.coui.appcompat.poplist;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.graphics.OplusPathAdapter;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;

/* JADX INFO: loaded from: classes.dex */
public class COUITouchRecyclerView extends COUIRecyclerView {
    public static final boolean T;
    public static final int[] U;
    public boolean A;
    public View B;
    public boolean C;
    public View D;
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public g1.i O;
    public g1.j P;
    public v Q;
    public int R;
    public com.coui.appcompat.anim.ability.i S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3858b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f3864j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Path f3865p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f3866r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f3867s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public OplusPathAdapter f3868t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final s2.a f3869u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3870v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3871w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3872y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3873z;

    static {
        T = e2.a.f8630b || Log.isLoggable("COUITouchRecyclerView", 3);
        U = new int[]{R.attr.state_pressed, R.attr.state_enabled};
    }

    public COUITouchRecyclerView(Context context) {
        this(context, null);
    }

    private float getMaskSpringResponse() {
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (adapter instanceof m0) {
            m0 m0Var = (m0) adapter;
            int itemCount = m0Var.getItemCount();
            for (int i9 = 0; i9 < itemCount; i9++) {
                if (m0Var.getItemViewType(i9) == 0) {
                    return 0.2f;
                }
            }
        }
        return 0.15f;
    }

    public final boolean A(View view, int i9) {
        if (view == null) {
            return false;
        }
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (!(adapter instanceof m0)) {
            return true;
        }
        m0 m0Var = (m0) adapter;
        int itemViewType = m0Var.getItemViewType(i9);
        if (itemViewType == 4 || itemViewType == 3) {
            return false;
        }
        m0Var.e(i9);
        return true;
    }

    public final void B() {
        this.f3869u.setState(U);
    }

    public final boolean C(int i9) {
        o0 o0VarE;
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (!(adapter instanceof m0)) {
            return true;
        }
        m0 m0Var = (m0) adapter;
        return m0Var.getItemViewType(i9) != 5 || (o0VarE = m0Var.e(i9)) == null || o0VarE.f4105k;
    }

    public final void D(Rect rect, float f3) {
        Rect rect2 = this.f3863i;
        rect2.set(rect);
        this.I = f3;
        if (rect.height() == this.c * 2.0f && f3 == this.d) {
            this.L = 1.0f;
        } else {
            this.L = 3.0f;
        }
        F();
        this.f3869u.setBounds(rect2);
    }

    public final void E() {
        if (this.Q != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.Q);
            }
            this.Q = null;
        }
    }

    public final void F() {
        Rect rect = this.f3863i;
        boolean zIsEmpty = rect.isEmpty();
        Path path = this.f3865p;
        if (zIsEmpty) {
            path.reset();
            this.f3869u.f12933v = null;
            return;
        }
        RectF rectF = this.f3864j;
        rectF.set(rect);
        float f3 = this.I;
        float f10 = this.L;
        path.reset();
        if (!rectF.isEmpty()) {
            if (o9.e.A() && o9.e.B() && b3.d.b(b3.d.f2616a)) {
                int iT = o9.e.t();
                if (iT == 1) {
                    if (this.f3868t == null) {
                        this.f3868t = new OplusPathAdapter(path, 1);
                    }
                    if (s4.a.t() > 37) {
                        this.f3868t.addSmoothRoundRect(rectF, f3, f3, f10, Path.Direction.CCW);
                    } else {
                        this.f3868t.addSmoothRoundRect(rectF, f3, f3, Path.Direction.CCW);
                    }
                } else if (iT == 0) {
                    u4.d.I(path, rectF, f3, true, true, true, true);
                } else {
                    path.addRoundRect(rectF, f3, f3, Path.Direction.CCW);
                }
            } else {
                path.addRoundRect(rectF, f3, f3, Path.Direction.CCW);
            }
        }
        this.f3869u.f12933v = path;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f3869u != null) {
            Rect rect = this.f3863i;
            if (!rect.isEmpty() || this.f3873z) {
                this.f3869u.setBounds(rect);
                this.f3869u.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int childAdapterPosition;
        boolean z10;
        int i9;
        View view;
        int itemViewType;
        if (!this.f3870v) {
            return false;
        }
        if (!this.f3871w && motionEvent.getActionMasked() == 2) {
            return true;
        }
        boolean z11 = (canScrollVertically(1) || canScrollVertically(-1)) ? false : true;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        boolean z12 = T;
        if (z12) {
            Log.d("COUITouchRecyclerView", "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        if (actionMasked == 0) {
            this.E = y6;
            this.f3872y = d1.a.a(getContext());
            if (getScrollY() == 0 && getScrollX() == 0) {
                View viewFindChildViewUnder = findChildViewUnder(x, y6);
                if (viewFindChildViewUnder != null && (childAdapterPosition = getChildAdapterPosition(viewFindChildViewUnder)) != -1 && A(viewFindChildViewUnder, childAdapterPosition)) {
                    this.B = viewFindChildViewUnder;
                    this.C = true;
                    this.H = childAdapterPosition;
                    if (viewFindChildViewUnder.isEnabled()) {
                        if (this.A) {
                            this.f3863i.setEmpty();
                            this.D = null;
                            this.G = -1;
                            F();
                            this.A = false;
                        }
                        if (C(childAdapterPosition)) {
                            w(viewFindChildViewUnder, childAdapterPosition);
                        }
                    }
                }
            } else {
                y(true);
                this.B = null;
            }
        } else if (actionMasked == 1) {
            boolean z13 = (getScrollY() == 0 && getScrollX() == 0) ? false : true;
            View view2 = this.B;
            if (((view2 != null && !this.f3872y) || this.F == 0) && !z13) {
                boolean z14 = this.C;
                super.dispatchTouchEvent(motionEvent);
                if (view2 != null) {
                    int childAdapterPosition2 = getChildAdapterPosition(view2);
                    if (z12) {
                        Log.d("COUITouchRecyclerView", "ACTION_UP: position=" + childAdapterPosition2);
                    }
                    if (childAdapterPosition2 != -1) {
                        view2.cancelLongPress();
                        if ((!z14 && view2.isClickable()) || (z14 && !view2.isEnabled())) {
                            view2.performClick();
                        }
                    }
                }
                y(true);
                this.B = null;
                this.C = false;
                this.H = -1;
                this.F = actionMasked;
                return true;
            }
            y(true);
            this.B = null;
            this.H = -1;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                y(true);
                x(motionEvent);
                this.B = null;
                this.H = -1;
            } else if (actionMasked == 5) {
                this.F = actionMasked;
                y(true);
                x(motionEvent);
                this.H = -1;
            }
        } else if (getScrollY() == 0 && getScrollX() == 0) {
            int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (this.B == null || z11 || Math.abs(y6 - this.E) <= scaledTouchSlop) {
                View viewFindChildViewUnder2 = findChildViewUnder(x, y6);
                int childAdapterPosition3 = viewFindChildViewUnder2 != null ? getChildAdapterPosition(viewFindChildViewUnder2) : -1;
                androidx.recyclerview.widget.t0 adapter = getAdapter();
                boolean z15 = childAdapterPosition3 != -1 && (adapter instanceof m0) && ((itemViewType = adapter.getItemViewType(childAdapterPosition3)) == 4 || itemViewType == 3);
                if (childAdapterPosition3 == -1 && (i9 = this.G) != -1 && (adapter instanceof m0) && adapter.getItemViewType(i9) == 0 && (view = this.D) != null) {
                    int top = view.getTop();
                    int bottom = this.D.getBottom();
                    if (y6 < top || y6 > bottom) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                if (!z15) {
                    if ((childAdapterPosition3 != -1 || z10) && motionEvent.getPointerCount() <= 1 && !this.f3872y) {
                        boolean z16 = childAdapterPosition3 != this.H;
                        if (childAdapterPosition3 != -1 && z11 && z16 && viewFindChildViewUnder2 != null && A(viewFindChildViewUnder2, childAdapterPosition3)) {
                            x(motionEvent);
                            if (viewFindChildViewUnder2.isEnabled() && C(childAdapterPosition3)) {
                                w(viewFindChildViewUnder2, childAdapterPosition3);
                                if (this.x) {
                                    performHapticFeedback(302);
                                }
                                this.C = false;
                                this.B = viewFindChildViewUnder2;
                            } else if (viewFindChildViewUnder2.isEnabled()) {
                                y(true);
                                this.C = false;
                                this.B = viewFindChildViewUnder2;
                            } else {
                                y(true);
                            }
                            this.H = childAdapterPosition3;
                        }
                    } else {
                        this.F = actionMasked;
                        g1.i iVar = this.O;
                        if (iVar == null || !iVar.f9042i || this.f3873z) {
                            y(true);
                        } else {
                            this.f3873z = true;
                            this.f3869u.e();
                            this.D = null;
                            this.G = -1;
                        }
                        x(motionEvent);
                        this.H = -1;
                    }
                }
            } else {
                y(true);
                x(motionEvent);
                this.B = null;
                this.H = -1;
            }
        } else {
            y(true);
            x(motionEvent);
            this.B = null;
            this.H = -1;
        }
        this.F = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    public s2.a getSharedMaskDrawable() {
        return this.f3869u;
    }

    public float getSharedMaskPressProgress() {
        s2.a aVar = this.f3869u;
        if (aVar == null) {
            return 0.0f;
        }
        return aVar.f12922e.f12962e / 10000.0f;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable == this.f3869u) {
            Rect rect = this.f3863i;
            if (rect.isEmpty()) {
                return;
            }
            invalidate(rect);
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l2.c cOUIScrollDelegate = getCOUIScrollDelegate();
        int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
        int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
        int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
        int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
        Context context = getCOUIScrollableView().getContext();
        int i9 = R$color.coui_scrollbar_color;
        int iA = r.d.a(context, i9);
        int iA2 = r.d.a(getCOUIScrollableView().getContext(), i9);
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iA2);
        float f3 = dimensionPixelSize / 2.0f;
        gradientDrawable.setCornerRadius(f3);
        int[] iArr = l2.c.f11318k;
        int i10 = this.f3862h;
        stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize4, i10, dimensionPixelSize4, i10));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(iA);
        gradientDrawable2.setCornerRadius(f3);
        stateListDrawable.addState(l2.c.f11319l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize3, i10, dimensionPixelSize3, i10));
        setNewCOUIScrollDelegate(new l2.c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable));
        if (cOUIScrollDelegate != null) {
            cOUIScrollDelegate.f11320a = null;
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        E();
        this.R = -1;
        this.S = null;
        this.A = false;
        g1.i iVar = this.O;
        if (iVar == null || !iVar.f9042i) {
            return;
        }
        iVar.c();
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || (getScrollY() == 0 && getScrollX() == 0)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.x = z10;
    }

    public final void w(View view, int i9) {
        boolean z10 = this.f3873z;
        this.f3873z = false;
        int i10 = this.G;
        this.D = view;
        this.G = i9;
        Rect rect = this.f3867s;
        float[] fArr = this.f3857a;
        if (z(view, i9, rect, fArr)) {
            float f3 = fArr[0];
            Rect rect2 = this.f3863i;
            if (z10) {
                rect2.setEmpty();
            }
            boolean z11 = i9 == i10;
            boolean zEquals = rect2.equals(rect);
            if (rect2.isEmpty()) {
                D(rect, f3);
                B();
                this.f3869u.f();
                return;
            }
            if (z11 && zEquals) {
                B();
                this.f3869u.f();
                return;
            }
            boolean z12 = T;
            if (rect == null) {
                if (z12) {
                    Log.w("COUITouchRecyclerView", "startSharedMaskAnim: start or end is null");
                    return;
                }
                return;
            }
            if (rect2.equals(rect)) {
                D(rect, f3);
                return;
            }
            this.f3866r.set(rect2);
            rect.set(rect);
            this.J = this.I;
            this.M = this.L;
            this.K = f3;
            if (rect.height() == this.c * 2.0f && this.K == this.d) {
                this.N = 1.0f;
            } else {
                this.N = 3.0f;
            }
            B();
            if (!this.f3873z) {
                this.f3869u.f();
            }
            if (this.O == null) {
                g1.j jVar = new g1.j();
                this.P = jVar;
                jVar.a(0.0f);
                this.P.b(getMaskSpringResponse());
                g1.i iVar = new g1.i(new androidx.dynamicanimation.animation.h(0.0f));
                this.O = iVar;
                iVar.x = this.P;
                iVar.b(new com.coui.appcompat.anim.ability.r(this, 1));
                this.O.a(new androidx.recyclerview.widget.f(this, 2));
            }
            if (this.P != null) {
                this.P.b(getMaskSpringResponse());
            }
            float f10 = (rect2.left + rect2.right) / 2.0f;
            float fSqrt = (float) Math.sqrt(Math.pow(((rect.top + rect.bottom) / 2.0f) - ((rect2.top + rect2.bottom) / 2.0f), 2.0d) + Math.pow(((rect.left + rect.right) / 2.0f) - f10, 2.0d));
            if (z12) {
                Log.d("COUITouchRecyclerView", "startSharedMaskAnim: start=" + rect2 + ", end=" + rect + ", distance=" + fSqrt + ", startCornerRadius=" + this.J + ", targetCornerRadius=" + f3);
            }
            if (fSqrt <= 0.0f) {
                D(rect, f3);
            } else {
                this.O.j(0.0f);
                this.O.k(fSqrt);
            }
        }
    }

    public final void x(MotionEvent motionEvent) {
        int childAdapterPosition;
        View view;
        View view2 = this.B;
        if (view2 != null && (childAdapterPosition = getChildAdapterPosition(view2)) != -1 && (view = this.B) != null && view.isEnabled() && A(view, childAdapterPosition)) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            this.B.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        this.B = null;
    }

    public final void y(boolean z10) {
        s2.a aVar = this.f3869u;
        if (aVar == null) {
            return;
        }
        boolean zJ = aVar.f12967a.j(1);
        boolean zJ2 = this.f3869u.f12967a.j(R.attr.state_hovered);
        if (zJ || zJ2) {
            if (T) {
                Log.d("COUITouchRecyclerView", "clearSharedMask: State is locked (touchEntered=" + zJ + ", hovered=" + zJ2 + "), skip clearing");
                return;
            }
            return;
        }
        E();
        this.R = -1;
        this.S = null;
        this.A = false;
        g1.i iVar = this.O;
        Rect rect = this.f3863i;
        if (iVar != null && iVar.f9042i && !this.f3873z && !z10) {
            iVar.c();
            if (!rect.isEmpty()) {
                this.f3869u.setBounds(rect);
            }
        }
        if (z10) {
            this.f3873z = true;
            this.f3869u.e();
            this.D = null;
            this.G = -1;
        } else {
            this.f3873z = false;
            this.f3869u.setState(new int[0]);
            this.f3869u.e();
            this.D = null;
            this.G = -1;
            rect.setEmpty();
        }
        invalidate();
    }

    public final boolean z(View view, int i9, Rect rect, float[] fArr) {
        int i10;
        o0 o0VarE;
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        Rect rect2 = this.f3866r;
        rect2.set(left, top, right, bottom);
        if (rect2.isEmpty()) {
            return false;
        }
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        boolean z10 = adapter instanceof m0;
        boolean z11 = z10 && ((m0) adapter).getItemViewType(i9) == 0;
        boolean z12 = z11 && z10 && (o0VarE = ((m0) adapter).e(i9)) != null && TextUtils.isEmpty(o0VarE.f4102h);
        if (!z11) {
            int i11 = rect2.left;
            int i12 = this.f3858b;
            rect.set(new Rect(i11 + i12, rect2.top, rect2.right - i12, rect2.bottom));
        } else if (z12) {
            rect.set(rect2.left, rect2.top, rect2.right, Math.min(rect2.bottom, rect2.top + this.f3861g));
        } else {
            rect.set(rect2);
        }
        if (z11) {
            i10 = z12 ? this.f3859e : this.f3860f;
        } else {
            i10 = this.d;
        }
        fArr[0] = i10;
        return true;
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        int iA;
        int i10;
        super(context, attributeSet, i9);
        this.f3857a = new float[1];
        this.f3863i = new Rect();
        this.f3864j = new RectF();
        this.f3865p = new Path();
        this.f3866r = new Rect();
        this.f3867s = new Rect();
        this.f3870v = true;
        this.f3871w = true;
        this.x = true;
        this.f3873z = false;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.R = -1;
        this.L = a8.e.z(com.support.poplist.R$dimen.coui_popup_list_window_shared_mask_smooth_round_corner_weight, context);
        this.f3858b = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_mask_margin_horizontal);
        Resources resources = context.getResources();
        int i11 = com.support.poplist.R$dimen.coui_popup_list_window_vertical_mask_radius;
        this.c = resources.getDimensionPixelSize(i11);
        this.f3862h = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_scrollbar_vertical_padding_new);
        if (s4.a.t() > 37 && b3.d.b(b3.d.f2616a)) {
            this.d = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_vertical_mask_radius_16_1);
        } else {
            this.d = context.getResources().getDimensionPixelSize(i11);
        }
        if (s4.a.t() > 37 && b3.d.b(b3.d.f2616a)) {
            this.f3859e = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_icon_only_16_1);
        } else {
            this.f3859e = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_icon_only);
        }
        if (s4.a.t() > 37 && b3.d.b(b3.d.f2616a)) {
            this.f3860f = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_with_text_16_1);
        } else {
            this.f3860f = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_with_text);
        }
        this.f3861g = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        s2.a aVar = new s2.a(context, 0);
        this.f3869u = aVar;
        aVar.f12927j = false;
        aVar.f12928p = false;
        if (com.coui.appcompat.g.b(context)) {
            if (a8.e.F(context)) {
                i10 = com.support.appcompat.R$color.coui_color_hover_dark;
            } else {
                i10 = com.support.appcompat.R$color.coui_color_hover_light;
            }
            iA = r.d.a(context, i10);
        } else {
            iA = r.d.a(context, com.support.appcompat.R$color.coui_color_hover);
        }
        this.f3869u.i(iA);
        this.f3869u.setCallback(this);
        setDefaultFocusHighlightEnabled(false);
        getViewTreeObserver().addOnGlobalLayoutListener(new u(this, 0));
    }
}
