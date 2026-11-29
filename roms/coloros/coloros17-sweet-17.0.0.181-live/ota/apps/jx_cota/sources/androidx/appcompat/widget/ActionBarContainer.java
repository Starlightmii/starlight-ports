package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScrollingTabContainerView f463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f464c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f469i;
    public final int j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f465e;
        if (drawable != null && drawable.isStateful()) {
            this.f465e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f466f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f466f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f467g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f467g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f463b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f465e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f466f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f467g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f464c = findViewById(R$id.action_bar);
        this.d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f462a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[PHI: r0
      0x0048: PHI (r0v8 boolean) = (r0v1 boolean), (r0v1 boolean), (r0v0 boolean) binds: [B:31:0x00a5, B:33:0x00a9, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        Drawable drawable;
        super.onLayout(z10, i7, i10, i11, i12);
        ScrollingTabContainerView scrollingTabContainerView = this.f463b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8) ? false : true;
        if (scrollingTabContainerView != null && scrollingTabContainerView.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollingTabContainerView.getLayoutParams();
            int measuredHeight2 = measuredHeight - scrollingTabContainerView.getMeasuredHeight();
            int i13 = layoutParams.bottomMargin;
            scrollingTabContainerView.layout(i7, measuredHeight2 - i13, i11, measuredHeight - i13);
        }
        if (this.f468h) {
            Drawable drawable2 = this.f467g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f465e != null) {
                if (this.f464c.getVisibility() == 0) {
                    this.f465e.setBounds(this.f464c.getLeft(), this.f464c.getTop(), this.f464c.getRight(), this.f464c.getBottom());
                } else {
                    View view = this.d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f465e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f465e.setBounds(this.d.getLeft(), this.d.getTop(), this.d.getRight(), this.d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f469i = z13;
            if (!z13 || (drawable = this.f466f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(scrollingTabContainerView.getLeft(), scrollingTabContainerView.getTop(), scrollingTabContainerView.getRight(), scrollingTabContainerView.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i10) {
        int iA;
        int i11;
        if (this.f464c == null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE && (i11 = this.j) >= 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(i11, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
        }
        super.onMeasure(i7, i10);
        if (this.f464c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        ScrollingTabContainerView scrollingTabContainerView = this.f463b;
        if (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view = this.f464c;
        if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
            View view2 = this.d;
            iA = (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) ? 0 : a(this.d);
        } else {
            iA = a(this.f464c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f463b) + iA, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i10) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f465e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f465e);
        }
        this.f465e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f464c;
            if (view != null) {
                this.f465e.setBounds(view.getLeft(), this.f464c.getTop(), this.f464c.getRight(), this.f464c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f468h ? !(this.f465e != null || this.f466f != null) : this.f467g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f467g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f467g);
        }
        this.f467g = drawable;
        boolean z10 = this.f468h;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f467g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f465e != null || this.f466f != null) : this.f467g == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f466f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f466f);
        }
        this.f466f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f469i && (drawable2 = this.f466f) != null) {
                drawable2.setBounds(this.f463b.getLeft(), this.f463b.getTop(), this.f463b.getRight(), this.f463b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f468h ? !(this.f465e != null || this.f466f != null) : this.f467g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        ScrollingTabContainerView scrollingTabContainerView2 = this.f463b;
        if (scrollingTabContainerView2 != null) {
            removeView(scrollingTabContainerView2);
        }
        this.f463b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f462a = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z10 = i7 == 0;
        Drawable drawable = this.f465e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f466f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f467g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f465e;
        boolean z10 = this.f468h;
        if (drawable == drawable2 && !z10) {
            return true;
        }
        if (drawable == this.f466f && this.f469i) {
            return true;
        }
        return (drawable == this.f467g && z10) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBar);
        this.f465e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f466f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z10 = true;
        if (getId() == R$id.split_action_bar) {
            this.f468h = true;
            this.f467g = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f468h ? this.f465e != null || this.f466f != null : this.f467g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i7) {
        if (i7 != 0) {
            return super.startActionModeForChild(view, callback, i7);
        }
        return null;
    }
}
