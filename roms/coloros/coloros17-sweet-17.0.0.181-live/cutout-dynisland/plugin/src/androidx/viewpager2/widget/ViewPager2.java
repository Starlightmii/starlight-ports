package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.r8.AbstractC0100cj;
import com.oplus.systemui.plugins.r8.C0162eq;
import com.oplus.systemui.plugins.r8.C0190fq;
import com.oplus.systemui.plugins.r8.C0218gq;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0301jq;
import com.oplus.systemui.plugins.r8.C0357lq;
import com.oplus.systemui.plugins.r8.C0413nq;
import com.oplus.systemui.plugins.r8.C0441oq;
import com.oplus.systemui.plugins.r8.C0469pq;
import com.oplus.systemui.plugins.r8.C0630vk;
import com.oplus.systemui.plugins.r8.C0658wk;
import com.oplus.systemui.plugins.r8.Gh;
import com.oplus.systemui.plugins.r8.InterfaceC0385mq;
import com.oplus.systemui.plugins.r8.RunnableC0619v9;
import com.oplus.systemui.plugins.r8.Vp;
import com.oplus.systemui.plugins.r8.Y6;
import com.oplus.systemui.plugins.r8.Yp;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public final Rect b;
    public final Rect c;
    public final Y6 d;
    public int e;
    public boolean f;
    public final C0162eq g;
    public final C0301jq h;
    public int i;
    public Parcelable j;
    public final C0441oq k;
    public final C0413nq l;
    public final C0658wk m;
    public final Y6 n;
    public final C0248i0 o;
    public final Gh p;
    public RecyclerView.ItemAnimator q;
    public boolean r;
    public boolean s;
    public int t;
    public final C0357lq u;

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = new Rect();
        Y6 y6 = new Y6();
        this.d = y6;
        int i = 0;
        this.f = false;
        this.g = new C0162eq(i, this);
        this.i = -1;
        this.q = null;
        this.r = false;
        int i2 = 1;
        this.s = true;
        this.t = -1;
        this.u = new C0357lq(this);
        C0441oq c0441oq = new C0441oq(this, context);
        this.k = c0441oq;
        c0441oq.setId(View.generateViewId());
        this.k.setDescendantFocusability(131072);
        C0301jq c0301jq = new C0301jq(this, context);
        this.h = c0301jq;
        this.k.setLayoutManager(c0301jq);
        this.k.setScrollingTouchSlop(1);
        int[] iArr = AbstractC0100cj.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.k.addOnChildAttachStateChangeListener(new C0218gq());
            C0658wk c0658wk = new C0658wk(this);
            this.m = c0658wk;
            this.o = new C0248i0(8, c0658wk);
            C0413nq c0413nq = new C0413nq(this);
            this.l = c0413nq;
            c0413nq.attachToRecyclerView(this.k);
            this.k.addOnScrollListener(this.m);
            Y6 y7 = new Y6();
            this.n = y7;
            this.m.a = y7;
            C0190fq c0190fq = new C0190fq(this, i);
            C0190fq c0190fq2 = new C0190fq(this, i2);
            ((ArrayList) y7.b).add(c0190fq);
            ((ArrayList) this.n.b).add(c0190fq2);
            C0357lq c0357lq = this.u;
            C0441oq c0441oq2 = this.k;
            c0357lq.getClass();
            c0441oq2.setImportantForAccessibility(2);
            c0357lq.c = new C0162eq(i2, c0357lq);
            ViewPager2 viewPager2 = c0357lq.d;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.n.b).add(y6);
            Gh gh = new Gh(this.h);
            this.p = gh;
            ((ArrayList) this.n.b).add(gh);
            C0441oq c0441oq3 = this.k;
            attachViewToParent(c0441oq3, 0, c0441oq3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void a() {
        if (this.p.b == null) {
            return;
        }
        C0658wk c0658wk = this.m;
        c0658wk.c();
        C0630vk c0630vk = c0658wk.g;
        double d = ((double) c0630vk.a) + ((double) c0630vk.b);
        int i = (int) d;
        float f = (float) (d - ((double) i));
        this.p.b(f, i, Math.round(getPageSize() * f));
    }

    public final void b() {
        RecyclerView.Adapter adapter;
        if (this.i == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.j != null) {
            this.j = null;
        }
        int iMax = Math.max(0, Math.min(this.i, adapter.getItemCount() - 1));
        this.e = iMax;
        this.i = -1;
        this.k.scrollToPosition(iMax);
        this.u.a();
    }

    public final void c(int i, boolean z) {
        Y6 y6;
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.i != -1) {
                this.i = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i2 = this.e;
        if (iMin == i2 && this.m.f == 0) {
            return;
        }
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.e = iMin;
        this.u.a();
        C0658wk c0658wk = this.m;
        if (c0658wk.f != 0) {
            c0658wk.c();
            C0630vk c0630vk = c0658wk.g;
            d = ((double) c0630vk.a) + ((double) c0630vk.b);
        }
        C0658wk c0658wk2 = this.m;
        c0658wk2.getClass();
        c0658wk2.e = z ? 2 : 3;
        boolean z2 = c0658wk2.i != iMin;
        c0658wk2.i = iMin;
        c0658wk2.a(2);
        if (z2 && (y6 = c0658wk2.a) != null) {
            y6.c(iMin);
        }
        if (!z) {
            this.k.scrollToPosition(iMin);
            return;
        }
        double d2 = iMin;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.k.smoothScrollToPosition(iMin);
            return;
        }
        this.k.scrollToPosition(d2 > d ? iMin - 3 : iMin + 3);
        C0441oq c0441oq = this.k;
        c0441oq.post(new RunnableC0619v9(iMin, c0441oq));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.k.canScrollVertically(i);
    }

    public final void d() {
        C0413nq c0413nq = this.l;
        if (c0413nq == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = c0413nq.findSnapView(this.h);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.h.getPosition(viewFindSnapView);
        if (position != this.e && getScrollState() == 0) {
            this.n.c(position);
        }
        this.f = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof C0469pq) {
            int i = ((C0469pq) parcelable).a;
            sparseArray.put(this.k.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.u.getClass();
        this.u.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.Adapter getAdapter() {
        return this.k.getAdapter();
    }

    public int getCurrentItem() {
        return this.e;
    }

    public int getItemDecorationCount() {
        return this.k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.t;
    }

    public int getOrientation() {
        return this.h.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        C0441oq c0441oq = this.k;
        if (getOrientation() == 0) {
            height = c0441oq.getWidth() - c0441oq.getPaddingLeft();
            paddingBottom = c0441oq.getPaddingRight();
        } else {
            height = c0441oq.getHeight() - c0441oq.getPaddingTop();
            paddingBottom = c0441oq.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.m.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = this.u.d;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 1;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 1;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(itemCount, itemCount2, false, 0));
        RecyclerView.Adapter adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.s) {
            return;
        }
        if (viewPager2.e > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.e < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.b;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.c;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.k.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.k, i, i2);
        int measuredWidth = this.k.getMeasuredWidth();
        int measuredHeight = this.k.getMeasuredHeight();
        int measuredState = this.k.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0469pq)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0469pq c0469pq = (C0469pq) parcelable;
        super.onRestoreInstanceState(c0469pq.getSuperState());
        this.i = c0469pq.b;
        this.j = c0469pq.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0469pq c0469pq = new C0469pq(super.onSaveInstanceState());
        c0469pq.a = this.k.getId();
        int i = this.i;
        if (i == -1) {
            i = this.e;
        }
        c0469pq.b = i;
        Parcelable parcelable = this.j;
        if (parcelable != null) {
            c0469pq.c = parcelable;
            return c0469pq;
        }
        this.k.getAdapter();
        return c0469pq;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.u.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        C0357lq c0357lq = this.u;
        c0357lq.getClass();
        if (i != 8192 && i != 4096) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager2 = c0357lq.d;
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.s) {
            viewPager2.c(currentItem, true);
        }
        return true;
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.k.getAdapter();
        C0357lq c0357lq = this.u;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(c0357lq.c);
        } else {
            c0357lq.getClass();
        }
        C0162eq c0162eq = this.g;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(c0162eq);
        }
        this.k.setAdapter(adapter);
        this.e = 0;
        b();
        C0357lq c0357lq2 = this.u;
        c0357lq2.a();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(c0357lq2.c);
        }
        if (adapter != null) {
            adapter.registerAdapterDataObserver(c0162eq);
        }
    }

    public void setCurrentItem(int i) {
        Object obj = this.o.c;
        c(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.u.a();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.t = i;
        this.k.requestLayout();
    }

    public void setOrientation(int i) {
        this.h.setOrientation(i);
        this.u.a();
    }

    public void setPageTransformer(InterfaceC0385mq interfaceC0385mq) {
        if (interfaceC0385mq != null) {
            if (!this.r) {
                this.q = this.k.getItemAnimator();
                this.r = true;
            }
            this.k.setItemAnimator(null);
        } else if (this.r) {
            this.k.setItemAnimator(this.q);
            this.q = null;
            this.r = false;
        }
        Gh gh = this.p;
        if (interfaceC0385mq == gh.b) {
            return;
        }
        gh.b = interfaceC0385mq;
        a();
    }

    public void setUserInputEnabled(boolean z) {
        this.s = z;
        this.u.a();
    }
}
