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
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.t0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.e1;
import androidx.viewpager2.R$styleable;
import androidx.viewpager2.widget.l;
import androidx.viewpager2.widget.m;
import com.heytap.msp.okipc.Constants;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class COUIViewPager2 extends ViewGroup {
    public Interpolator A;
    public int B;
    public u8.a C;
    public e D;
    public float E;
    public float F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4820b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f4821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.viewpager2.widget.e f4822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ta.b f4823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.viewpager2.widget.b f4824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4826j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.viewpager2.widget.j f4827p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Parcelable f4828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f4829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public androidx.viewpager2.widget.b f4830t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j8.c f4831u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.viewpager2.widget.c f4832v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a1 f4833w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4834y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4835z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new j();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4837b;
        public Parcelable c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f4836a);
            parcel.writeInt(this.f4837b);
            parcel.writeParcelable(this.c, i9);
        }
    }

    public COUIViewPager2(Context context) {
        super(context);
        this.f4819a = new Rect();
        this.f4820b = new Rect();
        this.d = false;
        this.f4824h = new androidx.viewpager2.widget.b(1);
        this.f4825i = new b(this, 0);
        this.f4826j = -1;
        this.f4833w = null;
        this.x = false;
        this.f4834y = true;
        this.f4835z = -1;
        this.A = new LinearInterpolator();
        this.B = Constants.STATUS_INTER_ERROR;
        this.D = new e();
        this.E = 0.0f;
        this.F = 0.0f;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        int i9 = 0;
        int i10 = 1;
        this.f4823g = new ta.b(this);
        i iVar = new i(this, context);
        this.f4821e = iVar;
        WeakHashMap weakHashMap = t0.f1408a;
        iVar.setId(f0.a());
        this.f4821e.setDescendantFocusability(131072);
        androidx.viewpager2.widget.j jVar = new androidx.viewpager2.widget.j(this, i10);
        this.f4827p = jVar;
        this.f4821e.setLayoutManager(jVar);
        this.f4821e.setScrollingTouchSlop(1);
        int[] iArr = R$styleable.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.ViewPager2_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.f4821e.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f4821e.addOnChildAttachStateChangeListener(new androidx.viewpager2.widget.h(1));
            androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
            this.f4822f = eVar;
            this.f4831u = new j8.c(eVar);
            m mVar = new m(this, i10);
            this.f4829s = mVar;
            mVar.b(this.f4821e);
            this.f4821e.addOnScrollListener(this.f4822f);
            androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(1);
            this.f4830t = bVar;
            this.f4822f.f2403j = bVar;
            c cVar = new c(this, i9);
            c cVar2 = new c(this, i10);
            ((ArrayList) bVar.f2392b).add(cVar);
            ((ArrayList) this.f4830t.f2392b).add(cVar2);
            ta.b bVar2 = this.f4823g;
            i iVar2 = this.f4821e;
            bVar2.getClass();
            e0.s(iVar2, 2);
            bVar2.d = new b(bVar2, i10);
            COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) bVar2.f13183e;
            if (e0.c(cOUIViewPager2) == 0) {
                e0.s(cOUIViewPager2, 1);
            }
            androidx.viewpager2.widget.b bVar3 = this.f4830t;
            ((ArrayList) bVar3.f2392b).add(this.f4824h);
            androidx.viewpager2.widget.c cVar3 = new androidx.viewpager2.widget.c(this.f4827p, i10);
            this.f4832v = cVar3;
            ((ArrayList) this.f4830t.f2392b).add(cVar3);
            i iVar3 = this.f4821e;
            attachViewToParent(iVar3, 0, iVar3.getLayoutParams());
            this.C = new u8.a(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b() {
        androidx.recyclerview.widget.t0 adapter;
        if (this.f4826j == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f4828r != null) {
            this.f4828r = null;
        }
        int iMax = Math.max(0, Math.min(this.f4826j, adapter.getItemCount() - 1));
        this.c = iMax;
        this.f4826j = -1;
        this.f4821e.scrollToPosition(iMax);
        this.f4823g.h();
    }

    public final void c(int i9) {
        androidx.viewpager2.widget.b bVar;
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f4826j != -1) {
                this.f4826j = Math.max(i9, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i9, 0), adapter.getItemCount() - 1);
        int i10 = this.c;
        if ((iMin == i10 && this.f4822f.d == 0) || iMin == i10) {
            return;
        }
        double d = i10;
        this.c = iMin;
        this.f4823g.h();
        androidx.viewpager2.widget.e eVar = this.f4822f;
        if (eVar.d != 0) {
            eVar.f();
            androidx.viewpager2.widget.d dVar = (androidx.viewpager2.widget.d) eVar.f2406m;
            d = ((double) dVar.f2394a) + ((double) dVar.f2395b);
        }
        androidx.viewpager2.widget.e eVar2 = this.f4822f;
        eVar2.getClass();
        eVar2.c = 2;
        boolean z10 = eVar2.f2399f != iMin;
        eVar2.f2399f = iMin;
        eVar2.b(2);
        if (z10 && (bVar = (androidx.viewpager2.widget.b) eVar2.f2403j) != null) {
            bVar.c(iMin);
        }
        double d10 = iMin;
        if (Math.abs(d10 - d) <= 3.0d) {
            this.f4821e.smoothScrollToPosition(iMin);
            return;
        }
        this.f4821e.scrollToPosition(d10 > d ? iMin - 3 : iMin + 3);
        i iVar = this.f4821e;
        iVar.post(new androidx.emoji2.text.h((RecyclerView) iVar, iMin, 2));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i9) {
        return this.f4821e.canScrollHorizontally(i9);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i9) {
        return this.f4821e.canScrollVertically(i9);
    }

    public final void d() {
        m mVar = this.f4829s;
        if (mVar == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewG = mVar.g(this.f4827p);
        if (viewG == null) {
            return;
        }
        this.f4827p.getClass();
        int iJ = e1.J(viewG);
        if (iJ != this.c && getScrollState() == 0) {
            this.f4830t.c(iJ);
        }
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i9 = ((SavedState) parcelable).f4836a;
            sparseArray.put(this.f4821e.getId(), (Parcelable) sparseArray.get(i9));
            sparseArray.remove(i9);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f4823g.getClass();
        this.f4823g.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public androidx.recyclerview.widget.t0 getAdapter() {
        return this.f4821e.getAdapter();
    }

    public e getAnimationConfig() {
        return this.D;
    }

    public int getCurrentItem() {
        return this.c;
    }

    public int getDuration() {
        return this.B;
    }

    public Interpolator getInterpolator() {
        return this.A;
    }

    public int getItemDecorationCount() {
        return this.f4821e.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4835z;
    }

    @SuppressLint({"WrongConstant"})
    public int getOrientation() {
        return this.f4827p.f1989p;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        i iVar = this.f4821e;
        if (getOrientation() == 0) {
            height = iVar.getWidth() - iVar.getPaddingLeft();
            paddingBottom = iVar.getPaddingRight();
        } else {
            height = iVar.getHeight() - iVar.getPaddingTop();
            paddingBottom = iVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4822f.d;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) this.f4823g.f13183e;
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
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a0.d.o(itemCount, itemCount2, 0).f31a);
        androidx.recyclerview.widget.t0 adapter = cOUIViewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !cOUIViewPager2.f4834y) {
            return;
        }
        if (cOUIViewPager2.c > 0) {
            accessibilityNodeInfo.addAction(Segment.SIZE);
        }
        if (cOUIViewPager2.c < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int measuredWidth = this.f4821e.getMeasuredWidth();
        int measuredHeight = this.f4821e.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f4819a;
        rect.left = paddingLeft;
        rect.right = (i11 - i9) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i12 - i10) - getPaddingBottom();
        Rect rect2 = this.f4820b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f4821e.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.d) {
            d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        measureChild(this.f4821e, i9, i10);
        int measuredWidth = this.f4821e.getMeasuredWidth();
        int measuredHeight = this.f4821e.getMeasuredHeight();
        int measuredState = this.f4821e.getMeasuredState();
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
        this.f4826j = savedState.f4837b;
        this.f4828r = savedState.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4836a = this.f4821e.getId();
        int i9 = this.f4826j;
        if (i9 == -1) {
            i9 = this.c;
        }
        savedState.f4837b = i9;
        Parcelable parcelable = this.f4828r;
        if (parcelable != null) {
            savedState.c = parcelable;
        } else {
            this.f4821e.getAdapter();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException(getClass().getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        View viewG;
        super.onVisibilityChanged(view, i9);
        if (i9 != 0 || (viewG = this.f4829s.g(this.f4827p)) == null) {
            return;
        }
        int[] iArrC = this.f4829s.c(this.f4827p, viewG);
        int i10 = iArrC[0];
        if (i10 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f4821e.smoothScrollBy(i10, iArrC[1]);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i9, Bundle bundle) {
        this.f4823g.getClass();
        if (i9 != 8192 && i9 != 4096) {
            return super.performAccessibilityAction(i9, bundle);
        }
        ta.b bVar = this.f4823g;
        bVar.getClass();
        if (i9 != 8192 && i9 != 4096) {
            throw new IllegalStateException();
        }
        COUIViewPager2 cOUIViewPager2 = (COUIViewPager2) bVar.f13183e;
        int currentItem = i9 == 8192 ? cOUIViewPager2.getCurrentItem() - 1 : cOUIViewPager2.getCurrentItem() + 1;
        if (cOUIViewPager2.f4834y) {
            cOUIViewPager2.c(currentItem);
        }
        return true;
    }

    public void setAdapter(androidx.recyclerview.widget.t0 t0Var) {
        androidx.recyclerview.widget.t0 adapter = this.f4821e.getAdapter();
        ta.b bVar = this.f4823g;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((b) bVar.d);
        } else {
            bVar.getClass();
        }
        b bVar2 = this.f4825i;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(bVar2);
        }
        this.f4821e.setAdapter(t0Var);
        this.c = 0;
        b();
        ta.b bVar3 = this.f4823g;
        bVar3.h();
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver((b) bVar3.d);
        }
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver(bVar2);
        }
    }

    public void setAnimationConfig(e eVar) {
        if (eVar == null) {
            eVar = new e();
        }
        this.D = eVar;
    }

    public void setCurrentItem(int i9) {
        Object obj = this.f4831u.f10402a;
        c(i9);
    }

    @Deprecated
    public void setCurrentItemWithoutAnimation(int i9) {
        e2.a.d("COUIViewPager2", "call setCurrentItemWithoutAnimation item=" + i9);
        androidx.recyclerview.widget.t0 adapter = getAdapter();
        if (adapter == null) {
            if (this.f4826j != -1) {
                this.f4826j = Math.max(i9, 0);
            }
        } else {
            if (adapter.getItemCount() <= 0) {
                return;
            }
            this.c = Math.min(Math.max(i9, 0), adapter.getItemCount() - 1);
        }
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.f4821e.setDispatchEventWhileOverScrolling(z10);
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        i iVar = this.f4821e;
        if (iVar != null) {
            iVar.setDispatchEventWhileScrolling(z10);
        }
    }

    public void setDuration(int i9) {
        this.B = i9;
    }

    public void setInterpolator(Interpolator interpolator) {
        this.A = interpolator;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i9) {
        super.setLayoutDirection(i9);
        this.f4823g.h();
    }

    public void setOffscreenPageLimit(int i9) {
        if (i9 < 1 && i9 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f4835z = i9;
        this.f4821e.requestLayout();
    }

    public void setOrientation(int i9) {
        this.f4827p.e1(i9);
        this.f4823g.h();
    }

    public void setOverScrollEnable(boolean z10) {
        this.f4821e.setOverScrollEnable(z10);
    }

    public void setPageTransformer(l lVar) {
        if (lVar != null) {
            if (!this.x) {
                this.f4833w = this.f4821e.getItemAnimator();
                this.x = true;
            }
            this.f4821e.setItemAnimator(null);
        } else if (this.x) {
            this.f4821e.setItemAnimator(this.f4833w);
            this.f4833w = null;
            this.x = false;
        }
        this.f4832v.getClass();
        if (lVar == null) {
            return;
        }
        this.f4832v.getClass();
        this.f4832v.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f4834y = z10;
        this.f4823g.h();
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4819a = new Rect();
        this.f4820b = new Rect();
        this.d = false;
        this.f4824h = new androidx.viewpager2.widget.b(1);
        this.f4825i = new b(this, 0);
        this.f4826j = -1;
        this.f4833w = null;
        this.x = false;
        this.f4834y = true;
        this.f4835z = -1;
        this.A = new LinearInterpolator();
        this.B = Constants.STATUS_INTER_ERROR;
        this.D = new e();
        this.E = 0.0f;
        this.F = 0.0f;
        a(context, attributeSet);
    }

    public COUIViewPager2(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f4819a = new Rect();
        this.f4820b = new Rect();
        this.d = false;
        this.f4824h = new androidx.viewpager2.widget.b(1);
        this.f4825i = new b(this, 0);
        this.f4826j = -1;
        this.f4833w = null;
        this.x = false;
        this.f4834y = true;
        this.f4835z = -1;
        this.A = new LinearInterpolator();
        this.B = Constants.STATUS_INTER_ERROR;
        this.D = new e();
        this.E = 0.0f;
        this.F = 0.0f;
        a(context, attributeSet);
    }
}
