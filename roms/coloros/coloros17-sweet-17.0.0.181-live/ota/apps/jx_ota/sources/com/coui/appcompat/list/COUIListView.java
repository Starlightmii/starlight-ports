package com.coui.appcompat.list;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ListView;
import com.support.appcompat.R$style;
import com.support.listview.R$styleable;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import l2.a;
import l2.c;
import r.d;

/* JADX INFO: loaded from: classes.dex */
public class COUIListView extends ListView implements a {
    private static final float DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE = 20.0f;
    private static final double DEGREE_TO_ARC_CONSTANT = 0.017453292519943295d;
    private static final int INVALID_SCROLL_CHOICE_POSITION = -2;
    private static final int SCROLLBARS_NONE = 0;
    private static final int SCROLLBARS_VERTICAL = 512;
    private static final long SCROLL_CHOICE_SCROLL_DELAY = 50;
    private static final String TAG = "COUIListView";
    private c mCOUIScrollBar;
    private int mCheckItemId;
    private Runnable mDelayedScroll;
    private boolean mEnableDispatchEventWhileScrolling;
    private float mEventFilterAngle;
    private boolean mFlag;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mLastPosition;
    private int mLastSite;
    private int mLasterPosition;
    private int mLeftOffset;
    private boolean mMultiChoice;
    private int mRightOffset;
    private d2.a mScrollMultiChoiceListener;
    private Drawable mScrollbarThumbVertical;
    private int mScrollbars;
    private int mScrollbarsSize;
    private int mStyle;
    private boolean mUpScroll;

    public COUIListView(Context context) {
        this(context, null);
    }

    public final void a(int i9, int i10) {
        setSelectionFromTop(i9, (((getHeight() - getPaddingTop()) - getPaddingBottom()) - getChildAt(getChildCount() - 1).getHeight()) + i10);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        c cVar = this.mCOUIScrollBar;
        if (cVar == null) {
            return super.awakenScrollBars();
        }
        cVar.a(2000L);
        return false;
    }

