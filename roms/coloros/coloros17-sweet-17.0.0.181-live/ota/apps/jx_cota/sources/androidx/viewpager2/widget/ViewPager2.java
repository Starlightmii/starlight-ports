package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.emoji2.text.t;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.w0;
import androidx.viewpager2.R$styleable;
import i0.o0;
import java.util.WeakHashMap;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f2268c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f2271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f2273i;
    public o j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f2274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f2275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f2276m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n0 f2277n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f2278o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public w0 f2279p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2280q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2281r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2282s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t f2283t;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f2286c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f2284a);
            parcel.writeInt(this.f2285b);
            parcel.writeParcelable(this.f2286c, i7);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f2266a = new Rect();
        this.f2267b = new Rect();
        this.f2268c = new c(0);
        this.f2269e = false;
        this.f2270f = new g(0, this);
        this.f2272h = -1;
        this.f2279p = null;
        this.f2280q = false;
        this.f2281r = true;
        this.f2282s = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i7 = 1;
        int i10 = 0;
        this.f2283t = new t(this);
        o oVar = new o(this, context);
        this.j = oVar;
        WeakHashMap weakHashMap = o0.f6329a;
        oVar.setId(View.generateViewId());
        this.j.setDescendantFocusability(131072);
        k kVar = new k(this, i10);
        this.f2271g = kVar;
        this.j.setLayoutManager(kVar);
        this.j.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.j.addOnChildAttachStateChangeListener(new i(0));
            f fVar = new f(this);
            this.f2275l = fVar;
            this.f2277n = new n0(fVar);
            n nVar = new n(this, i10);
            this.f2274k = nVar;
            nVar.b(this.j);
            this.j.addOnScrollListener(this.f2275l);
            c cVar = new c(0);
            this.f2276m = cVar;
            this.f2275l.j = cVar;
            h hVar = new h(this, i10);
            h hVar2 = new h(this, i7);
            cVar.f2290b.add(hVar);
            this.f2276m.f2290b.add(hVar2);
            t tVar = this.f2283t;
            o oVar2 = this.j;
            tVar.getClass();
            oVar2.setImportantForAccessibility(2);
            tVar.d = new g(i7, tVar);
            ViewPager2 viewPager2 = (ViewPager2) tVar.f1415e;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            c cVar2 = this.f2276m;
            cVar2.f2290b.add(this.f2268c);
            d dVar = new d(this.f2271g, 0);
            this.f2278o = dVar;
            this.f2276m.f2290b.add(dVar);
            o oVar3 = this.j;
            attachViewToParent(oVar3, 0, oVar3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b() {
        p0 adapter;
        if (this.f2272h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f2273i != null) {
            this.f2273i = null;
        }
        int iMax = Math.max(0, Math.min(this.f2272h, adapter.getItemCount() - 1));
        this.d = iMax;
        this.f2272h = -1;
        this.j.scrollToPosition(iMax);
        this.f2283t.e();
    }

    public final void c(int i7) {
        c cVar;
        p0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f2272h != -1) {
                this.f2272h = Math.max(i7, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i7, 0), adapter.getItemCount() - 1);
        int i10 = this.d;
        if ((iMin == i10 && this.f2275l.d == 0) || iMin == i10) {
            return;
        }
        double d = i10;
        this.d = iMin;
        this.f2283t.e();
        f fVar = this.f2275l;
        if (fVar.d != 0) {
            fVar.e();
            e eVar = (e) fVar.f2305m;
            d = ((double) eVar.f2292a) + ((double) eVar.f2293b);
        }
        f fVar2 = this.f2275l;
        fVar2.getClass();
        fVar2.f2297c = 2;
        boolean z10 = fVar2.f2299f != iMin;
        fVar2.f2299f = iMin;
        fVar2.a(2);
        if (z10 && (cVar = (c) fVar2.j) != null) {
            cVar.c(iMin);
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.j.smoothScrollToPosition(iMin);
            return;
        }
        this.j.scrollToPosition(d2 > d ? iMin - 3 : iMin + 3);
        o oVar = this.j;
        oVar.post(new a8.c(oVar, iMin, 3));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return this.j.canScrollHorizontally(i7);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        return this.j.canScrollVertically(i7);
    }

    public final void d() {
        n nVar = this.f2274k;
        if (nVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewG = nVar.g(this.f2271g);
        if (viewG == null) {
            return;
        }
        this.f2271g.getClass();
        int iJ = a1.J(viewG);
        if (iJ != this.d && getScrollState() == 0) {
            this.f2276m.c(iJ);
        }
        this.f2269e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i7 = ((SavedState) parcelable).f2284a;
            sparseArray.put(this.j.getId(), sparseArray.get(i7));
            sparseArray.remove(i7);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f2283t.getClass();
        this.f2283t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public p0 getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2282s;
    }

    public int getOrientation() {
        return this.f2271g.f1799p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        o oVar = this.j;
        if (getOrientation() == 0) {
            height = oVar.getWidth() - oVar.getPaddingLeft();
            paddingBottom = oVar.getPaddingRight();
        } else {
            height = oVar.getHeight() - oVar.getPaddingTop();
            paddingBottom = oVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2275l.d;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f2283t.f1415e;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 0;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(itemCount, itemCount2, 0).f8511a);
        p0 adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.f2281r) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.d < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f2266a;
        rect.left = paddingLeft;
        rect.right = (i11 - i7) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i12 - i10) - getPaddingBottom();
        Rect rect2 = this.f2267b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f2269e) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        measureChild(this.j, i7, i10);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i7, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2272h = savedState.f2285b;
        this.f2273i = savedState.f2286c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2284a = this.j.getId();
        int i7 = this.f2272h;
        if (i7 == -1) {
            i7 = this.d;
        }
        savedState.f2285b = i7;
        Parcelable parcelable = this.f2273i;
        if (parcelable != null) {
            savedState.f2286c = parcelable;
            return savedState;
        }
        this.j.getAdapter();
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i7, Bundle bundle) {
        this.f2283t.getClass();
        if (i7 != 8192 && i7 != 4096) {
            return super.performAccessibilityAction(i7, bundle);
        }
        t tVar = this.f2283t;
        tVar.getClass();
        if (i7 != 8192 && i7 != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = (ViewPager2) tVar.f1415e;
        int currentItem = i7 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.f2281r) {
            viewPager2.c(currentItem);
        }
        return true;
    }

    public void setAdapter(p0 p0Var) {
        p0 adapter = this.j.getAdapter();
        t tVar = this.f2283t;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((g) tVar.d);
        } else {
            tVar.getClass();
        }
        g gVar = this.f2270f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(gVar);
        }
        this.j.setAdapter(p0Var);
        this.d = 0;
        b();
        t tVar2 = this.f2283t;
        tVar2.e();
        if (p0Var != null) {
            p0Var.registerAdapterDataObserver((g) tVar2.d);
        }
        if (p0Var != null) {
            p0Var.registerAdapterDataObserver(gVar);
        }
    }

    public void setCurrentItem(int i7) {
        Object obj = this.f2277n.f8585a;
        c(i7);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        super.setLayoutDirection(i7);
        this.f2283t.e();
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1 && i7 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2282s = i7;
        this.j.requestLayout();
    }

    public void setOrientation(int i7) {
        this.f2271g.e1(i7);
        this.f2283t.e();
    }

    public void setPageTransformer(m mVar) {
        if (mVar != null) {
            if (!this.f2280q) {
                this.f2279p = this.j.getItemAnimator();
                this.f2280q = true;
            }
            this.j.setItemAnimator(null);
        } else if (this.f2280q) {
            this.j.setItemAnimator(this.f2279p);
            this.f2279p = null;
            this.f2280q = false;
        }
        this.f2278o.getClass();
        if (mVar == null) {
            return;
        }
        this.f2278o.getClass();
        this.f2278o.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f2281r = z10;
        this.f2283t.e();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2266a = new Rect();
        this.f2267b = new Rect();
        this.f2268c = new c(0);
        this.f2269e = false;
        this.f2270f = new g(0, this);
        this.f2272h = -1;
        this.f2279p = null;
        this.f2280q = false;
        this.f2281r = true;
        this.f2282s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2266a = new Rect();
        this.f2267b = new Rect();
        this.f2268c = new c(0);
        this.f2269e = false;
        this.f2270f = new g(0, this);
        this.f2272h = -1;
        this.f2279p = null;
        this.f2280q = false;
        this.f2281r = true;
        this.f2282s = -1;
        a(context, attributeSet);
    }
}
