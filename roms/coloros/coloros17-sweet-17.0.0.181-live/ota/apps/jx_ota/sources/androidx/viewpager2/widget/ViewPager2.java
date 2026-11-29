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
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.e1;
import androidx.viewpager2.R$styleable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f2372b;
    public final b c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f2374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f2375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f2377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f2378j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public m f2379p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public e f2380r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f2381s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public fa.j f2382t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f2383u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public a1 f2384v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2385w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2386y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public jc.i f2387z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new o();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2389b;
        public Parcelable c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f2388a);
            parcel.writeInt(this.f2389b);
            parcel.writeParcelable(this.c, i9);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f2371a = new Rect();
        this.f2372b = new Rect();
        this.c = new b(0);
        this.f2373e = false;
        this.f2374f = new f(this, 0);
        this.f2376h = -1;
        this.f2384v = null;
        this.f2385w = false;
        this.x = true;
        this.f2386y = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i9 = 1;
        int i10 = 2;
        int i11 = 0;
        jc.i iVar = new jc.i();
        iVar.d = this;
        iVar.f10448a = new j8.b(iVar, i10);
        iVar.f10449b = new j8.c(iVar);
        this.f2387z = iVar;
        n nVar = new n(this, context);
        this.f2378j = nVar;
        WeakHashMap weakHashMap = t0.f1408a;
        nVar.setId(f0.a());
        this.f2378j.setDescendantFocusability(131072);
        j jVar = new j(this, i11);
        this.f2375g = jVar;
        this.f2378j.setLayoutManager(jVar);
        this.f2378j.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f2378j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f2378j.addOnChildAttachStateChangeListener(new h(0));
            e eVar = new e(this);
            this.f2380r = eVar;
            this.f2382t = new fa.j(eVar, i10);
            m mVar = new m(this, i11);
            this.f2379p = mVar;
            mVar.b(this.f2378j);
            this.f2378j.addOnScrollListener(this.f2380r);
            b bVar = new b(0);
            this.f2381s = bVar;
            this.f2380r.f2403j = bVar;
            g gVar = new g(this, i11);
            g gVar2 = new g(this, i9);
            ((ArrayList) bVar.f2392b).add(gVar);
            ((ArrayList) this.f2381s.f2392b).add(gVar2);
            jc.i iVar2 = this.f2387z;
            n nVar2 = this.f2378j;
            iVar2.getClass();
            e0.s(nVar2, 2);
            iVar2.c = new f(iVar2, i9);
            ViewPager2 viewPager2 = (ViewPager2) iVar2.d;
            if (e0.c(viewPager2) == 0) {
                e0.s(viewPager2, 1);
            }
            b bVar2 = this.f2381s;
            ((ArrayList) bVar2.f2392b).add(this.c);
            c cVar = new c(this.f2375g, 0);
            this.f2383u = cVar;
            ((ArrayList) this.f2381s.f2392b).add(cVar);
            n nVar3 = this.f2378j;
            attachViewToParent(nVar3, 0, nVar3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b() {
        androidx.recyclerview.widget.t0 adapter;
        if (this.f2376h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f2377i != null) {
            this.f2377i = null;
        }
        int iMax = Math.max(0, Math.min(this.f2376h, adapter.getItemCount() - 1));
        this.d = iMax;
        this.f2376h = -1;
        this.f2378j.scrollToPosition(iMax);
        this.f2387z.e();
    }

    public final void c(int i9) {
        b bVar;
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f2376h != -1) {
                this.f2376h = Math.max(i9, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i9, 0), adapter.getItemCount() - 1);
        int i10 = this.d;
        if ((iMin == i10 && this.f2380r.d == 0) || iMin == i10) {
            return;
        }
        double d = i10;
        this.d = iMin;
        this.f2387z.e();
        e eVar = this.f2380r;
        if (eVar.d != 0) {
            eVar.e();
            d dVar = (d) eVar.f2406m;
            d = ((double) dVar.f2394a) + ((double) dVar.f2395b);
        }
        e eVar2 = this.f2380r;
        eVar2.getClass();
        eVar2.c = 2;
        boolean z10 = eVar2.f2399f != iMin;
        eVar2.f2399f = iMin;
        eVar2.a(2);
        if (z10 && (bVar = (b) eVar2.f2403j) != null) {
            bVar.c(iMin);
        }
        double d10 = iMin;
        if (Math.abs(d10 - d) <= 3.0d) {
            this.f2378j.smoothScrollToPosition(iMin);
            return;
        }
        this.f2378j.scrollToPosition(d10 > d ? iMin - 3 : iMin + 3);
        n nVar = this.f2378j;
        nVar.post(new androidx.emoji2.text.h((RecyclerView) nVar, iMin, 1));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i9) {
        return this.f2378j.canScrollHorizontally(i9);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i9) {
        return this.f2378j.canScrollVertically(i9);
    }

    public final void d() {
        m mVar = this.f2379p;
        if (mVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewG = mVar.g(this.f2375g);
        if (viewG == null) {
            return;
        }
        this.f2375g.getClass();
        int iJ = e1.J(viewG);
        if (iJ != this.d && getScrollState() == 0) {
            this.f2381s.c(iJ);
        }
        this.f2373e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i9 = ((SavedState) parcelable).f2388a;
            sparseArray.put(this.f2378j.getId(), sparseArray.get(i9));
            sparseArray.remove(i9);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f2387z.getClass();
        this.f2387z.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public androidx.recyclerview.widget.t0 getAdapter() {
        return this.f2378j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.f2378j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f2386y;
    }

    public int getOrientation() {
        return this.f2375g.f1989p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        n nVar = this.f2378j;
        if (getOrientation() == 0) {
            height = nVar.getWidth() - nVar.getPaddingLeft();
            paddingBottom = nVar.getPaddingRight();
        } else {
            height = nVar.getHeight() - nVar.getPaddingTop();
            paddingBottom = nVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f2380r.d;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.f2387z.d;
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
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(itemCount, itemCount2, 0).f31a);
        androidx.recyclerview.widget.t0 adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.x) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(Segment.SIZE);
        }
        if (viewPager2.d < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int measuredWidth = this.f2378j.getMeasuredWidth();
        int measuredHeight = this.f2378j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f2371a;
        rect.left = paddingLeft;
        rect.right = (i11 - i9) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i12 - i10) - getPaddingBottom();
        Rect rect2 = this.f2372b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f2378j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f2373e) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        measureChild(this.f2378j, i9, i10);
        int measuredWidth = this.f2378j.getMeasuredWidth();
        int measuredHeight = this.f2378j.getMeasuredHeight();
        int measuredState = this.f2378j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i9, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i10, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2376h = savedState.f2389b;
        this.f2377i = savedState.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2388a = this.f2378j.getId();
        int i9 = this.f2376h;
        if (i9 == -1) {
            i9 = this.d;
        }
        savedState.f2389b = i9;
        Parcelable parcelable = this.f2377i;
        if (parcelable != null) {
            savedState.c = parcelable;
        } else {
            this.f2378j.getAdapter();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i9, Bundle bundle) {
        this.f2387z.getClass();
        if (i9 != 8192 && i9 != 4096) {
            return super.performAccessibilityAction(i9, bundle);
        }
        jc.i iVar = this.f2387z;
        iVar.getClass();
        if (i9 != 8192 && i9 != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = (ViewPager2) iVar.d;
        int currentItem = i9 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.x) {
            viewPager2.c(currentItem);
        }
        return true;
    }

    public void setAdapter(androidx.recyclerview.widget.t0 t0Var) {
        androidx.recyclerview.widget.t0 adapter = this.f2378j.getAdapter();
        jc.i iVar = this.f2387z;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((f) iVar.c);
        } else {
            iVar.getClass();
        }
        f fVar = this.f2374f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(fVar);
        }
        this.f2378j.setAdapter(t0Var);
        this.d = 0;
        b();
        jc.i iVar2 = this.f2387z;
        iVar2.e();
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver((f) iVar2.c);
        }
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver(fVar);
        }
    }

    public void setCurrentItem(int i9) {
        Object obj = this.f2382t.f8911b;
        c(i9);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i9) {
        super.setLayoutDirection(i9);
        this.f2387z.e();
    }

    public void setOffscreenPageLimit(int i9) {
        if (i9 < 1 && i9 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f2386y = i9;
        this.f2378j.requestLayout();
    }

    public void setOrientation(int i9) {
        this.f2375g.e1(i9);
        this.f2387z.e();
    }

    public void setPageTransformer(l lVar) {
        if (lVar != null) {
            if (!this.f2385w) {
                this.f2384v = this.f2378j.getItemAnimator();
                this.f2385w = true;
            }
            this.f2378j.setItemAnimator(null);
        } else if (this.f2385w) {
            this.f2378j.setItemAnimator(this.f2384v);
            this.f2384v = null;
            this.f2385w = false;
        }
        this.f2383u.getClass();
        if (lVar == null) {
            return;
        }
        this.f2383u.getClass();
        this.f2383u.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.x = z10;
        this.f2387z.e();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2371a = new Rect();
        this.f2372b = new Rect();
        this.c = new b(0);
        this.f2373e = false;
        this.f2374f = new f(this, 0);
        this.f2376h = -1;
        this.f2384v = null;
        this.f2385w = false;
        this.x = true;
        this.f2386y = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f2371a = new Rect();
        this.f2372b = new Rect();
        this.c = new b(0);
        this.f2373e = false;
        this.f2374f = new f(this, 0);
        this.f2376h = -1;
        this.f2384v = null;
        this.f2385w = false;
        this.x = true;
        this.f2386y = -1;
        a(context, attributeSet);
    }
}
