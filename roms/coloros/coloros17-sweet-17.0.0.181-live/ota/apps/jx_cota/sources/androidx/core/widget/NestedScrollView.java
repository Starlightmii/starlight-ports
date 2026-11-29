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
import i0.f0;
import i0.o0;
import i0.q;
import i0.r0;
import i0.s;
import i0.t;
import i0.x;
import i0.y;
import i0.z;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements s, i0.p, x {
    public static final float B = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final i C = new i();
    public static final int[] D = {R.attr.fillViewport};
    public final i0.f A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f1283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1284c;
    public final OverScroller d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f1285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f1286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1289i;
    public View j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1290k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f1291l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1292m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1293n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1294o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f1295p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f1298s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f1299t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1300u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1301v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public SavedState f1302w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t f1303x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final q f1304y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1305z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new l();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1306a;

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" scrollPosition=");
            return okio.a.l(sb, this.f1306a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f1306a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    public static boolean n(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && n((View) parent, nestedScrollView);
    }

    @Override // i0.r
    public final void a(View view, View view2, int i7, int i10) {
        t tVar = this.f1303x;
        if (i10 == 1) {
            tVar.f6337b = i7;
        } else {
            tVar.f6336a = i7;
        }
        x(2, i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // i0.r
    public final void b(View view, int i7) {
        t tVar = this.f1303x;
        if (i7 == 1) {
            tVar.f6337b = 0;
        } else {
            tVar.f6336a = 0;
        }
        z(i7);
    }

    @Override // i0.r
    public final void c(View view, int i7, int i10, int[] iArr, int i11) {
        f(i7, i10, iArr, null, i11);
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

    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    @Override // android.view.View
    public void computeScroll() {
        int iRound;
        int[] iArr;
        int i7;
        int scrollRange;
        int overScrollMode;
        if (this.d.isFinished()) {
            return;
        }
        this.d.computeScrollOffset();
        int currY = this.d.getCurrY();
        int i10 = currY - this.f1301v;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f1286f;
        EdgeEffect edgeEffect2 = this.f1285e;
        if (i10 <= 0 || f.b(edgeEffect2) == 0.0f) {
            if (i10 < 0 && f.b(edgeEffect) != 0.0f) {
                float f2 = height;
                iRound = Math.round(f.c(edgeEffect, (i10 * 4.0f) / f2, 0.5f) * (f2 / 4.0f));
                if (iRound != i10) {
                    edgeEffect.finish();
                }
            }
            this.f1301v = currY;
            iArr = this.f1299t;
            iArr[1] = 0;
            f(0, i10, iArr, null, 1);
            i7 = i10 - iArr[1];
            scrollRange = getScrollRange();
            if (i7 != 0) {
                int scrollY = getScrollY();
                r(i7, getScrollX(), scrollY, scrollRange, 0);
                int scrollY2 = getScrollY() - scrollY;
                int i11 = i7 - scrollY2;
                iArr[1] = 0;
                h(0, scrollY2, 0, i11, this.f1298s, 1, iArr);
                i7 = i11 - iArr[1];
            }
            if (i7 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i7 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.d.getCurrVelocity());
                    }
                }
                this.d.abortAnimation();
                z(1);
            }
            if (this.d.isFinished()) {
                z(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(f.c(edgeEffect2, ((-i10) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i10) {
            edgeEffect2.finish();
        }
        i10 -= iRound;
        this.f1301v = currY;
        iArr = this.f1299t;
        iArr[1] = 0;
        f(0, i10, iArr, null, 1);
        i7 = i10 - iArr[1];
        scrollRange = getScrollRange();
        if (i7 != 0) {
            int scrollY3 = getScrollY();
            r(i7, getScrollX(), scrollY3, scrollRange, 0);
            int scrollY4 = getScrollY() - scrollY3;
            int i12 = i7 - scrollY4;
            iArr[1] = 0;
            h(0, scrollY4, 0, i12, this.f1298s, 1, iArr);
            i7 = i12 - iArr[1];
        }
        if (i7 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i7 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.d.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.d.getCurrVelocity());
                }
            } else if (i7 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.d.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.d.getCurrVelocity());
            }
            this.d.abortAnimation();
            z(1);
        }
        if (this.d.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            z(1);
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
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public boolean d(int i7) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i7);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !o(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i7 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i7 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i7 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            u(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f1284c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            u(e(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i7);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && !o(viewFindFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || k(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f2, float f10, boolean z10) {
        return this.f1304y.a(f2, f10, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f2, float f10) {
        return this.f1304y.b(f2, f10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i7, int i10, int[] iArr, int[] iArr2) {
        return this.f1304y.c(i7, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i7, int i10, int i11, int i12, int[] iArr) {
        return this.f1304y.d(i7, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f1285e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (j.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (j.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f1286f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (j.a(this)) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (j.a(this)) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    public final int e(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i7 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i7 - verticalFadingEdgeLength : i7;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i7);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final boolean f(int i7, int i10, int[] iArr, int[] iArr2, int i11) {
        return this.f1304y.c(i7, i10, iArr, null, i11);
    }

    @Override // i0.s
    public void g(View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
        p(i12, i13, iArr);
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
        t tVar = this.f1303x;
        return tVar.f6337b | tVar.f6336a;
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

    public float getVerticalScrollFactorCompat() {
        if (this.f1305z == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f1305z = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f1305z;
    }

    public final void h(int i7, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        this.f1304y.d(0, i10, 0, i12, iArr, i13, iArr2);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f1304y.f(0);
    }

    @Override // i0.r
    public void i(View view, int i7, int i10, int i11, int i12, int i13) {
        p(i12, i13, null);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f1304y.d;
    }

    @Override // i0.r
    public final boolean j(View view, View view2, int i7, int i10) {
        return (i7 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    public boolean k(KeyEvent keyEvent) {
        View viewFindFocus;
        View viewFindNextFocus;
        this.f1284c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? m(33) : d(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? m(130) : d(130);
                    }
                    if (keyCode == 62) {
                        s(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return m(33);
                    }
                    if (keyCode == 93) {
                        return m(130);
                    }
                    if (keyCode == 122) {
                        s(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        s(130);
                        return false;
                    }
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
        } else if (isFocused()) {
            viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus == null) {
            }
        }
        return false;
    }

    public void l(int i7) {
        if (getChildCount() > 0) {
            this.d.fling(getScrollX(), getScrollY(), 0, i7, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            x(2, 1);
            this.f1301v = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    public boolean m(int i7) {
        int childCount;
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f1284c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return t(i7, rect.top, rect.bottom);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i7, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i7, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final boolean o(View view, int i7, int i10) {
        Rect rect = this.f1284c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i7 >= getScrollY() && rect.top - i7 <= getScrollY() + i10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1289i = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i7;
        int width;
        float axisValue;
        boolean z10;
        if (motionEvent.getAction() == 8 && !this.f1290k) {
            float f2 = 0.0f;
            if (ra.i.e(motionEvent, 2)) {
                i7 = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (ra.i.e(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i7 = 26;
                axisValue = axisValue2;
            } else {
                i7 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                u(-((int) (getVerticalScrollFactorCompat() * axisValue)), width, 1, ra.i.e(motionEvent, 8194));
                if (i7 != 0) {
                    i0.f fVar = this.A;
                    fVar.getClass();
                    int source = motionEvent.getSource();
                    int deviceId = motionEvent.getDeviceId();
                    int i10 = fVar.f6310f;
                    int[] iArr = fVar.f6312h;
                    if (i10 == source && fVar.f6311g == deviceId && fVar.f6309e == i7) {
                        z10 = false;
                    } else {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(fVar.f6306a);
                        iArr[0] = r0.b(viewConfiguration, motionEvent.getDeviceId(), i7, motionEvent.getSource());
                        iArr[1] = r0.a(viewConfiguration, motionEvent.getDeviceId(), i7, motionEvent.getSource());
                        fVar.f6310f = source;
                        fVar.f6311g = deviceId;
                        fVar.f6309e = i7;
                        z10 = true;
                    }
                    if (iArr[0] == Integer.MAX_VALUE) {
                        VelocityTracker velocityTracker = fVar.f6308c;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            fVar.f6308c = null;
                            return true;
                        }
                    } else {
                        if (fVar.f6308c == null) {
                            fVar.f6308c = VelocityTracker.obtain();
                        }
                        VelocityTracker velocityTracker2 = fVar.f6308c;
                        Map map = z.f6346a;
                        velocityTracker2.addMovement(motionEvent);
                        velocityTracker2.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, Float.MAX_VALUE);
                        a0.c.v(z.f6346a.get(velocityTracker2));
                        float fA = y.a(velocityTracker2, i7);
                        NestedScrollView nestedScrollView = (NestedScrollView) fVar.f6307b.f3684b;
                        float f10 = fA * (-nestedScrollView.getVerticalScrollFactorCompat());
                        float fSignum = Math.signum(f10);
                        if (z10 || (fSignum != Math.signum(fVar.d) && fSignum != 0.0f)) {
                            nestedScrollView.d.abortAnimation();
                        }
                        if (Math.abs(f10) >= iArr[0]) {
                            int i11 = iArr[1];
                            float fMax = Math.max(-i11, Math.min(f10, i11));
                            if (fMax != 0.0f) {
                                nestedScrollView.d.abortAnimation();
                                nestedScrollView.l((int) fMax);
                                f2 = fMax;
                            }
                            fVar.d = f2;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f1290k) {
            return true;
        }
        int i7 = action & 255;
        if (i7 == 0) {
            int y5 = (int) motionEvent.getY();
            int x5 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y5 < childAt.getTop() - scrollY || y5 >= childAt.getBottom() - scrollY || x5 < childAt.getLeft() || x5 >= childAt.getRight()) {
                    if (!y(motionEvent) && this.d.isFinished()) {
                        z10 = false;
                    }
                    this.f1290k = z10;
                    velocityTracker = this.f1291l;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f1291l = null;
                    }
                } else {
                    this.f1287g = y5;
                    this.f1297r = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f1291l;
                    if (velocityTracker3 == null) {
                        this.f1291l = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f1291l.addMovement(motionEvent);
                    this.d.computeScrollOffset();
                    if (!y(motionEvent) && this.d.isFinished()) {
                        z10 = false;
                    }
                    this.f1290k = z10;
                    x(2, 0);
                }
            } else {
                if (!y(motionEvent)) {
                    z10 = false;
                }
                this.f1290k = z10;
                velocityTracker = this.f1291l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1291l = null;
                }
            }
        } else if (i7 == 1) {
            this.f1290k = false;
            this.f1297r = -1;
            velocityTracker2 = this.f1291l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1291l = null;
            }
            if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            z(0);
        } else if (i7 == 2) {
            int i10 = this.f1297r;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y6 - this.f1287g) > this.f1294o && (2 & getNestedScrollAxes()) == 0) {
                        this.f1290k = true;
                        this.f1287g = y6;
                        if (this.f1291l == null) {
                            this.f1291l = VelocityTracker.obtain();
                        }
                        this.f1291l.addMovement(motionEvent);
                        this.f1300u = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i7 == 3) {
            this.f1290k = false;
            this.f1297r = -1;
            velocityTracker2 = this.f1291l;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f1291l = null;
            }
            if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            z(0);
        } else if (i7 == 6) {
            q(motionEvent);
        }
        return this.f1290k;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int measuredHeight;
        super.onLayout(z10, i7, i10, i11, i12);
        int i13 = 0;
        this.f1288h = false;
        View view = this.j;
        if (view != null && n(view, this)) {
            View view2 = this.j;
            Rect rect = this.f1284c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iE = e(rect);
            if (iE != 0) {
                scrollBy(0, iE);
            }
        }
        this.j = null;
        if (!this.f1289i) {
            if (this.f1302w != null) {
                scrollTo(getScrollX(), this.f1302w.f1306a);
                this.f1302w = null;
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
        this.f1289i = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        if (this.f1292m && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i7, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f2, float f10, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        l((int) f10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f2, float f10) {
        return this.f1304y.b(f2, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i10, int[] iArr) {
        f(i7, i10, iArr, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i7, int i10, int i11, int i12) {
        p(i12, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        a(view, view2, i7, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i7, int i10, boolean z10, boolean z11) {
        super.scrollTo(i7, i10);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (i7 == 2) {
            i7 = 130;
        } else if (i7 == 1) {
            i7 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i7) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i7);
        if (viewFindNextFocus != null && o(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i7, rect);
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
        this.f1302w = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1306a = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i7, int i10, int i11, int i12) {
        super.onScrollChanged(i7, i10, i11, i12);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !o(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.f1284c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iE = e(rect);
        if (iE != 0) {
            if (this.f1293n) {
                w(0, iE, false);
            } else {
                scrollBy(0, iE);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        return j(view, view2, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (this.f1291l == null) {
            this.f1291l = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1300u = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f1300u);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f1286f;
            EdgeEffect edgeEffect2 = this.f1285e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f1291l;
                velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.f1296q);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f1297r);
                if (Math.abs(yVelocity) >= this.f1295p) {
                    if (f.b(edgeEffect2) != 0.0f) {
                        if (v(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            l(-yVelocity);
                        }
                    } else if (f.b(edgeEffect) != 0.0f) {
                        int i7 = -yVelocity;
                        if (v(edgeEffect, i7)) {
                            edgeEffect.onAbsorb(i7);
                        } else {
                            l(i7);
                        }
                    } else {
                        int i10 = -yVelocity;
                        float f10 = i10;
                        if (!this.f1304y.b(0.0f, f10)) {
                            dispatchNestedFling(0.0f, f10, true);
                            l(i10);
                        }
                    }
                } else if (this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f1297r = -1;
                this.f1290k = false;
                VelocityTracker velocityTracker2 = this.f1291l;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f1291l = null;
                }
                z(0);
                this.f1285e.onRelease();
                this.f1286f.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f1297r);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f1297r + " in onTouchEvent");
                } else {
                    int y5 = (int) motionEvent.getY(iFindPointerIndex);
                    int i11 = this.f1287g - y5;
                    float x5 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i11 / getHeight();
                    if (f.b(edgeEffect2) != 0.0f) {
                        float f11 = -f.c(edgeEffect2, -height, x5);
                        if (f.b(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f2 = f11;
                    } else if (f.b(edgeEffect) != 0.0f) {
                        float fC = f.c(edgeEffect, height, 1.0f - x5);
                        if (f.b(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f2 = fC;
                    }
                    int iRound = Math.round(f2 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    int i12 = i11 - iRound;
                    if (!this.f1290k && Math.abs(i12) > this.f1294o) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f1290k = true;
                        i12 = i12 > 0 ? i12 - this.f1294o : i12 + this.f1294o;
                    }
                    if (this.f1290k) {
                        int iU = u(i12, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f1287g = y5 - iU;
                        this.f1300u += iU;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f1290k && getChildCount() > 0 && this.d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f1297r = -1;
                this.f1290k = false;
                VelocityTracker velocityTracker3 = this.f1291l;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f1291l = null;
                }
                z(0);
                this.f1285e.onRelease();
                this.f1286f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f1287g = (int) motionEvent.getY(actionIndex);
                this.f1297r = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                q(motionEvent);
                this.f1287g = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f1297r));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f1290k && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.d.isFinished()) {
                this.d.abortAnimation();
                z(1);
            }
            int y6 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f1287g = y6;
            this.f1297r = pointerId;
            x(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f1291l;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i7, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i7);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f1304y.d(0, scrollY2, 0, i7 - scrollY2, null, i10, iArr);
    }

    public final void q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1297r) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.f1287g = (int) motionEvent.getY(i7);
            this.f1297r = motionEvent.getPointerId(i7);
            VelocityTracker velocityTracker = this.f1291l;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean r(int i7, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i16 = i11 + i7;
        if (i10 <= 0 && i10 >= 0) {
            i14 = i10;
            z10 = false;
        } else {
            i14 = 0;
            z10 = true;
        }
        if (i16 <= i12) {
            if (i16 < 0) {
                i15 = 0;
            } else {
                i15 = i16;
                z11 = false;
            }
            if (z11 && !this.f1304y.f(1)) {
                this.d.springBack(i14, i15, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i14, i15, z10, z11);
            return !z10 || z11;
        }
        i15 = i12;
        z11 = true;
        if (z11) {
            this.d.springBack(i14, i15, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i14, i15, z10, z11);
        if (z10) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f1288h) {
            this.j = view2;
        } else {
            Rect rect = this.f1284c;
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
                return z11;
            }
            w(0, iE, false);
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f1291l) != null) {
            velocityTracker.recycle();
            this.f1291l = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f1288h = true;
        super.requestLayout();
    }

    public void s(int i7) {
        boolean z10 = i7 == 130;
        int height = getHeight();
        Rect rect = this.f1284c;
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
        t(i7, i10, i11);
    }

    @Override // android.view.View
    public void scrollTo(int i7, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i7 < 0) {
                i7 = 0;
            } else if (width + i7 > width2) {
                i7 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i7 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i7, i10);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f1292m) {
            this.f1292m = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        q qVar = this.f1304y;
        if (qVar.d) {
            WeakHashMap weakHashMap = o0.f6329a;
            f0.z(qVar.f6334c);
        }
        qVar.d = z10;
    }

    public void setOnScrollChangeListener(k kVar) {
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f1293n = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i7) {
        return this.f1304y.g(i7, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        z(0);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean t(int i7, int i10, int i11) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z11 = i7 == 33;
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
            u(z11 ? i10 - scrollY : i11 - i12, 0, 1, true);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i7);
        }
        return z10;
    }

    public final int u(int i7, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        boolean z11;
        VelocityTracker velocityTracker;
        if (i11 == 1) {
            x(2, i11);
        }
        boolean zC = this.f1304y.c(0, i7, this.f1299t, this.f1298s, i11);
        int[] iArr = this.f1299t;
        int[] iArr2 = this.f1298s;
        if (zC) {
            i12 = i7 - iArr[1];
            i13 = iArr2[1];
        } else {
            i12 = i7;
            i13 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z12 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z10;
        int i14 = i12;
        boolean z13 = r(i12, 0, scrollY, scrollRange, 0) && !this.f1304y.f(i11);
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        h(0, scrollY2, 0, i14 - scrollY2, this.f1298s, i11, iArr);
        int i15 = i13 + iArr2[1];
        int i16 = i14 - iArr[1];
        int i17 = scrollY + i16;
        EdgeEffect edgeEffect = this.f1286f;
        EdgeEffect edgeEffect2 = this.f1285e;
        if (i17 < 0) {
            if (z12) {
                f.c(edgeEffect2, (-i16) / getHeight(), i10 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i17 > scrollRange && z12) {
            f.c(edgeEffect, i16 / getHeight(), 1.0f - (i10 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
            z11 = false;
        }
        if (z11 && i11 == 0 && (velocityTracker = this.f1291l) != null) {
            velocityTracker.clear();
        }
        if (i11 == 1) {
            z(i11);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i15;
    }

    public final boolean v(EdgeEffect edgeEffect, int i7) {
        if (i7 > 0) {
            return true;
        }
        float fB = f.b(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i7) * 0.35f;
        float f2 = this.f1282a * 0.015f;
        double dLog = Math.log(fAbs / f2);
        double d = B;
        return ((float) (Math.exp((d / (d - 1.0d)) * dLog) * ((double) f2))) < fB;
    }

    public final void w(int i7, int i10, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f1283b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z10) {
                x(2, 1);
            } else {
                z(1);
            }
            this.f1301v = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.d.isFinished()) {
                this.d.abortAnimation();
                z(1);
            }
            scrollBy(i7, i10);
        }
        this.f1283b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean x(int i7, int i10) {
        return this.f1304y.g(2, i10);
    }

    public final boolean y(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f1285e;
        if (f.b(edgeEffect) != 0.0f) {
            f.c(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f1286f;
        if (f.b(edgeEffect2) == 0.0f) {
            return z10;
        }
        f.c(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public void z(int i7) {
        this.f1304y.h(i7);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1284c = new Rect();
        this.f1288h = true;
        this.f1289i = false;
        this.j = null;
        this.f1290k = false;
        this.f1293n = true;
        this.f1297r = -1;
        this.f1298s = new int[2];
        this.f1299t = new int[2];
        this.A = new i0.f(getContext(), new com.coui.appcompat.progressbar.q(2, this));
        this.f1285e = f.a(context, attributeSet);
        this.f1286f = f.a(context, attributeSet);
        this.f1282a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f1294o = viewConfiguration.getScaledTouchSlop();
        this.f1295p = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1296q = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D, i7, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f1303x = new t();
        this.f1304y = new q(this);
        setNestedScrollingEnabled(true);
        o0.j(this, C);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7) {
        if (getChildCount() <= 0) {
            super.addView(view, i7);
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
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i7, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
