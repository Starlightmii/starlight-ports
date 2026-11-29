package androidx.slidingpanelayout.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.customview.view.AbsSavedState;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import i0.g0;
import i0.i1;
import i0.o0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Http2Connection;
import ta.a1;
import ta.h0;
import ta.p;
import ta.p0;
import ta.t;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f2108c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2113i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f2117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o0.e f2118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f2121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f2122s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2123t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public FoldingFeature f2124u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final r7.b f2125v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public e f2126w;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2128b;

        public SavedState(Parcel parcel) {
            super(parcel, null);
            this.f2127a = parcel.readInt() != 0;
            this.f2128b = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f2127a ? 1 : 0);
            parcel.writeInt(this.f2128b);
        }
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    private a0.f getSystemGestureInsets() {
        WeakHashMap weakHashMap = o0.f6329a;
        i1 i1VarA = g0.a(this);
        if (i1VarA != null) {
            return i1VarA.f6318a.h();
        }
        return null;
    }

    private void setFoldingFeatureObserver(e eVar) {
        this.f2126w = eVar;
        eVar.getClass();
        r7.b bVar = this.f2125v;
        ka.i.e(bVar, "onFoldingFeatureChangeListener");
        eVar.d = bVar;
    }

    public final boolean a(View view) {
        if (view == null) {
            return false;
        }
        return this.f2109e && ((h) view.getLayoutParams()).f2145c && this.f2111g > 0.0f;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() != 1) {
            super.addView(view, i7, layoutParams);
            return;
        }
        k kVar = new k(view.getContext());
        kVar.addView(view);
        super.addView(kVar, i7, layoutParams);
    }

    public final boolean b() {
        WeakHashMap weakHashMap = o0.f6329a;
        return getLayoutDirection() == 1;
    }

    public final boolean c() {
        return !this.f2109e || this.f2111g == 0.0f;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof h) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        o0.e eVar = this.f2118o;
        if (eVar.h()) {
            if (!this.f2109e) {
                eVar.a();
            } else {
                WeakHashMap weakHashMap = o0.f6329a;
                postInvalidateOnAnimation();
            }
        }
    }

    public final void d(float f2) {
        boolean zB = b();
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt != this.f2110f) {
                float f10 = 1.0f - this.f2112h;
                int i10 = this.f2114k;
                this.f2112h = f2;
                int i11 = ((int) (f10 * i10)) - ((int) ((1.0f - f2) * i10));
                if (zB) {
                    i11 = -i11;
                }
                childAt.offsetLeftAndRight(i11);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i7;
        int right;
        super.draw(canvas);
        Drawable drawable = b() ? this.d : this.f2108c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (b()) {
            right = childAt.getRight();
            i7 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i10 = left - intrinsicWidth;
            i7 = left;
            right = i10;
        }
        drawable.setBounds(right, top, i7, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean zB = b() ^ c();
        o0.e eVar = this.f2118o;
        if (zB) {
            eVar.f7467q = 1;
            a0.f systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                eVar.f7465o = Math.max(eVar.f7466p, systemGestureInsets.f10a);
            }
        } else {
            eVar.f7467q = 2;
            a0.f systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                eVar.f7465o = Math.max(eVar.f7466p, systemGestureInsets2.f12c);
            }
        }
        h hVar = (h) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f2109e && !hVar.f2144b && this.f2110f != null) {
            Rect rect = this.f2121r;
            canvas.getClipBounds(rect);
            if (b()) {
                rect.left = Math.max(rect.left, this.f2110f.getRight());
            } else {
                rect.right = Math.min(rect.right, this.f2110f.getLeft());
            }
            canvas.clipRect(rect);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    public final boolean e(float f2) {
        int paddingLeft;
        if (this.f2109e) {
            boolean zB = b();
            h hVar = (h) this.f2110f.getLayoutParams();
            if (zB) {
                int paddingRight = getPaddingRight() + ((ViewGroup.MarginLayoutParams) hVar).rightMargin;
                paddingLeft = (int) (getWidth() - (((f2 * this.f2113i) + paddingRight) + this.f2110f.getWidth()));
            } else {
                paddingLeft = (int) ((f2 * this.f2113i) + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) hVar).leftMargin);
            }
            View view = this.f2110f;
            if (this.f2118o.u(view, paddingLeft, view.getTop())) {
                int childCount = getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() == 4) {
                        childAt.setVisibility(0);
                    }
                }
                WeakHashMap weakHashMap = o0.f6329a;
                postInvalidateOnAnimation();
                return true;
            }
        }
        return false;
    }

    public final void f(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View view2 = view;
        boolean zB = b();
        int width = zB ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zB ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !view2.isOpaque()) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt == view2) {
                return;
            }
            if (childAt.getVisibility() != 8) {
                childAt.setVisibility((Math.max(zB ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zB ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i7++;
            view2 = view;
            zB = zB;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        h hVar = new h(-1, -1);
        hVar.f2143a = 0.0f;
        return hVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            h hVar = new h((ViewGroup.MarginLayoutParams) layoutParams);
            hVar.f2143a = 0.0f;
            return hVar;
        }
        h hVar2 = new h(layoutParams);
        hVar2.f2143a = 0.0f;
        return hVar2;
    }

    @Deprecated
    public int getCoveredFadeColor() {
        return this.f2107b;
    }

    public final int getLockMode() {
        return this.f2123t;
    }

    public int getParallaxDistance() {
        return this.f2114k;
    }

    @Deprecated
    public int getSliderFadeColor() {
        return this.f2106a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Activity activity;
        super.onAttachedToWindow();
        this.f2120q = true;
        if (this.f2126w != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                e eVar = this.f2126w;
                eVar.getClass();
                a1 a1Var = eVar.f2139c;
                if (a1Var != null) {
                    a1Var.e(null);
                }
                h0 h0Var = new h0(eVar.f2138b);
                aa.i iVarO = h0Var.o(p.f9465b);
                aa.k kVarY = h0Var;
                if (iVarO == null) {
                    kVarY = x1.d.y(h0Var, new p0());
                }
                eVar.f2139c = t.i(new kotlinx.coroutines.internal.d(kVarY), null, new d(eVar, activity, null), 3);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a1 a1Var;
        super.onDetachedFromWindow();
        this.f2120q = true;
        e eVar = this.f2126w;
        if (eVar != null && (a1Var = eVar.f2139c) != null) {
            a1Var.e(null);
        }
        ArrayList arrayList = this.f2122s;
        if (arrayList.size() > 0) {
            throw a0.c.i(arrayList, 0);
        }
        arrayList.clear();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = this.f2109e;
        o0.e eVar = this.f2118o;
        if (!z11 && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            eVar.getClass();
            this.f2119p = o0.e.l(childAt, x5, y5);
        }
        if (!this.f2109e || (this.j && actionMasked != 0)) {
            eVar.b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            eVar.b();
            return false;
        }
        if (actionMasked == 0) {
            this.j = false;
            float x7 = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.f2115l = x7;
            this.f2116m = y6;
            eVar.getClass();
            if (o0.e.l(this.f2110f, (int) x7, (int) y6) && a(this.f2110f)) {
                z10 = true;
            }
            return !eVar.t(motionEvent) || z10;
        }
        if (actionMasked == 2) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            float fAbs = Math.abs(x10 - this.f2115l);
            float fAbs2 = Math.abs(y10 - this.f2116m);
            if (fAbs > eVar.f7454b && fAbs2 > fAbs) {
                eVar.b();
                this.j = true;
                return false;
            }
        }
        z10 = false;
        if (eVar.t(motionEvent)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        FoldingFeature foldingFeature;
        int iWidth;
        boolean zB = b();
        int i18 = i11 - i7;
        int paddingRight = zB ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zB ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f2120q) {
            this.f2111g = (this.f2109e && this.f2119p) ? 0.0f : 1.0f;
        }
        int i19 = paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                h hVar = (h) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (hVar.f2144b) {
                    int i21 = i18 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i21) - i19) - (((ViewGroup.MarginLayoutParams) hVar).leftMargin + ((ViewGroup.MarginLayoutParams) hVar).rightMargin);
                    this.f2113i = iMin;
                    int i22 = zB ? ((ViewGroup.MarginLayoutParams) hVar).rightMargin : ((ViewGroup.MarginLayoutParams) hVar).leftMargin;
                    hVar.f2145c = (measuredWidth / 2) + ((i19 + i22) + iMin) > i21;
                    float f2 = iMin;
                    int i23 = (int) (this.f2111g * f2);
                    i13 = i22 + i23 + i19;
                    this.f2111g = i23 / f2;
                } else {
                    if (!this.f2109e || (i14 = this.f2114k) == 0) {
                        i13 = paddingRight;
                    } else {
                        i15 = (int) ((1.0f - this.f2111g) * i14);
                        i13 = paddingRight;
                    }
                    if (zB) {
                        i17 = (i18 - i13) + i15;
                        i16 = i17 - measuredWidth;
                    } else {
                        i16 = i13 - i15;
                        i17 = i16 + measuredWidth;
                    }
                    childAt.layout(i16, paddingTop, i17, childAt.getMeasuredHeight() + paddingTop);
                    foldingFeature = this.f2124u;
                    if (foldingFeature == null && foldingFeature.a() == FoldingFeature.Orientation.f2372b && this.f2124u.c()) {
                        iWidth = this.f2124u.b().width();
                    } else {
                        iWidth = 0;
                    }
                    paddingRight = Math.abs(iWidth) + childAt.getWidth() + paddingRight;
                    i19 = i13;
                }
                i15 = 0;
                if (zB) {
                    i17 = (i18 - i13) + i15;
                    i16 = i17 - measuredWidth;
                } else {
                    i16 = i13 - i15;
                    i17 = i16 + measuredWidth;
                }
                childAt.layout(i16, paddingTop, i17, childAt.getMeasuredHeight() + paddingTop);
                foldingFeature = this.f2124u;
                if (foldingFeature == null) {
                    iWidth = 0;
                } else {
                    iWidth = 0;
                }
                paddingRight = Math.abs(iWidth) + childAt.getWidth() + paddingRight;
                i19 = i13;
            }
        }
        if (this.f2120q) {
            if (this.f2109e && this.f2114k != 0) {
                d(this.f2111g);
            }
            f(this.f2110f);
        }
        this.f2120q = false;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0089 A[PHI: r17
      0x0089: PHI (r17v2 float) = (r17v1 float), (r17v3 float) binds: [B:19:0x007f, B:21:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ad  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v19 */
    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        int paddingTop;
        int iMin;
        int i11;
        int iMax;
        int iMakeMeasureSpec;
        int i12;
        ArrayList arrayList;
        int i13;
        int minimumWidth;
        int iMax2;
        int i14;
        int iMakeMeasureSpec2;
        int measuredHeight;
        boolean z10;
        int i15;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        ?? r10 = 0;
        if (mode2 != Integer.MIN_VALUE) {
            iMin = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        }
        int iMax3 = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f2110f = null;
        int i16 = 0;
        boolean z11 = false;
        int i17 = iMax3;
        float f2 = 0.0f;
        int i18 = 1;
        while (true) {
            i11 = 8;
            if (i16 >= childCount) {
                break;
            }
            View childAt = getChildAt(i16);
            h hVar = (h) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                hVar.f2145c = r10;
            } else {
                float f10 = hVar.f2143a;
                if (f10 > 0.0f) {
                    f2 += f10;
                    if (((ViewGroup.MarginLayoutParams) hVar).width != 0) {
                        iMax2 = Math.max(iMax3 - (((ViewGroup.MarginLayoutParams) hVar).leftMargin + ((ViewGroup.MarginLayoutParams) hVar).rightMargin), (int) r10);
                        i14 = ((ViewGroup.MarginLayoutParams) hVar).width;
                        if (i14 == -2) {
                            if (mode == 0) {
                                i15 = mode;
                            } else {
                                i15 = Integer.MIN_VALUE;
                            }
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i15);
                        } else if (i14 == -1) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
                        } else {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                        }
                        childAt.measure(iMakeMeasureSpec2, ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) hVar).height));
                        int measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                        if (measuredHeight > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                iMin = Math.min(measuredHeight, paddingTop);
                            } else if (mode2 == 0) {
                                iMin = measuredHeight;
                            }
                        }
                        i17 -= measuredWidth;
                        if (i16 != 0) {
                            if (i17 < 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            hVar.f2144b = z10;
                            z11 |= z10;
                            if (z10) {
                                this.f2110f = childAt;
                            }
                        }
                    }
                } else {
                    iMax2 = Math.max(iMax3 - (((ViewGroup.MarginLayoutParams) hVar).leftMargin + ((ViewGroup.MarginLayoutParams) hVar).rightMargin), (int) r10);
                    i14 = ((ViewGroup.MarginLayoutParams) hVar).width;
                    if (i14 == -2) {
                        if (mode == 0) {
                            i15 = mode;
                        } else {
                            i15 = Integer.MIN_VALUE;
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i15);
                    } else if (i14 == -1) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
                    } else {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec2, ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) hVar).height));
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (measuredHeight > iMin) {
                        if (mode2 == Integer.MIN_VALUE) {
                            iMin = Math.min(measuredHeight, paddingTop);
                        } else if (mode2 == 0) {
                            iMin = measuredHeight;
                        }
                    }
                    i17 -= measuredWidth2;
                    if (i16 != 0) {
                        if (i17 < 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        hVar.f2144b = z10;
                        z11 |= z10;
                        if (z10) {
                            this.f2110f = childAt;
                        }
                    }
                }
            }
            i16++;
            r10 = 0;
        }
        if (z11 || f2 > 0.0f) {
            int i19 = 0;
            while (i19 < childCount) {
                View childAt2 = getChildAt(i19);
                if (childAt2.getVisibility() == i11) {
                    i12 = i19;
                } else {
                    h hVar2 = (h) childAt2.getLayoutParams();
                    int i20 = ((ViewGroup.MarginLayoutParams) hVar2).width;
                    float f11 = hVar2.f2143a;
                    int measuredWidth3 = (i20 != 0 || f11 <= 0.0f) ? childAt2.getMeasuredWidth() : 0;
                    if (z11) {
                        iMax = iMax3 - (((ViewGroup.MarginLayoutParams) hVar2).leftMargin + ((ViewGroup.MarginLayoutParams) hVar2).rightMargin);
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else if (f11 > 0.0f) {
                        iMax = measuredWidth3 + ((int) ((f11 * Math.max(0, i17)) / f2));
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        iMax = measuredWidth3;
                        iMakeMeasureSpec = 0;
                    }
                    int paddingBottom = getPaddingBottom() + getPaddingTop();
                    h hVar3 = (h) childAt2.getLayoutParams();
                    i12 = i19;
                    int iMakeMeasureSpec3 = (((ViewGroup.MarginLayoutParams) hVar3).width != 0 || hVar3.f2143a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824) : ViewGroup.getChildMeasureSpec(i10, paddingBottom, ((ViewGroup.MarginLayoutParams) hVar3).height);
                    if (measuredWidth3 != iMax) {
                        childAt2.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                measuredHeight2 = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 == 0) {
                            }
                            iMin = measuredHeight2;
                        }
                    }
                }
                i19 = i12 + 1;
                i11 = 8;
            }
        }
        FoldingFeature foldingFeature = this.f2124u;
        if (foldingFeature == null || !foldingFeature.c() || this.f2124u.b().left == 0 || this.f2124u.b().top != 0) {
            arrayList = null;
        } else {
            FoldingFeature foldingFeature2 = this.f2124u;
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            int i21 = iArr[0];
            Rect rect = new Rect(i21, iArr[1], getWidth() + i21, getWidth() + iArr[1]);
            Rect rect2 = new Rect(foldingFeature2.b());
            boolean zIntersect = rect2.intersect(rect);
            if (!(rect2.width() == 0 && rect2.height() == 0) && zIntersect) {
                rect2.offset(-iArr[0], -iArr[1]);
            } else {
                rect2 = null;
            }
            if (rect2 == null) {
                arrayList = null;
            } else {
                Rect rect3 = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), rect2.left), getHeight() - getPaddingBottom());
                int width = getWidth() - getPaddingRight();
                arrayList = new ArrayList(Arrays.asList(rect3, new Rect(Math.min(width, rect2.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
            }
        }
        if (arrayList != null && !z11) {
            int i22 = 0;
            while (i22 < childCount) {
                View childAt3 = getChildAt(i22);
                if (childAt3.getVisibility() != 8) {
                    Rect rect4 = (Rect) arrayList.get(i22);
                    h hVar4 = (h) childAt3.getLayoutParams();
                    int i23 = ((ViewGroup.MarginLayoutParams) hVar4).leftMargin + ((ViewGroup.MarginLayoutParams) hVar4).rightMargin;
                    int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect4.width(), Integer.MIN_VALUE), iMakeMeasureSpec4);
                    if ((childAt3.getMeasuredWidthAndState() & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != i18) {
                        boolean z12 = childAt3 instanceof k;
                        if (z12) {
                            View childAt4 = ((k) childAt3).getChildAt(0);
                            WeakHashMap weakHashMap = o0.f6329a;
                            minimumWidth = childAt4.getMinimumWidth();
                        } else {
                            WeakHashMap weakHashMap2 = o0.f6329a;
                            minimumWidth = childAt3.getMinimumWidth();
                        }
                        if (minimumWidth != 0) {
                            if (rect4.width() < (z12 ? ((k) childAt3).getChildAt(0).getMinimumWidth() : childAt3.getMinimumWidth())) {
                            }
                        }
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect4.width(), 1073741824), iMakeMeasureSpec4);
                    }
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(iMax3 - i23, 1073741824), iMakeMeasureSpec4);
                    if (i22 != 0) {
                        i13 = 1;
                        hVar4.f2144b = true;
                        this.f2110f = childAt3;
                        z11 = true;
                    }
                    i22 += i13;
                    i18 = i13;
                }
                i13 = 1;
                i22 += i13;
                i18 = i13;
            }
        }
        boolean z13 = z11;
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + iMin);
        this.f2109e = z13;
        o0.e eVar = this.f2118o;
        if (eVar.f7453a == 0 || z13) {
            return;
        }
        eVar.a();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f2127a) {
            if (!this.f2109e) {
                this.f2119p = true;
            }
            if (this.f2120q || e(0.0f)) {
                this.f2119p = true;
            }
        } else {
            if (!this.f2109e) {
                this.f2119p = false;
            }
            if (this.f2120q || e(1.0f)) {
                this.f2119p = false;
            }
        }
        this.f2119p = savedState.f2127a;
        setLockMode(savedState.f2128b);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2127a = this.f2109e ? c() : this.f2119p;
        savedState.f2128b = this.f2123t;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 != i11) {
            this.f2120q = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f2109e) {
            return super.onTouchEvent(motionEvent);
        }
        o0.e eVar = this.f2118o;
        eVar.m(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f2115l = x5;
            this.f2116m = y5;
            return true;
        }
        if (actionMasked == 1 && a(this.f2110f)) {
            float x7 = motionEvent.getX();
            float y6 = motionEvent.getY();
            float f2 = x7 - this.f2115l;
            float f10 = y6 - this.f2116m;
            int i7 = eVar.f7454b;
            if ((f10 * f10) + (f2 * f2) < i7 * i7 && o0.e.l(this.f2110f, (int) x7, (int) y6)) {
                if (!this.f2109e) {
                    this.f2119p = false;
                }
                if (this.f2120q || e(1.0f)) {
                    this.f2119p = false;
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (view.getParent() instanceof k) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f2109e) {
            return;
        }
        this.f2119p = view == this.f2110f;
    }

    @Deprecated
    public void setCoveredFadeColor(int i7) {
        this.f2107b = i7;
    }

    public final void setLockMode(int i7) {
        this.f2123t = i7;
    }

    @Deprecated
    public void setPanelSlideListener(i iVar) {
        if (iVar != null) {
            this.f2117n.add(iVar);
        }
    }

    public void setParallaxDistance(int i7) {
        this.f2114k = i7;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.f2108c = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.d = drawable;
    }

    @Deprecated
    public void setShadowResource(int i7) {
        setShadowDrawableLeft(getResources().getDrawable(i7));
    }

    public void setShadowResourceLeft(int i7) {
        setShadowDrawableLeft(y.a.b(getContext(), i7));
    }

    public void setShadowResourceRight(int i7) {
        setShadowDrawableRight(y.a.b(getContext(), i7));
    }

    @Deprecated
    public void setSliderFadeColor(int i7) {
        this.f2106a = i7;
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2106a = 0;
        this.f2111g = 1.0f;
        this.f2117n = new CopyOnWriteArrayList();
        this.f2120q = true;
        this.f2121r = new Rect();
        this.f2122s = new ArrayList();
        this.f2125v = new r7.b(this);
        float f2 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        o0.j(this, new f(this));
        setImportantForAccessibility(1);
        o0.e eVar = new o0.e(getContext(), this, new g(this));
        eVar.f7454b = (int) (2.0f * eVar.f7454b);
        this.f2118o = eVar;
        eVar.f7464n = f2 * 400.0f;
        WindowInfoTracker.f2422a.getClass();
        setFoldingFeatureObserver(new e(WindowInfoTracker.Companion.a(context), y.c.a(context)));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        h hVar = new h(context, attributeSet);
        hVar.f2143a = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.d);
        hVar.f2143a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }
}