    public final boolean b(MotionEvent motionEvent) {
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        int rawX = (int) motionEvent.getRawX();
        int[] iArr = new int[2];
        try {
            if (this.mCheckItemId <= 0) {
                this.mMultiChoice = false;
                return false;
            }
            CheckBox checkBox = (CheckBox) getChildAt(iPointToPosition - getFirstVisiblePosition()).findViewById(this.mCheckItemId);
            checkBox.getLocationOnScreen(iArr);
            int i9 = iArr[0];
            int i10 = i9 - this.mLeftOffset;
            int i11 = i9 + this.mRightOffset;
            if (checkBox.getVisibility() == 0 && rawX > i10 && rawX < i11 && iPointToPosition > getHeaderViewsCount() - 1 && iPointToPosition < getCount() - getFooterViewsCount()) {
                this.mMultiChoice = true;
                return true;
            }
            if (motionEvent.getActionMasked() == 0) {
                this.mMultiChoice = false;
            }
            return false;
        } catch (Exception unused) {
            if (motionEvent.getActionMasked() == 0) {
                this.mMultiChoice = false;
            }
            return false;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mEnableDispatchEventWhileScrolling && (motionEvent.getAction() & 255) == 0) {
            super.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public c getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // l2.a
    public View getCOUIScrollableView() {
        return this;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.f11320a = null;
            this.mCOUIScrollBar = null;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            if (motionEvent.getActionMasked() == 0 ? cVar.d(motionEvent) : false) {
                return true;
            }
        }
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mInitialTouchX = (int) motionEvent.getX();
            this.mInitialTouchY = (int) motionEvent.getY();
            if (b(motionEvent)) {
                return true;
            }
        }
        if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.mInitialTouchX);
            float fAbs2 = Math.abs(motionEvent.getY() - this.mInitialTouchY);
            if (fAbs != 0.0f && this.mEnableDispatchEventWhileScrolling && Math.abs(fAbs2 / fAbs) < Math.tan(((double) this.mEventFilterAngle) * DEGREE_TO_ARC_CONSTANT)) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r4 != 2) goto L23;
     */
    @Override // android.widget.AbsListView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            l2.c r0 = r6.mCOUIScrollBar
            r1 = 1
            if (r0 == 0) goto Lc
            boolean r0 = r0.d(r7)
            if (r0 == 0) goto Lc
            return r1
        Lc:
            boolean r0 = r6.mMultiChoice
            r2 = 0
            r3 = -2
            if (r0 == 0) goto L44
            boolean r0 = r6.b(r7)
            if (r0 == 0) goto L44
            float r0 = r7.getX()
            int r0 = (int) r0
            float r4 = r7.getY()
            int r4 = (int) r4
            int r0 = r6.pointToPosition(r0, r4)
            int r4 = r7.getActionMasked()
            if (r4 == 0) goto L37
            if (r4 == r1) goto L32
            r5 = 2
            if (r4 == r5) goto L39
            goto L44
        L32:
            r6.mLastPosition = r3
            r6.mLasterPosition = r3
            goto L44
        L37:
            r6.mFlag = r1
        L39:
            int r7 = r6.getCount()
            int r7 = r7 - r1
            if (r0 != r7) goto L43
            r6.a(r0, r2)
        L43:
            return r1
        L44:
            int r0 = r7.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == r1) goto L50
            r4 = 3
            if (r0 == r4) goto L50
            goto L5d
        L50:
            r6.mUpScroll = r1
            r6.mLastPosition = r3
            r6.mLasterPosition = r3
            r6.mFlag = r2
            r6.mMultiChoice = r1
            r0 = -1
            r6.mLastSite = r0
        L5d:
            boolean r6 = super.onTouchEvent(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.list.COUIListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.e(i9);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        c cVar = this.mCOUIScrollBar;
        if (cVar == null || i9 != 0) {
            return;
        }
        cVar.c();
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArrayObtainStyledAttributes = null;
        if ("attr".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIListView, this.mStyle, 0);
        } else if ("style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIListView, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIListView_couiScrollbarThumbVertical);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == SCROLLBARS_VERTICAL) {
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                this.mCOUIScrollBar.g(drawable);
            } else {
                this.mCOUIScrollBar.f();
            }
        }
        invalidate();
    }

    public void setCheckItemId(int i9) {
        this.mCheckItemId = i9;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.mEnableDispatchEventWhileScrolling = z10;
    }

    public void setEventFilterTangent(float f3) {
        this.mEventFilterAngle = f3;
    }

    public void setNewCOUIScrollDelegate(c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("setNewFastScrollDelegate must NOT be NULL.");
        }
        this.mCOUIScrollBar = cVar;
        cVar.c();
    }

    public void setScrollMultiChoiceListener(d2.a aVar) {
    }

    @Override // l2.a
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // l2.a
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // l2.a
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // l2.a
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUIListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIListView(Context context, AttributeSet attributeSet, int i9) {
        COUIListView cOUIListView;
        int i10 = R$style.Widget_COUI_ListView;
        super(context, attributeSet, i9, i10);
        this.mMultiChoice = true;
        this.mLastPosition = -2;
        this.mLasterPosition = -2;
        this.mFlag = false;
        this.mUpScroll = true;
        this.mLastSite = -1;
        this.mCheckItemId = -1;
        this.mScrollbars = 0;
        this.mEventFilterAngle = DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE;
        this.mEnableDispatchEventWhileScrolling = false;
        this.mDelayedScroll = new z6.a(this, 1);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.mStyle = attributeSet.getStyleAttribute();
        } else {
            this.mStyle = i9;
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIListView, i9, i10);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIListView_couiScrollbars, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIListView_couiScrollbarSize, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIListView_couiScrollbarThumbVertical);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == SCROLLBARS_VERTICAL) {
            int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
            int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
            int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
            int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
            int dimensionPixelSize5 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
            int dimensionPixelSize6 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
            Context context2 = getCOUIScrollableView().getContext();
            int i11 = R$color.coui_scrollbar_color;
            int iA = d.a(context2, i11);
            int iA2 = d.a(getCOUIScrollableView().getContext(), i11);
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iA2);
            float f3 = dimensionPixelSize / 2.0f;
            gradientDrawable.setCornerRadius(f3);
            stateListDrawable.addState(c.f11318k, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize6, dimensionPixelSize3, dimensionPixelSize6, dimensionPixelSize4));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iA);
            gradientDrawable2.setCornerRadius(f3);
            stateListDrawable.addState(c.f11319l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize5, dimensionPixelSize3, dimensionPixelSize5, dimensionPixelSize4));
            cOUIListView = this;
            c cVar = new c(cOUIListView, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
            cOUIListView.mCOUIScrollBar = cVar;
            int i12 = cOUIListView.mScrollbarsSize;
            if (i12 != 0) {
                Rect rect = cVar.c;
                rect.left = rect.right - i12;
                cVar.h(0);
            }
            Drawable drawable = cOUIListView.mScrollbarThumbVertical;
            if (drawable != null) {
                cOUIListView.mCOUIScrollBar.g(drawable);
            }
        } else {
            cOUIListView = this;
        }
        cOUIListView.mLeftOffset = getResources().getDimensionPixelOffset(com.support.listview.R$dimen.coui_listview_scrollchoice_left_offset);
        cOUIListView.mRightOffset = getResources().getDimensionPixelOffset(com.support.listview.R$dimen.coui_listview_scrollchoice_right_offset);
    }
}
