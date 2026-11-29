package com.coui.appcompat.viewpager;

import android.annotation.SuppressLint;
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
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.emoji2.text.t;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.w0;
import androidx.viewpager2.R$styleable;
import androidx.viewpager2.widget.k;
import androidx.viewpager2.widget.m;
import androidx.viewpager2.widget.n;
import i0.o0;
import java.util.WeakHashMap;
import r8.n0;

/* JADX INFO: loaded from: classes.dex */
public class COUIViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4087c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f4088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager2.widget.f f4089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f4090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.viewpager2.widget.c f4091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4092i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f4093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Parcelable f4094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f4095m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.viewpager2.widget.c f4096n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n0 f4097o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.viewpager2.widget.d f4098p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public w0 f4099q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4100r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4101s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4102t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Interpolator f4103u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4104v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d5.g f4105w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public d f4106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f4107y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f4108z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f4111c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f4109a);
            parcel.writeInt(this.f4110b);
            parcel.writeParcelable(this.f4111c, i7);
        }
    }

    public COUIViewPager2(Context context) {
        super(context);
        this.f4085a = new Rect();
        this.f4086b = new Rect();
        this.d = false;
        this.f4091h = new androidx.viewpager2.widget.c(1);
        this.f4092i = new b(0, this);
        this.j = -1;
        this.f4099q = null;
        this.f4100r = false;
        this.f4101s = true;
        this.f4102t = -1;
        this.f4103u = new LinearInterpolator();
        this.f4104v = 500;
        this.f4106x = new d();
        this.f4107y = 0.0f;
        this.f4108z = 0.0f;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i7 = 0;
        int i10 = 1;
        this.f4090g = new t(this);
        h hVar = new h(this, context);
        this.f4088e = hVar;
        WeakHashMap weakHashMap = o0.f6329a;
        hVar.setId(View.generateViewId());
        this.f4088e.setDescendantFocusability(131072);
        k kVar = new k(this, i10);
        this.f4093k = kVar;
        this.f4088e.setLayoutManager(kVar);
        this.f4088e.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f4088e.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f4088e.addOnChildAttachStateChangeListener(new androidx.viewpager2.widget.i(1));
            androidx.viewpager2.widget.f fVar = new androidx.viewpager2.widget.f(this);
            this.f4089f = fVar;
            this.f4097o = new n0(fVar);
            n nVar = new n(this, i10);
            this.f4095m = nVar;
            nVar.b(this.f4088e);
            this.f4088e.addOnScrollListener(this.f4089f);
            androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c(1);
            this.f4096n = cVar;
            this.f4089f.j = cVar;
            c cVar2 = new c(this, i7);
            c cVar3 = new c(this, i10);
            cVar.f2290b.add(cVar2);
            this.f4096n.f2290b.add(cVar3);
            t tVar = this.f4090g;
            h hVar2 = this.f4088e;
            tVar.getClass();
            hVar2.setImportantForAccessibility(2);
            tVar.d = new b(i10, tVar);
            COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) tVar.f1415e;
            if (cOUIViewPager2.getImportantForAccessibility() == 0) {
                cOUIViewPager2.setImportantForAccessibility(1);
            }
            androidx.viewpager2.widget.c cVar4 = this.f4096n;
            cVar4.f2290b.add(this.f4091h);
            androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f4093k, 1);
            this.f4098p = dVar;
            this.f4096n.f2290b.add(dVar);
            h hVar3 = this.f4088e;
            attachViewToParent(hVar3, 0, hVar3.getLayoutParams());
            this.f4105w = new d5.g(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b() {
        p0 adapter;
        if (this.j == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f4094l != null) {
            this.f4094l = null;
        }
        int iMax = Math.max(0, Math.min(this.j, adapter.getItemCount() - 1));
        this.f4087c = iMax;
        this.j = -1;
        this.f4088e.scrollToPosition(iMax);
        this.f4090g.e();
    }

    public final void c(int i7) {
        androidx.viewpager2.widget.c cVar;
        p0 adapter = getAdapter();
        if (adapter == null) {
            if (this.j != -1) {
                this.j = Math.max(i7, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i7, 0), adapter.getItemCount() - 1);
        int i10 = this.f4087c;
        if ((iMin == i10 && this.f4089f.d == 0) || iMin == i10) {
            return;
        }
        double d = i10;
        this.f4087c = iMin;
        this.f4090g.e();
        androidx.viewpager2.widget.f fVar = this.f4089f;
        if (fVar.d != 0) {
            fVar.f();
            androidx.viewpager2.widget.e eVar = (androidx.viewpager2.widget.e) fVar.f2305m;
            d = ((double) eVar.f2292a) + ((double) eVar.f2293b);
        }
        androidx.viewpager2.widget.f fVar2 = this.f4089f;
        fVar2.getClass();
        fVar2.f2297c = 2;
        boolean z10 = fVar2.f2299f != iMin;
        fVar2.f2299f = iMin;
        fVar2.b(2);
        if (z10 && (cVar = (androidx.viewpager2.widget.c) fVar2.j) != null) {
            cVar.c(iMin);
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.f4088e.smoothScrollToPosition(iMin);
            return;
        }
        this.f4088e.scrollToPosition(d2 > d ? iMin - 3 : iMin + 3);
        h hVar = this.f4088e;
        hVar.post(new a8.c(hVar, iMin, 4));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return this.f4088e.canScrollHorizontally(i7);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        return this.f4088e.canScrollVertically(i7);
    }

    public final void d() {
        n nVar = this.f4095m;
        if (nVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewG = nVar.g(this.f4093k);
        if (viewG == null) {
            return;
        }
        this.f4093k.getClass();
        int iJ = a1.J(viewG);
        if (iJ != this.f4087c && getScrollState() == 0) {
            this.f4096n.c(iJ);
        }
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i7 = ((SavedState) parcelable).f4109a;
            sparseArray.put(this.f4088e.getId(), (Parcelable) sparseArray.get(i7));
            sparseArray.remove(i7);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f4090g.getClass();
        this.f4090g.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public p0 getAdapter() {
        return this.f4088e.getAdapter();
    }

    public d getAnimationConfig() {
        return this.f4106x;
    }

    public int getCurrentItem() {
        return this.f4087c;
    }

    public int getDuration() {
        return this.f4104v;
    }

    public Interpolator getInterpolator() {
        return this.f4103u;
    }

    public int getItemDecorationCount() {
        return this.f4088e.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4102t;
    }

    @SuppressLint({"WrongConstant"})
    public int getOrientation() {
        return this.f4093k.f1799p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        h hVar = this.f4088e;
        if (getOrientation() == 0) {
            height = hVar.getWidth() - hVar.getPaddingLeft();
            paddingBottom = hVar.getPaddingRight();
        } else {
            height = hVar.getHeight() - hVar.getPaddingTop();
            paddingBottom = hVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4089f.d;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f4090g.f1415e;
        if (cOUIViewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (cOUIViewPager2.getOrientation() == 1) {
            itemCount = cOUIViewPager2.getAdapter().getItemCount();
            itemCount2 = 0;
        } else {
            itemCount2 = cOUIViewPager2.getAdapter().getItemCount();
            itemCount = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) r7.c.e(itemCount, itemCount2, 0).f8511a);
        p0 adapter = cOUIViewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !cOUIViewPager2.f4101s) {
            return;
        }
        if (cOUIViewPager2.f4087c > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (cOUIViewPager2.f4087c < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        int measuredWidth = this.f4088e.getMeasuredWidth();
        int measuredHeight = this.f4088e.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f4085a;
        rect.left = paddingLeft;
        rect.right = (i11 - i7) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i12 - i10) - getPaddingBottom();
        Rect rect2 = this.f4086b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f4088e.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.d) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i10) {
        measureChild(this.f4088e, i7, i10);
        int measuredWidth = this.f4088e.getMeasuredWidth();
        int measuredHeight = this.f4088e.getMeasuredHeight();
        int measuredState = this.f4088e.getMeasuredState();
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
        this.j = savedState.f4110b;
        this.f4094l = savedState.f4111c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4109a = this.f4088e.getId();
        int i7 = this.j;
        if (i7 == -1) {
            i7 = this.f4087c;
        }
        savedState.f4110b = i7;
        Parcelable parcelable = this.f4094l;
        if (parcelable != null) {
            savedState.f4111c = parcelable;
            return savedState;
        }
        this.f4088e.getAdapter();
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        View viewG;
        super.onVisibilityChanged(view, i7);
        if (i7 != 0 || (viewG = this.f4095m.g(this.f4093k)) == null) {
            return;
        }
        int[] iArrC = this.f4095m.c(this.f4093k, viewG);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f4088e.smoothScrollBy(i10, iArrC[1]);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i7, Bundle bundle) {
        this.f4090g.getClass();
        if (i7 != 8192 && i7 != 4096) {
            return super.performAccessibilityAction(i7, bundle);
        }
        t tVar = this.f4090g;
        tVar.getClass();
        if (i7 != 8192 && i7 != 4096) {
            throw new IllegalStateException();
        }
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) tVar.f1415e;
        int currentItem = i7 == 8192 ? cOUIViewPager2.getCurrentItem() - 1 : cOUIViewPager2.getCurrentItem() + 1;
        if (cOUIViewPager2.f4101s) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    public void setAdapter(p0 p0Var) {
        p0 adapter = this.f4088e.getAdapter();
        t tVar = this.f4090g;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((b) tVar.d);
        } else {
            tVar.getClass();
        }
        b bVar = this.f4092i;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(bVar);
        }
        this.f4088e.setAdapter(p0Var);
        this.f4087c = 0;
        b();
        t tVar2 = this.f4090g;
        tVar2.e();
        if (p0Var != null) {
            p0Var.registerAdapterDataObserver((b) tVar2.d);
        }
        if (p0Var != null) {
            p0Var.registerAdapterDataObserver(bVar);
        }
    }

    public void setAnimationConfig(d dVar) {
        if (dVar == null) {
            dVar = new d();
        }
        this.f4106x = dVar;
    }

    public void setCurrentItem(int i7) {
        Object obj = this.f4097o.f8585a;
        c(i7);
    }

    @Deprecated
    public void setCurrentItemWithoutAnimation(int i7) {
        w4.a.c("COUIViewPager2", "call setCurrentItemWithoutAnimation item=" + i7);
        p0 adapter = getAdapter();
        if (adapter == null) {
            if (this.j != -1) {
                this.j = Math.max(i7, 0);
            }
        } else {
            if (adapter.getItemCount() <= 0) {
                return;
            }
            this.f4087c = Math.min(Math.max(i7, 0), adapter.getItemCount() - 1);
        }
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.f4088e.setDispatchEventWhileOverScrolling(z10);
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        h hVar = this.f4088e;
        if (hVar != null) {
            hVar.setDispatchEventWhileScrolling(z10);
        }
    }

    public void setDuration(int i7) {
        this.f4104v = i7;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f4103u = interpolator;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        super.setLayoutDirection(i7);
        this.f4090g.e();
    }

    public void setOffscreenPageLimit(int i7) {
        if (i7 < 1 && i7 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f4102t = i7;
        this.f4088e.requestLayout();
    }

    public void setOrientation(int i7) {
        this.f4093k.e1(i7);
        this.f4090g.e();
    }

    public void setOverScrollEnable(boolean z10) {
        this.f4088e.setOverScrollEnable(z10);
    }

    public void setPageTransformer(m mVar) {
        if (mVar != null) {
            if (!this.f4100r) {
                this.f4099q = this.f4088e.getItemAnimator();
                this.f4100r = true;
            }
            this.f4088e.setItemAnimator(null);
        } else if (this.f4100r) {
            this.f4088e.setItemAnimator(this.f4099q);
            this.f4099q = null;
            this.f4100r = false;
        }
        this.f4098p.getClass();
        if (mVar == null) {
            return;
        }
        this.f4098p.getClass();
        this.f4098p.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f4101s = z10;
        this.f4090g.e();
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4085a = new Rect();
        this.f4086b = new Rect();
        this.d = false;
        this.f4091h = new androidx.viewpager2.widget.c(1);
        this.f4092i = new b(0, this);
        this.j = -1;
        this.f4099q = null;
        this.f4100r = false;
        this.f4101s = true;
        this.f4102t = -1;
        this.f4103u = new LinearInterpolator();
        this.f4104v = 500;
        this.f4106x = new d();
        this.f4107y = 0.0f;
        this.f4108z = 0.0f;
        a(context, attributeSet);
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f4085a = new Rect();
        this.f4086b = new Rect();
        this.d = false;
        this.f4091h = new androidx.viewpager2.widget.c(1);
        this.f4092i = new b(0, this);
        this.j = -1;
        this.f4099q = null;
        this.f4100r = false;
        this.f4101s = true;
        this.f4102t = -1;
        this.f4103u = new LinearInterpolator();
        this.f4104v = 500;
        this.f4106x = new d();
        this.f4107y = 0.0f;
        this.f4108z = 0.0f;
        a(context, attributeSet);
    }
}
