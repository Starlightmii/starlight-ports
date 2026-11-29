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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class COUITouchListView extends COUIForegroundListView implements l2.a {
    public static final boolean E;
    public int A;
    public final int B;
    public final t C;
    public boolean D;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f3846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f3847j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3848p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3851t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f3852u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l2.c f3853v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f3854w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3855y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3856z;

    static {
        E = e2.a.f8630b || Log.isLoggable("COUITouchListView", 3);
    }

    public COUITouchListView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9, 0);
        new Paint();
        this.f3819f = 0.0f;
        a(context);
        this.f3848p = true;
        this.f3849r = true;
        this.f3850s = true;
        this.f3851t = true;
        this.x = 0;
        this.f3855y = 0;
        this.A = -1;
        setVerticalFadingEdgeEnabled(true);
        setFadingEdgeLength(context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_fade_edge_length));
        this.B = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_scrollbar_vertical_padding);
        this.C = new t(this);
        setOnScrollListener(new r(this));
        d();
        setDefaultFocusHighlightEnabled(false);
    }

    public static boolean b(View view) {
        return view != null && (view.getBackground() instanceof s2.a) && view.isEnabled();
    }

    @Override // android.view.View
    public final boolean awakenScrollBars() {
        l2.c cVar = this.f3853v;
        if (cVar == null) {
            return super.awakenScrollBars();
        }
        cVar.a(2000L);
        return false;
    }

    public final void c(MotionEvent motionEvent, int i9) {
        View childAt = getChildAt(this.f3845h - getFirstVisiblePosition());
        if (b(childAt)) {
            e(childAt, motionEvent, 3);
            s2.e eVar = ((s2.a) childAt.getBackground()).f12967a;
            eVar.d = 1;
            eVar.k(1, false);
            this.C.a(i9, true);
        }
        this.f3845h = -1;
    }

    public final void d() {
        int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_wight);
        int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_min_height);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_top);
        getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_margin_bottom);
        int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_default_inset);
        int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(com.support.scrollbar.R$dimen.coui_scrollbar_drawable_pressed_inset);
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
        int i10 = this.B;
        stateListDrawable.addState(iArr, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize4, i10, dimensionPixelSize4, i10));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(iA);
        gradientDrawable2.setCornerRadius(f3);
        stateListDrawable.addState(l2.c.f11319l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize3, i10, dimensionPixelSize3, i10));
        this.f3853v = new l2.c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l2.c cVar = this.f3853v;
        if (cVar != null) {
            cVar.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f3848p) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt;
        if (!this.f3848p) {
            return false;
        }
        if (!this.f3849r && motionEvent.getActionMasked() == 2) {
            return true;
        }
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            this.f3851t = false;
        } else {
            this.f3851t = true;
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (E) {
            Log.d("COUITouchListView", "dispatchTouchEvent actionMasked:" + MotionEvent.actionToString(actionMasked) + ",actionIndex:" + actionIndex + ",getPointerCount:" + motionEvent.getPointerCount());
        }
        t tVar = this.C;
        if (actionMasked == 0) {
            this.f3856z = y6;
            this.D = d1.a.a(getContext());
            int iPointToPosition = pointToPosition(x, y6);
            this.f3845h = iPointToPosition;
            View childAt2 = getChildAt(iPointToPosition - getFirstVisiblePosition());
            this.f3854w = childAt2;
            if (b(childAt2)) {
                tVar.a(0, false);
                ((s2.a) this.f3854w.getBackground()).f();
            }
        } else if (actionMasked == 1) {
            int i9 = this.f3845h;
            if ((i9 != -1 && !this.D) || this.A == 0) {
                View childAt3 = getChildAt(i9 - getFirstVisiblePosition());
                if (childAt3 != null) {
                    e2.a.a("COUITouchListView", "target = " + childAt3 + " lastTouchTarget = " + this.f3845h + " item id at position = " + this.f3845h);
                    int i10 = this.f3845h;
                    performItemClick(childAt3, i10, getItemIdAtPosition(i10));
                    e(childAt3, motionEvent, 1);
                }
                tVar.a(0, true);
                this.f3845h = -1;
                this.A = actionMasked;
                return false;
            }
            tVar.a(0, true);
            this.f3845h = -1;
        } else if (actionMasked == 2) {
            if (this.f3845h != -1 && !this.f3851t && Math.abs(y6 - this.f3856z) > ViewConfiguration.get(getContext()).getScaledTouchSlop() && b(this.f3854w)) {
                ((s2.a) this.f3854w.getBackground()).e();
                tVar.a(0, true);
                this.f3845h = -1;
            }
            int iPointToPosition2 = pointToPosition(x, y6);
            if (iPointToPosition2 == -1 || motionEvent.getPointerCount() > 1 || this.D) {
                this.A = actionMasked;
                c(motionEvent, 0);
                return true;
            }
            if (iPointToPosition2 != this.f3845h && a0.e(iPointToPosition2) && this.f3851t && (childAt = getChildAt(iPointToPosition2 - getFirstVisiblePosition())) != null) {
                c(motionEvent, b(childAt) ? iPointToPosition2 - this.f3845h : 0);
                if (b(childAt)) {
                    e(childAt, motionEvent, 0);
                    s2.e eVar = ((s2.a) childAt.getBackground()).f12967a;
                    eVar.d = 1;
                    eVar.k(1, true);
                    if (this.f3850s) {
                        performHapticFeedback(302);
                    }
                    this.f3845h = iPointToPosition2;
                    tVar.a(0, false);
                }
            }
        } else if (actionMasked == 3) {
            c(motionEvent, 0);
        } else if (actionMasked == 5) {
            this.A = actionMasked;
            c(motionEvent, 0);
            return true;
        }
        this.A = actionMasked;
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(View view, MotionEvent motionEvent, int i9) {
        this.f3846i = new Rect();
        this.f3847j = new Rect();
        getChildVisibleRect(view, this.f3846i, null);
        getLocalVisibleRect(this.f3847j);
        Rect rect = this.f3846i;
        int i10 = rect.left;
        Rect rect2 = this.f3847j;
        int i11 = i10 - rect2.left;
        int i12 = rect.top - rect2.top;
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setSource(-1);
        motionEventObtain.setLocation(x - i11, y6 - i12);
        motionEventObtain.setAction(i9);
        view.dispatchTouchEvent(motionEventObtain);
    }

    public l2.c getCOUIScrollDelegate() {
        return this.f3853v;
    }

    @Override // l2.a
    public View getCOUIScrollableView() {
        return this;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l2.c cVar = this.f3853v;
        if (cVar != null) {
            cVar.c();
        } else {
            d();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l2.c cVar = this.f3853v;
        if (cVar != null) {
            cVar.f11320a = null;
            this.f3853v = null;
        }
        Iterator it = this.C.f4128b.entrySet().iterator();
        while (it.hasNext()) {
            ((g1.i) ((Map.Entry) it.next()).getValue()).c();
            it.remove();
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l2.c cVar = this.f3853v;
        if (cVar != null) {
            if (motionEvent.getActionMasked() == 0 ? cVar.d(motionEvent) : false) {
                return true;
            }
        }
        if (this.f3851t) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l2.c cVar = this.f3853v;
        if (cVar == null || !cVar.d(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        l2.c cVar = this.f3853v;
        if (cVar != null) {
            cVar.e(i9);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        l2.c cVar = this.f3853v;
        if (cVar == null || i9 != 0) {
            return;
        }
        cVar.c();
    }

    public void setForceStopDividerAnimation(boolean z10) {
        this.C.d = z10;
    }

    public void setIsNeedVibrate(boolean z10) {
        this.f3850s = z10;
    }

    public void setNewCOUIScrollDelegate(l2.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("setNewFastScrollDelegate must NOT be NULL.");
        }
        this.f3853v = cVar;
        cVar.c();
    }

    @Override // l2.a
    public final int superComputeVerticalScrollOffset() {
        return this.f3855y;
    }

    @Override // l2.a
    public final int superComputeVerticalScrollRange() {
        return this.x;
    }

    @Override // l2.a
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
