package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.coui.appcompat.list.COUIForegroundListView;
import com.support.poplist.R$dimen;
import com.support.scrollbar.R$color;
import e5.a;
import e5.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import l5.e;
import x4.o;
import x4.p;
import x4.u;
import y.b;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class COUITouchListView extends COUIForegroundListView implements a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final boolean f3419y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f3421i;
    public Rect j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f3426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f3427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f3428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f3433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final p f3434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3435x;

    static {
        f3419y = w4.a.f10032b || Log.isLoggable("COUITouchListView", 3);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, 0);
        new Paint();
        this.f3383f = 0.0f;
        a(context);
        this.f3422k = true;
        this.f3423l = true;
        this.f3424m = true;
        this.f3425n = true;
        this.f3429r = 0;
        this.f3430s = 0;
        this.f3432u = -1;
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_fade_edge_length));
        this.f3433v = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_scrollbar_vertical_padding);
        this.f3434w = new p(this);
        setOnScrollListener(new o(this));
        d();
        setDefaultFocusHighlightEnabled(false);
    }

    public static boolean b(View view) {
        return view != null && (view.getBackground() instanceof l5.a) && view.isEnabled();
    }

    @Override // android.view.View
    public final boolean awakenScrollBars() {
        c cVar = this.f3427p;
        if (cVar == null) {
            return super.awakenScrollBars();
        }
        cVar.a(2000L);
        return false;
    }

    public final void c(MotionEvent motionEvent, int i7) {
        View childAt = getChildAt(this.f3420h - getFirstVisiblePosition());
        if (b(childAt)) {
            e(childAt, motionEvent, 3);
            e eVar = ((l5.a) childAt.getBackground()).f7001a;
            eVar.d = 1;
            eVar.j(1, false);
            this.f3434w.a(i7, true);
        }
        this.f3420h = -1;
    }

    public final void d() {
        int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_wight);
        int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_min_height);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_top);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_bottom);
        int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_default_inset);
        int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_pressed_inset);
        Context context = getCOUIScrollableView().getContext();
        int i7 = R$color.coui_scrollbar_color;
        int iA = b.a(context, i7);
        int iA2 = b.a(getCOUIScrollableView().getContext(), i7);
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iA2);
        float f2 = dimensionPixelSize / 2.0f;
        gradientDrawable.setCornerRadius(f2);
        int[] iArr = c.f5582k;
        int i10 = this.f3433v;
        stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize4, i10, dimensionPixelSize4, i10));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(iA);
        gradientDrawable2.setCornerRadius(f2);
        stateListDrawable.addState(c.f5583l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize3, i10, dimensionPixelSize3, i10));
        this.f3427p = new c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c cVar = this.f3427p;
        if (cVar != null) {
            cVar.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f3422k) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt;
        if (!this.f3422k) {
            return false;
        }
        if (!this.f3423l && motionEvent.getActionMasked() == 2) {
            return true;
        }
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            this.f3425n = false;
        } else {
            this.f3425n = true;
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        if (f3419y) {
            Log.d("COUITouchListView", "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        p pVar = this.f3434w;
        if (actionMasked == 0) {
            this.f3431t = y5;
            this.f3435x = v3.a.a(getContext());
            int iPointToPosition = pointToPosition(x5, y5);
            this.f3420h = iPointToPosition;
            View childAt2 = getChildAt(iPointToPosition - getFirstVisiblePosition());
            this.f3428q = childAt2;
            if (b(childAt2)) {
                pVar.a(0, false);
                ((l5.a) this.f3428q.getBackground()).f();
            }
        } else if (actionMasked == 1) {
            int i7 = this.f3420h;
            if ((i7 != -1 && !this.f3435x) || this.f3432u == 0) {
                View childAt3 = getChildAt(i7 - getFirstVisiblePosition());
                if (childAt3 != null) {
                    w4.a.a("COUITouchListView", "target = " + childAt3 + " lastTouchTarget = " + this.f3420h + " item id at position = " + this.f3420h);
                    int i10 = this.f3420h;
                    performItemClick(childAt3, i10, getItemIdAtPosition(i10));
                    e(childAt3, motionEvent, 1);
                }
                pVar.a(0, true);
                this.f3420h = -1;
                this.f3432u = actionMasked;
                return false;
            }
            pVar.a(0, true);
            this.f3420h = -1;
        } else if (actionMasked == 2) {
            if (this.f3420h != -1 && !this.f3425n && Math.abs(y5 - this.f3431t) > ViewConfiguration.get(getContext()).getScaledTouchSlop() && b(this.f3428q)) {
                ((l5.a) this.f3428q.getBackground()).e();
                pVar.a(0, true);
                this.f3420h = -1;
            }
            int iPointToPosition2 = pointToPosition(x5, y5);
            if (iPointToPosition2 == -1 || motionEvent.getPointerCount() > 1 || this.f3435x) {
                this.f3432u = actionMasked;
                c(motionEvent, 0);
                return true;
            }
            if (iPointToPosition2 != this.f3420h) {
                int[] iArr = u.f10632t;
                if (iPointToPosition2 % 2 == 0 && this.f3425n && (childAt = getChildAt(iPointToPosition2 - getFirstVisiblePosition())) != null) {
                    c(motionEvent, b(childAt) ? iPointToPosition2 - this.f3420h : 0);
                    if (b(childAt)) {
                        e(childAt, motionEvent, 0);
                        e eVar = ((l5.a) childAt.getBackground()).f7001a;
                        eVar.d = 1;
                        eVar.j(1, true);
                        if (this.f3424m) {
                            performHapticFeedback(302);
                        }
                        this.f3420h = iPointToPosition2;
                        pVar.a(0, false);
                    }
                }
            }
        } else if (actionMasked == 3) {
            c(motionEvent, 0);
        } else if (actionMasked == 5) {
            this.f3432u = actionMasked;
            c(motionEvent, 0);
            return true;
        }
        this.f3432u = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(View view, MotionEvent motionEvent, int i7) {
        this.f3421i = new Rect();
        this.j = new Rect();
        getChildVisibleRect(view, this.f3421i, null);
        getLocalVisibleRect(this.j);
        Rect rect = this.f3421i;
        int i10 = rect.left;
        Rect rect2 = this.j;
        int i11 = i10 - rect2.left;
        int i12 = rect.top - rect2.top;
        int x5 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setSource(-1);
        motionEventObtain.setLocation(x5 - i11, y5 - i12);
        motionEventObtain.setAction(i7);
        view.dispatchTouchEvent(motionEventObtain);
    }

    public c getCOUIScrollDelegate() {
        return this.f3427p;
    }

    @Override // e5.a
    public View getCOUIScrollableView() {
        return this;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cVar = this.f3427p;
        if (cVar != null) {
            cVar.c();
        } else {
            d();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f3427p;
        if (cVar != null) {
            cVar.f5584a = null;
            this.f3427p = null;
        }
        Iterator it = this.f3434w.f10591b.entrySet().iterator();
        while (it.hasNext()) {
            ((h) ((Map.Entry) it.next()).getValue()).c();
            it.remove();
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        c cVar = this.f3427p;
        if (cVar != null) {
            if (motionEvent.getActionMasked() == 0 ? cVar.d(motionEvent) : false) {
                return true;
            }
        }
        if (this.f3425n) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        c cVar = this.f3427p;
        if (cVar == null || !cVar.d(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        c cVar = this.f3427p;
        if (cVar != null) {
            cVar.e(i7);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        c cVar = this.f3427p;
        if (cVar == null || i7 != 0) {
            return;
        }
        cVar.c();
    }

    public void setForceStopDividerAnimation(boolean z10) {
        this.f3434w.d = z10;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.f3424m = z10;
    }

    public void setNewCOUIScrollDelegate(c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("setNewFastScrollDelegate must NOT be NULL.");
        }
        this.f3427p = cVar;
        cVar.c();
    }

    @Override // e5.a
    public final int superComputeVerticalScrollOffset() {
        return this.f3430s;
    }

    @Override // e5.a
    public final int superComputeVerticalScrollRange() {
        return this.f3429r;
    }

    @Override // e5.a
    public final void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUITouchListView(Context context) {
        this(context, null);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
