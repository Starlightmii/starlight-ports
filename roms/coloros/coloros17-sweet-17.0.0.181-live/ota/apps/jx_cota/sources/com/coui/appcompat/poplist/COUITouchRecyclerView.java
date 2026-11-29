package com.coui.appcompat.poplist;

import a8.t;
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
import androidx.recyclerview.widget.p0;
import b4.j;
import b5.b;
import com.oplus.graphics.OplusPathAdapter;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import e5.c;
import l5.a;
import n6.k;
import pa.d;
import v5.f;
import w7.e;
import x4.d0;
import x4.f0;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public class COUITouchRecyclerView extends COUIRecyclerView {
    public static final boolean L;
    public static final int[] M;
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public h G;
    public i H;
    public k I;
    public int J;
    public e K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3438c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f3443i;
    public final RectF j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f3444k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f3445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f3446m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OplusPathAdapter f3447n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f3448o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3452s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3453t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3454u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f3455v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f3456w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3457x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3458y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3459z;

    static {
        L = w4.a.f10032b || Log.isLoggable("COUITouchRecyclerView", 3);
        M = new int[]{R.attr.state_pressed, R.attr.state_enabled};
    }

    public COUITouchRecyclerView(Context context) {
        this(context, null);
    }

    private float getMaskSpringResponse() {
        p0 adapter = getAdapter();
        if (!(adapter instanceof d0)) {
            return 0.15f;
        }
        d0 d0Var = (d0) adapter;
        int itemCount = d0Var.getItemCount();
        for (int i7 = 0; i7 < itemCount; i7++) {
            if (d0Var.getItemViewType(i7) == 0) {
                return 0.2f;
            }
        }
        return 0.15f;
    }

    public final void A(RectF rectF, float f2, float f10) {
        Path path = this.f3444k;
        path.reset();
        if (rectF.isEmpty()) {
            return;
        }
        if (!ra.i.g() || !ra.i.h() || !f.c(v5.a.MID_END)) {
            path.addRoundRect(rectF, f2, f2, Path.Direction.CCW);
            return;
        }
        int iB = ra.i.b();
        if (iB != 1) {
            if (iB == 0) {
                b.b(path, rectF, f2, true, true, true, true);
                return;
            } else {
                path.addRoundRect(rectF, f2, f2, Path.Direction.CCW);
                return;
            }
        }
        if (this.f3447n == null) {
            this.f3447n = new OplusPathAdapter(path, 1);
        }
        if (d.l() > 37) {
            this.f3447n.addSmoothRoundRect(rectF, f2, f2, f10, Path.Direction.CCW);
        } else {
            this.f3447n.addSmoothRoundRect(rectF, f2, f2, Path.Direction.CCW);
        }
    }

    public final void B(Rect rect, float f2) {
        Rect rect2 = this.f3443i;
        rect2.set(rect);
        this.A = f2;
        if (rect.height() == this.f3438c * 2.0f && f2 == this.d) {
            this.D = 1.0f;
        } else {
            this.D = 3.0f;
        }
        D();
        this.f3448o.setBounds(rect2);
    }

    public final void C() {
        if (this.I != null) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.I);
            }
            this.I = null;
        }
    }

    public final void D() {
        Rect rect = this.f3443i;
        boolean zIsEmpty = rect.isEmpty();
        Path path = this.f3444k;
        if (zIsEmpty) {
            path.reset();
            this.f3448o.f6964p = null;
        } else {
            RectF rectF = this.j;
            rectF.set(rect);
            A(rectF, this.A, this.D);
            this.f3448o.f6964p = path;
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f3448o != null) {
            Rect rect = this.f3443i;
            if (!rect.isEmpty() || this.f3453t) {
                this.f3448o.setBounds(rect);
                this.f3448o.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int childAdapterPosition;
        boolean z10;
        int i7;
        View view;
        int itemViewType;
        if (!this.f3449p) {
            return false;
        }
        if (!this.f3450q && motionEvent.getActionMasked() == 2) {
            return true;
        }
        boolean z11 = (canScrollVertically(1) || canScrollVertically(-1)) ? false : true;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        boolean z12 = L;
        if (z12) {
            Log.d("COUITouchRecyclerView", "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        if (actionMasked == 0) {
            this.f3457x = y5;
            this.f3452s = v3.a.a(getContext());
            if (getScrollY() == 0 && getScrollX() == 0) {
                View viewFindChildViewUnder = findChildViewUnder(x5, y5);
                if (viewFindChildViewUnder != null && (childAdapterPosition = getChildAdapterPosition(viewFindChildViewUnder)) != -1 && v(viewFindChildViewUnder, childAdapterPosition)) {
                    this.f3455v = viewFindChildViewUnder;
                    if (this.f3454u) {
                        this.f3443i.setEmpty();
                        this.f3456w = null;
                        this.f3459z = -1;
                        D();
                        this.f3454u = false;
                    }
                    u(viewFindChildViewUnder, childAdapterPosition);
                }
            } else {
                x(true);
                this.f3455v = null;
            }
        } else if (actionMasked == 1) {
            boolean z13 = (getScrollY() == 0 && getScrollX() == 0) ? false : true;
            View view2 = this.f3455v;
            if (((view2 != null && !this.f3452s) || this.f3458y == 0) && !z13) {
                if (view2 != null) {
                    int childAdapterPosition2 = getChildAdapterPosition(view2);
                    if (z12) {
                        Log.d("COUITouchRecyclerView", "ACTION_UP: position=" + childAdapterPosition2);
                    }
                    if (childAdapterPosition2 != -1) {
                        this.f3455v.cancelLongPress();
                        if (this.f3455v.isClickable() && this.f3455v.isEnabled()) {
                            this.f3455v.performClick();
                        }
                    }
                }
                x(true);
                this.f3455v = null;
                this.f3458y = actionMasked;
                return false;
            }
            x(true);
            this.f3455v = null;
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                x(true);
                w(motionEvent);
                this.f3455v = null;
            } else if (actionMasked == 5) {
                this.f3458y = actionMasked;
                x(true);
                w(motionEvent);
            }
        } else if (getScrollY() == 0 && getScrollX() == 0) {
            int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
            if (this.f3455v == null || z11 || Math.abs(y5 - this.f3457x) <= scaledTouchSlop) {
                View viewFindChildViewUnder2 = findChildViewUnder(x5, y5);
                int childAdapterPosition3 = viewFindChildViewUnder2 != null ? getChildAdapterPosition(viewFindChildViewUnder2) : -1;
                p0 adapter = getAdapter();
                boolean z14 = childAdapterPosition3 != -1 && (adapter instanceof d0) && ((itemViewType = adapter.getItemViewType(childAdapterPosition3)) == 4 || itemViewType == 3);
                if (childAdapterPosition3 == -1 && (i7 = this.f3459z) != -1 && (adapter instanceof d0) && adapter.getItemViewType(i7) == 0 && (view = this.f3456w) != null) {
                    int top = view.getTop();
                    int bottom = this.f3456w.getBottom();
                    if (y5 < top || y5 > bottom) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                if (!z14) {
                    if ((childAdapterPosition3 != -1 || z10) && motionEvent.getPointerCount() <= 1 && !this.f3452s) {
                        boolean z15 = childAdapterPosition3 != this.f3459z;
                        if (childAdapterPosition3 != -1 && z11 && z15 && viewFindChildViewUnder2 != null && v(viewFindChildViewUnder2, childAdapterPosition3)) {
                            w(motionEvent);
                            u(viewFindChildViewUnder2, childAdapterPosition3);
                            if (this.f3451r) {
                                performHapticFeedback(302);
                            }
                            this.f3455v = viewFindChildViewUnder2;
                        }
                    } else {
                        this.f3458y = actionMasked;
                        h hVar = this.G;
                        if (hVar == null || !hVar.f10770h || this.f3453t) {
                            x(true);
                        } else {
                            this.f3453t = true;
                            this.f3448o.e();
                            this.f3456w = null;
                            this.f3459z = -1;
                        }
                        w(motionEvent);
                    }
                }
            } else {
                x(true);
                w(motionEvent);
                this.f3455v = null;
            }
        } else {
            x(true);
            w(motionEvent);
            this.f3455v = null;
        }
        this.f3458y = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    public a getSharedMaskDrawable() {
        return this.f3448o;
    }

    public float getSharedMaskPressProgress() {
        a aVar = this.f3448o;
        if (aVar == null) {
            return 0.0f;
        }
        return aVar.f6954e.f6996e / 10000.0f;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable == this.f3448o) {
            Rect rect = this.f3443i;
            if (rect.isEmpty()) {
                return;
            }
            invalidate(rect);
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cOUIScrollDelegate = getCOUIScrollDelegate();
        int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
        int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
        int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
        int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
        Context context = getCOUIScrollableView().getContext();
        int i7 = R$color.coui_scrollbar_color;
        int iA = y.b.a(context, i7);
        int iA2 = y.b.a(getCOUIScrollableView().getContext(), i7);
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iA2);
        float f2 = dimensionPixelSize / 2.0f;
        gradientDrawable.setCornerRadius(f2);
        int[] iArr = c.f5582k;
        int i10 = this.f3442h;
        stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize4, i10, dimensionPixelSize4, i10));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(iA);
        gradientDrawable2.setCornerRadius(f2);
        stateListDrawable.addState(c.f5583l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize3, i10, dimensionPixelSize3, i10));
        setNewCOUIScrollDelegate(new c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable));
        if (cOUIScrollDelegate != null) {
            cOUIScrollDelegate.f5584a = null;
        }
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C();
        this.J = -1;
        this.K = null;
        this.f3454u = false;
        h hVar = this.G;
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        hVar.c();
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || (getScrollY() == 0 && getScrollX() == 0)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.f3451r = z10;
    }

    public final void u(View view, int i7) {
        boolean z10 = this.f3453t;
        this.f3453t = false;
        int i10 = this.f3459z;
        this.f3456w = view;
        this.f3459z = i7;
        Rect rect = this.f3446m;
        float[] fArr = this.f3436a;
        if (y(view, i7, rect, fArr)) {
            float f2 = fArr[0];
            Rect rect2 = this.f3443i;
            if (z10) {
                rect2.setEmpty();
            }
            boolean z11 = i7 == i10;
            boolean zEquals = rect2.equals(rect);
            if (rect2.isEmpty()) {
                B(rect, f2);
                z();
                this.f3448o.f();
                return;
            }
            if (z11 && zEquals) {
                z();
                this.f3448o.f();
                return;
            }
            boolean z12 = L;
            if (rect == null) {
                if (z12) {
                    Log.w("COUITouchRecyclerView", "startSharedMaskAnim: start or end is null");
                    return;
                }
                return;
            }
            if (rect2.equals(rect)) {
                B(rect, f2);
                return;
            }
            this.f3445l.set(rect2);
            rect.set(rect);
            this.B = this.A;
            this.E = this.D;
            this.C = f2;
            if (rect.height() == this.f3438c * 2.0f && this.C == this.d) {
                this.F = 1.0f;
            } else {
                this.F = 3.0f;
            }
            z();
            if (!this.f3453t) {
                this.f3448o.f();
            }
            if (this.G == null) {
                i iVar = new i();
                this.H = iVar;
                iVar.a(0.0f);
                this.H.b(getMaskSpringResponse());
                h hVar = new h(new q0.h(0.0f));
                this.G = hVar;
                hVar.f10778y = this.H;
                hVar.b(new com.coui.appcompat.panel.a(4, this));
                this.G.a(new j(2, this));
            }
            if (this.H != null) {
                this.H.b(getMaskSpringResponse());
            }
            float f10 = (rect2.left + rect2.right) / 2.0f;
            float fSqrt = (float) Math.sqrt(Math.pow(((rect.top + rect.bottom) / 2.0f) - ((rect2.top + rect2.bottom) / 2.0f), 2.0d) + Math.pow(((rect.left + rect.right) / 2.0f) - f10, 2.0d));
            if (z12) {
                Log.d("COUITouchRecyclerView", "startSharedMaskAnim: start=" + rect2 + ", end=" + rect + ", distance=" + fSqrt + ", startCornerRadius=" + this.B + ", targetCornerRadius=" + f2);
            }
            if (fSqrt <= 0.0f) {
                B(rect, f2);
            } else {
                this.G.j(0.0f);
                this.G.k(fSqrt);
            }
        }
    }

    public final boolean v(View view, int i7) {
        if (view == null || !view.isEnabled()) {
            return false;
        }
        p0 adapter = getAdapter();
        if (adapter == null || !(adapter instanceof d0)) {
            return true;
        }
        d0 d0Var = (d0) adapter;
        int itemViewType = d0Var.getItemViewType(i7);
        if (itemViewType == 4 || itemViewType == 3) {
            return false;
        }
        d0Var.d(i7);
        return true;
    }

    public final void w(MotionEvent motionEvent) {
        int i7;
        View view = this.f3455v;
        if (view != null && (i7 = this.f3459z) != -1 && v(view, i7)) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            this.f3455v.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        this.f3455v = null;
    }

    public final void x(boolean z10) {
        a aVar = this.f3448o;
        if (aVar == null) {
            return;
        }
        boolean zI = aVar.f7001a.i(1);
        boolean zI2 = this.f3448o.f7001a.i(R.attr.state_hovered);
        if (zI || zI2) {
            if (L) {
                Log.d("COUITouchRecyclerView", "clearSharedMask: State is locked (touchEntered=" + zI + ", hovered=" + zI2 + "), skip clearing");
                return;
            }
            return;
        }
        C();
        this.J = -1;
        this.K = null;
        this.f3454u = false;
        h hVar = this.G;
        Rect rect = this.f3443i;
        if (hVar != null && hVar.f10770h && !this.f3453t && !z10) {
            hVar.c();
            if (!rect.isEmpty()) {
                this.f3448o.setBounds(rect);
            }
        }
        if (z10) {
            this.f3453t = true;
            this.f3448o.e();
            this.f3456w = null;
            this.f3459z = -1;
        } else {
            this.f3453t = false;
            this.f3448o.setState(new int[0]);
            this.f3448o.e();
            this.f3456w = null;
            this.f3459z = -1;
            rect.setEmpty();
        }
        invalidate();
    }

    public final boolean y(View view, int i7, Rect rect, float[] fArr) {
        int i10;
        f0 f0VarD;
        int left = view.getLeft();
        int top = view.getTop();
        int right = view.getRight();
        int bottom = view.getBottom();
        Rect rect2 = this.f3445l;
        rect2.set(left, top, right, bottom);
        if (rect2.isEmpty()) {
            return false;
        }
        p0 adapter = getAdapter();
        boolean z10 = adapter instanceof d0;
        boolean z11 = z10 && ((d0) adapter).getItemViewType(i7) == 0;
        boolean z12 = z11 && z10 && (f0VarD = ((d0) adapter).d(i7)) != null && TextUtils.isEmpty(f0VarD.f10534h);
        if (!z11) {
            int i11 = rect2.left;
            int i12 = this.f3437b;
            rect.set(new Rect(i11 + i12, rect2.top, rect2.right - i12, rect2.bottom));
        } else if (z12) {
            rect.set(rect2.left, rect2.top, rect2.right, Math.min(rect2.bottom, rect2.top + this.f3441g));
        } else {
            rect.set(rect2);
        }
        if (z11) {
            i10 = z12 ? this.f3439e : this.f3440f;
        } else {
            i10 = this.d;
        }
        fArr[0] = i10;
        return true;
    }

    public final void z() {
        this.f3448o.setState(M);
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITouchRecyclerView(Context context, AttributeSet attributeSet, int i7) {
        int i10;
        super(context, attributeSet, i7);
        this.f3436a = new float[1];
        this.f3443i = new Rect();
        this.j = new RectF();
        this.f3444k = new Path();
        this.f3445l = new Rect();
        this.f3446m = new Rect();
        this.f3449p = true;
        this.f3450q = true;
        this.f3451r = true;
        this.f3453t = false;
        this.f3458y = -1;
        this.f3459z = -1;
        this.J = -1;
        this.D = x1.j.h(context, com.support.poplist.R$dimen.coui_popup_list_window_shared_mask_smooth_round_corner_weight);
        this.f3437b = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_mask_margin_horizontal);
        Resources resources = context.getResources();
        int i11 = com.support.poplist.R$dimen.coui_popup_list_window_vertical_mask_radius;
        this.f3438c = resources.getDimensionPixelSize(i11);
        this.f3442h = context.getResources().getDimensionPixelOffset(com.support.poplist.R$dimen.coui_popup_list_window_scrollbar_vertical_padding_new);
        int iL = d.l();
        v5.a aVar = v5.a.MID_END;
        if (iL > 37 && f.c(aVar)) {
            this.d = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_vertical_mask_radius_16_1);
        } else {
            this.d = context.getResources().getDimensionPixelSize(i11);
        }
        if (d.l() > 37 && f.c(aVar)) {
            this.f3439e = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_icon_only_16_1);
        } else {
            this.f3439e = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_icon_only);
        }
        if (d.l() > 37 && f.c(aVar)) {
            this.f3440f = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_with_text_16_1);
        } else {
            this.f3440f = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_mask_radius_with_text);
        }
        this.f3441g = context.getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_horizontal_item_icon_only_height);
        a aVar2 = new a(context, 0);
        this.f3448o = aVar2;
        aVar2.j = false;
        aVar2.f6959k = false;
        if (x1.d.v(context)) {
            i10 = com.support.poplist.R$color.coui_popup_list_window_shared_mask_press_dark;
        } else {
            i10 = com.support.poplist.R$color.coui_popup_list_window_shared_mask_press_light;
        }
        this.f3448o.h(y.b.a(context, i10));
        this.f3448o.setCallback(this);
        setDefaultFocusHighlightEnabled(false);
        getViewTreeObserver().addOnGlobalLayoutListener(new t(2, this));
    }
}
