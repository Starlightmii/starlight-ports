package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.R$attr;
import androidx.core.view.e0;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.core.view.u;
import androidx.core.view.v;
import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements u, androidx.core.view.r {
    public static final float G = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final j H = new j();
    public static final int[] I = {R.attr.fillViewport};
    public int A;
    public int B;
    public SavedState C;
    public final v D;
    public final androidx.core.view.s E;
    public float F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1421b;
    public final Rect c;
    public final OverScroller d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f1422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f1423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1427j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1428p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public VelocityTracker f1429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f1433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f1434w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f1435y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f1436z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1437a;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return dc.a.h(sb2, this.f1437a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f1437a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.F == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.F = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.F;
    }

    public static boolean m(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m((View) parent, nestedScrollView);
    }

    @Override // androidx.core.view.t
    public final void a(View view, View view2, int i9, int i10) {
        v vVar = this.D;
        if (i10 == 1) {
            vVar.c = i9;
        } else {
            vVar.f1411b = i9;
        }
        v(2, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // androidx.core.view.t
    public final void b(View view, int i9) {
        v vVar = this.D;
        if (i9 == 1) {
            vVar.c = 0;
        } else {
            vVar.f1411b = 0;
        }
        x(i9);
    }

    @Override // androidx.core.view.t
    public final void c(View view, int i9, int i10, int[] iArr, int i11) {
        this.E.c(i9, i10, iArr, null, i11);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    @Override // android.view.View
    public void computeScroll() {
        int iRound;
        int[] iArr;
        int i9;
        int scrollRange;
        int i10;
        int overScrollMode;
        OverScroller overScroller = this.d;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i11 = currY - this.B;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1423f;
        EdgeEffect edgeEffect2 = this.f1422e;
        if (i11 <= 0 || f.b(edgeEffect2) == 0.0f) {
            if (i11 < 0 && f.b(edgeEffect) != 0.0f) {
                float f3 = height;
                iRound = Math.round(f.c(edgeEffect, (i11 * 4.0f) / f3, 0.5f) * (f3 / 4.0f));
                if (iRound != i11) {
                    edgeEffect.finish();
                }
            }
            this.B = currY;
            iArr = this.f1436z;
            iArr[1] = 0;
            this.E.c(0, i11, iArr, null, 1);
            i9 = i11 - iArr[1];
            scrollRange = getScrollRange();
            if (i9 != 0) {
                int scrollY = getScrollY();
                q(i9, getScrollX(), scrollY, scrollRange, 0);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i9 - scrollY2;
                iArr[1] = 0;
                i10 = 1;
                this.E.d(scrollY2, i12, this.f1435y, iArr, 1);
                i9 = i12 - iArr[1];
            } else {
                i10 = 1;
            }
            if (i9 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == i10 && scrollRange > 0)) {
                    if (i9 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                x(i10);
            }
            if (!overScroller.isFinished()) {
                x(i10);
            } else {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(this);
            }
        }
        iRound = Math.round(f.c(edgeEffect2, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i11) {
            edgeEffect2.finish();
        }
        i11 -= iRound;
        this.B = currY;
        iArr = this.f1436z;
        iArr[1] = 0;
        this.E.c(0, i11, iArr, null, 1);
        i9 = i11 - iArr[1];
        scrollRange = getScrollRange();
        if (i9 != 0) {
            int scrollY3 = getScrollY();
            q(i9, getScrollX(), scrollY3, scrollRange, 0);
            int scrollY4 = getScrollY() - scrollY3;
            int i13 = i9 - scrollY4;
            iArr[1] = 0;
            i10 = 1;
            this.E.d(scrollY4, i13, this.f1435y, iArr, 1);
            i9 = i13 - iArr[1];
        } else {
            i10 = 1;
        }
        if (i9 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i9 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (i9 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
            }
            overScroller.abortAnimation();
            x(i10);
        }
        if (!overScroller.isFinished()) {
            x(i10);
        } else {
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public boolean d(int i9) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i9);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !n(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i9 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i9 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i9 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            f(maxScrollAmount);
        } else {
            Rect rect = this.c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            f(e(rect));
            viewFindNextFocus.requestFocus(i9);
        }
        if (viewFindFocus == null || !viewFindFocus.isFocused() || n(viewFindFocus, 0, getHeight())) {
            return true;
        }
        int descendantFocusability = getDescendantFocusability();
        setDescendantFocusability(131072);
        requestFocus();
        setDescendantFocusability(descendantFocusability);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || h(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f3, float f10, boolean z10) {
        return this.E.a(f3, f10, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f3, float f10) {
        return this.E.b(f3, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return this.E.c(i9, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return this.E.e(i9, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1422e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (k.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (k.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(this);
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f1423f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (k.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (k.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
        canvas.restoreToCount(iSave2);
    }

    public final int e(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i9 - verticalFadingEdgeLength : i9;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i9);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final void f(int i9) {
        if (i9 != 0) {
            if (this.f1431t) {
                u(0, i9, false);
            } else {
                scrollBy(0, i9);
            }
        }
    }

    @Override // androidx.core.view.u
    public void g(View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
        o(i12, i13, iArr);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        v vVar = this.D;
        return vVar.c | vVar.f1411b;
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public boolean h(KeyEvent keyEvent) {
        this.c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19) {
                    return !keyEvent.isAltPressed() ? d(33) : l(33);
                }
                if (keyCode == 20) {
                    return !keyEvent.isAltPressed() ? d(130) : l(130);
                }
                if (keyCode != 62) {
                    return false;
                }
                r(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
        return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.E.g(0);
    }

    @Override // androidx.core.view.t
    public void i(View view, int i9, int i10, int i11, int i12, int i13) {
        o(i12, i13, null);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.E.d;
    }

    @Override // androidx.core.view.t
    public final boolean j(View view, View view2, int i9, int i10) {
        return (i9 & 2) != 0;
    }

    public void k(int i9) {
        if (getChildCount() > 0) {
            this.d.fling(getScrollX(), getScrollY(), 0, i9, 0, 0, Integer.MIN_VALUE, CborTagType.MAX_VALUE, 0, 0);
            v(2, 1);
            this.B = getScrollY();
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
    }

    public boolean l(int i9) {
        int childCount;
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return s(i9, rect.top, rect.bottom);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i9, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final boolean n(View view, int i9, int i10) {
        Rect rect = this.c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i9 >= getScrollY() && rect.top - i9 <= getScrollY() + i10;
    }

    public final void o(int i9, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i9);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.E.d(scrollY2, i9 - scrollY2, null, iArr, i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1426i = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        boolean z10;
        int i9 = 0;
        if (motionEvent.getAction() == 8 && !this.f1428p) {
            if (a.a.E(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
            } else {
                axisValue = a.a.E(motionEvent, 4194304) ? motionEvent.getAxisValue(26) : 0.0f;
            }
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (axisValue * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i10 = scrollY - verticalScrollFactorCompat;
                if (i10 < 0) {
                    int overScrollMode = getOverScrollMode();
                    if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !a.a.E(motionEvent, 8194)) {
                        float height = (-i10) / getHeight();
                        EdgeEffect edgeEffect = this.f1422e;
                        f.c(edgeEffect, height, 0.5f);
                        edgeEffect.onRelease();
                        invalidate();
                        z10 = 1;
                    } else {
                        z10 = 0;
                    }
                } else if (i10 > scrollRange) {
                    int overScrollMode2 = getOverScrollMode();
                    if ((overScrollMode2 == 0 || (overScrollMode2 == 1 && getScrollRange() > 0)) && !a.a.E(motionEvent, 8194)) {
                        float height2 = (i10 - scrollRange) / getHeight();
                        EdgeEffect edgeEffect2 = this.f1423f;
                        f.c(edgeEffect2, height2, 0.5f);
                        edgeEffect2.onRelease();
                        invalidate();
                        i9 = 1;
                    }
                    z10 = i9;
                    i9 = scrollRange;
                } else {
                    z10 = 0;
                    i9 = i10;
                }
                if (i9 == scrollY) {
                    return z10;
                }
                super.scrollTo(getScrollX(), i9);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        OverScroller overScroller = this.d;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f1428p) {
            return true;
        }
        int i9 = action & 255;
        if (i9 == 0) {
            int y6 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() - scrollY || y6 >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!w(motionEvent) && overScroller.isFinished()) {
                        z10 = false;
                    }
                    this.f1428p = z10;
                    velocityTracker = this.f1429r;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f1429r = null;
                    }
                } else {
                    this.f1424g = y6;
                    this.x = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1429r;
                    if (velocityTracker3 == null) {
                        this.f1429r = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1429r.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!w(motionEvent) && overScroller.isFinished()) {
                        z10 = false;
                    }
                    this.f1428p = z10;
                    v(2, 0);
                }
            } else {
                if (!w(motionEvent)) {
                    z10 = false;
                }
                this.f1428p = z10;
                velocityTracker = this.f1429r;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1429r = null;
                }
            }
        } else if (i9 == 1) {
            this.f1428p = false;
            this.x = -1;
            velocityTracker2 = this.f1429r;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1429r = null;
            }
            if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(this);
            }
            x(0);
        } else if (i9 == 2) {
            int i10 = this.x;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y9 - this.f1424g) > this.f1432u && (getNestedScrollAxes() & 2) == 0) {
                        this.f1428p = true;
                        this.f1424g = y9;
                        if (this.f1429r == null) {
                            this.f1429r = VelocityTracker.obtain();
                        }
                        this.f1429r.addMovement(motionEvent);
                        this.A = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i9 == 3) {
            this.f1428p = false;
            this.x = -1;
            velocityTracker2 = this.f1429r;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1429r = null;
            }
            if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap weakHashMap2 = t0.f1408a;
                e0.k(this);
            }
            x(0);
        } else if (i9 == 6) {
            p(motionEvent);
        }
        return this.f1428p;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int measuredHeight;
        super.onLayout(z10, i9, i10, i11, i12);
        int i13 = 0;
        this.f1425h = false;
        View view = this.f1427j;
        if (view != null && m(view, this)) {
            View view2 = this.f1427j;
            Rect rect = this.c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        this.f1427j = null;
        if (!this.f1426i) {
            if (this.C != null) {
                scrollTo(getScrollX(), this.C.f1437a);
                this.C = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i13 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f1426i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f1430s && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i9, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f3, float f10, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        k((int) f10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f3, float f10) {
        return this.E.b(f3, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i9, int i10, int[] iArr) {
        this.E.c(i9, i10, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i9, int i10, int i11, int i12) {
        o(i12, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i9) {
        a(view, view2, i9, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i9, int i10, boolean z10, boolean z11) {
        super.scrollTo(i9, i10);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (i9 == 2) {
            i9 = 130;
        } else if (i9 == 1) {
            i9 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i9) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i9);
        if (viewFindNextFocus != null && n(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i9, rect);
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.C = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1437a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i9, int i10, int i11, int i12) {
        super.onScrollChanged(i9, i10, i11, i12);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !n(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        f(e(rect));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i9) {
        return j(view, view2, i9, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0286  */
    /* JADX WARN: Code duplicated, block: B:118:0x028e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0142  */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0165  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0231  */
    /* JADX WARN: Code duplicated, block: B:98:0x0234  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        boolean z10;
        int i9;
        float f3;
        float fC;
        int iRound;
        int i10;
        boolean zC;
        int[] iArr;
        int[] iArr2;
        int i11;
        int scrollY;
        int scrollRange;
        int overScrollMode;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        ViewParent parent2;
        OverScroller overScroller = this.d;
        int i14 = this.f1432u;
        EdgeEffect edgeEffect = this.f1422e;
        EdgeEffect edgeEffect2 = this.f1423f;
        if (this.f1429r == null) {
            this.f1429r = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z13 = false;
        if (actionMasked == 0) {
            this.A = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f10 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.A);
        if (actionMasked != 0) {
            androidx.core.view.s sVar = this.E;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1429r;
                velocityTracker.computeCurrentVelocity(1000, this.f1434w);
                int yVelocity = (int) velocityTracker.getYVelocity(this.x);
                if (Math.abs(yVelocity) >= this.f1433v) {
                    if (f.b(edgeEffect) == 0.0f) {
                        if (f.b(edgeEffect2) != 0.0f) {
                            int i15 = -yVelocity;
                            if (t(edgeEffect2, i15)) {
                                edgeEffect2.onAbsorb(i15);
                            } else {
                                k(i15);
                            }
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            i9 = -yVelocity;
                            f3 = i9;
                            if (!sVar.b(0.0f, f3)) {
                                dispatchNestedFling(0.0f, f3, true);
                                k(i9);
                            }
                        }
                    } else if (t(edgeEffect, yVelocity)) {
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        k(-yVelocity);
                    }
                    z10 = true;
                    if (!z10) {
                        i9 = -yVelocity;
                        f3 = i9;
                        if (!sVar.b(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            k(i9);
                        }
                    }
                } else if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    e0.k(this);
                }
                this.x = -1;
                this.f1428p = false;
                VelocityTracker velocityTracker2 = this.f1429r;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1429r = null;
                }
                x(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.x);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.x + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i16 = this.f1424g - y6;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i16 / getHeight();
                    if (f.b(edgeEffect) != 0.0f) {
                        fC = -f.c(edgeEffect, -height, x);
                        if (f.b(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else if (f.b(edgeEffect2) != 0.0f) {
                        fC = f.c(edgeEffect2, height, 1.0f - x);
                        if (f.b(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f10 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i10 = i16 - iRound;
                        if (!this.f1428p && Math.abs(i10) > i14) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f1428p = true;
                            if (i10 > 0) {
                                i10 -= i14;
                            } else {
                                i10 += i14;
                            }
                        }
                        if (this.f1428p) {
                            zC = this.E.c(0, i10, this.f1436z, this.f1435y, 0);
                            iArr = this.f1436z;
                            iArr2 = this.f1435y;
                            if (zC) {
                                i10 -= iArr[1];
                                this.A += iArr2[1];
                            }
                            i11 = i10;
                            this.f1424g = y6 - iArr2[1];
                            scrollY = getScrollY();
                            scrollRange = getScrollRange();
                            overScrollMode = getOverScrollMode();
                            if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (q(i11, 0, getScrollY(), scrollRange, 0) || sVar.g(0)) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            int scrollY2 = getScrollY() - scrollY;
                            iArr[1] = 0;
                            this.E.d(scrollY2, i11 - scrollY2, this.f1435y, iArr, 0);
                            int i17 = this.f1424g;
                            int i18 = iArr2[1];
                            this.f1424g = i17 - i18;
                            this.A += i18;
                            if (z11) {
                                i12 = i11 - iArr[1];
                                i13 = scrollY + i12;
                                if (i13 < 0) {
                                    f.c(edgeEffect, (-i12) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                    if (!edgeEffect2.isFinished()) {
                                        edgeEffect2.onRelease();
                                    }
                                } else if (i13 > scrollRange) {
                                    f.c(edgeEffect2, i12 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                    if (!edgeEffect.isFinished()) {
                                        edgeEffect.onRelease();
                                    }
                                }
                                if (edgeEffect.isFinished() || !edgeEffect2.isFinished()) {
                                    WeakHashMap weakHashMap2 = t0.f1408a;
                                    e0.k(this);
                                } else {
                                    z13 = z12;
                                }
                            } else {
                                z13 = z12;
                            }
                            if (z13) {
                                this.f1429r.clear();
                            }
                        }
                    }
                    f10 = fC;
                    iRound = Math.round(f10 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i10 = i16 - iRound;
                    if (!this.f1428p) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f1428p = true;
                        if (i10 > 0) {
                            i10 -= i14;
                        } else {
                            i10 += i14;
                        }
                    }
                    if (this.f1428p) {
                        zC = this.E.c(0, i10, this.f1436z, this.f1435y, 0);
                        iArr = this.f1436z;
                        iArr2 = this.f1435y;
                        if (zC) {
                            i10 -= iArr[1];
                            this.A += iArr2[1];
                        }
                        i11 = i10;
                        this.f1424g = y6 - iArr2[1];
                        scrollY = getScrollY();
                        scrollRange = getScrollRange();
                        overScrollMode = getOverScrollMode();
                        if (overScrollMode != 0) {
                            z11 = true;
                        } else {
                            z11 = true;
                        }
                        if (q(i11, 0, getScrollY(), scrollRange, 0)) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        int scrollY3 = getScrollY() - scrollY;
                        iArr[1] = 0;
                        this.E.d(scrollY3, i11 - scrollY3, this.f1435y, iArr, 0);
                        int i19 = this.f1424g;
                        int i110 = iArr2[1];
                        this.f1424g = i19 - i110;
                        this.A += i110;
                        if (z11) {
                            z13 = z12;
                        } else {
                            i12 = i11 - iArr[1];
                            i13 = scrollY + i12;
                            if (i13 < 0) {
                                f.c(edgeEffect, (-i12) / getHeight(), motionEvent.getX(iFindPointerIndex) / getWidth());
                                if (!edgeEffect2.isFinished()) {
                                    edgeEffect2.onRelease();
                                }
                            } else if (i13 > scrollRange) {
                                f.c(edgeEffect2, i12 / getHeight(), 1.0f - (motionEvent.getX(iFindPointerIndex) / getWidth()));
                                if (!edgeEffect.isFinished()) {
                                    edgeEffect.onRelease();
                                }
                            }
                            if (edgeEffect.isFinished()) {
                            }
                            WeakHashMap weakHashMap3 = t0.f1408a;
                            e0.k(this);
                        }
                        if (z13) {
                            this.f1429r.clear();
                        }
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1428p && getChildCount() > 0 && this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap weakHashMap4 = t0.f1408a;
                    e0.k(this);
                }
                this.x = -1;
                this.f1428p = false;
                VelocityTracker velocityTracker3 = this.f1429r;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f1429r = null;
                }
                x(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1424g = (int) motionEvent.getY(actionIndex);
                this.x = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                p(motionEvent);
                this.f1424g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.x));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f1428p && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                x(1);
            }
            this.f1424g = (int) motionEvent.getY();
            this.x = motionEvent.getPointerId(0);
            v(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f1429r;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.x) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.f1424g = (int) motionEvent.getY(i9);
            this.x = motionEvent.getPointerId(i9);
            VelocityTracker velocityTracker = this.f1429r;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean q(int i9, int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i14 = i11 + i9;
        if (i10 <= 0 && i10 >= 0) {
            z10 = false;
        } else {
            i10 = 0;
            z10 = true;
        }
        if (i14 > i12) {
            z11 = true;
        } else if (i14 < 0) {
            i12 = 0;
            z11 = true;
        } else {
            i12 = i14;
            z11 = false;
        }
        if (z11 && !this.E.g(1)) {
            this.d.springBack(i10, i12, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i10, i12, z10, z11);
        return z10 || z11;
    }

    public void r(int i9) {
        boolean z10 = i9 == 130;
        int height = getHeight();
        Rect rect = this.c;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        s(i9, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f1425h) {
            this.f1427j = view2;
        } else {
            Rect rect = this.c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iE = e(rect);
        boolean z11 = iE != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iE);
            } else {
                u(0, iE, false);
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f1429r) != null) {
            velocityTracker.recycle();
            this.f1429r = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1425h = true;
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean s(int i9, int i10, int i11) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z11 = i9 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z13 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i10 < scrollY || i11 > i12) {
            f(z11 ? i10 - scrollY : i11 - i12);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i9);
        }
        return z10;
    }

    @Override // android.view.View
    public void scrollTo(int i9, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i9 < 0) {
                i9 = 0;
            } else if (width + i9 > width2) {
                i9 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i9 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i9, i10);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f1430s) {
            this.f1430s = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        androidx.core.view.s sVar = this.E;
        if (sVar.d) {
            WeakHashMap weakHashMap = t0.f1408a;
            k0.z(sVar.c);
        }
        sVar.d = z10;
    }

    public void setOnScrollChangeListener(l lVar) {
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f1431t = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i9) {
        return this.E.h(i9, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        x(0);
    }

    public final boolean t(EdgeEffect edgeEffect, int i9) {
        if (i9 > 0) {
            return true;
        }
        float fB = f.b(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i9) * 0.35f;
        float f3 = this.f1420a * 0.015f;
        double dLog = Math.log(fAbs / f3);
        double d = G;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f3))) < fB;
    }

    public final void u(int i9, int i10, boolean z10) {
        OverScroller overScroller = this.d;
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1421b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z10) {
                v(2, 1);
            } else {
                x(1);
            }
            this.B = getScrollY();
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        } else {
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                x(1);
            }
            scrollBy(i9, i10);
        }
        this.f1421b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean v(int i9, int i10) {
        return this.E.h(2, i10);
    }

    public final boolean w(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f1422e;
        if (f.b(edgeEffect) != 0.0f) {
            f.c(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f1423f;
        if (f.b(edgeEffect2) == 0.0f) {
            return z10;
        }
        f.c(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public void x(int i9) {
        this.E.i(i9);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.c = new Rect();
        this.f1425h = true;
        this.f1426i = false;
        this.f1427j = null;
        this.f1428p = false;
        this.f1431t = true;
        this.x = -1;
        this.f1435y = new int[2];
        this.f1436z = new int[2];
        this.f1422e = f.a(context, attributeSet);
        this.f1423f = f.a(context, attributeSet);
        this.f1420a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1432u = viewConfiguration.getScaledTouchSlop();
        this.f1433v = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1434w = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, I, i9, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.D = new v();
        this.E = new androidx.core.view.s(this);
        setNestedScrollingEnabled(true);
        t0.j(this, H);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9) {
        if (getChildCount() <= 0) {
            super.addView(view, i9);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i9, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
