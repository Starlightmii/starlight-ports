package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.R$styleable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f2080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f2081b;
    public final d2 c;
    public final d2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s1 f2082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2090m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2091n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2092o;

    public e1() {
        c1 c1Var = new c1(this, 0);
        c1 c1Var2 = new c1(this, 1);
        this.c = new d2(c1Var);
        this.d = new d2(c1Var2);
        this.f2083f = false;
        this.f2084g = false;
        this.f2085h = true;
        this.f2086i = true;
    }

    public static int A(View view) {
        Rect rect = ((f1) view.getLayoutParams()).f2096b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int B(View view) {
        return view.getRight() + ((f1) view.getLayoutParams()).f2096b.right;
    }

    public static int C(View view) {
        return view.getTop() - ((f1) view.getLayoutParams()).f2096b.top;
    }

    public static int J(View view) {
        return ((f1) view.getLayoutParams()).f2095a.getLayoutPosition();
    }

    public static d1 K(Context context, AttributeSet attributeSet, int i9, int i10) {
        d1 d1Var = new d1();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i9, i10);
        d1Var.f2059a = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
        d1Var.f2060b = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
        d1Var.c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
        d1Var.d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
        typedArrayObtainStyledAttributes.recycle();
        return d1Var;
    }

    public static boolean O(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (i11 > 0 && i9 != i11) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i9;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i9;
        }
        return true;
    }

    public static void P(View view, int i9, int i10, int i11, int i12) {
        f1 f1Var = (f1) view.getLayoutParams();
        Rect rect = f1Var.f2096b;
        view.layout(i9 + rect.left + ((ViewGroup.MarginLayoutParams) f1Var).leftMargin, i10 + rect.top + ((ViewGroup.MarginLayoutParams) f1Var).topMargin, (i11 - rect.right) - ((ViewGroup.MarginLayoutParams) f1Var).rightMargin, (i12 - rect.bottom) - ((ViewGroup.MarginLayoutParams) f1Var).bottomMargin);
    }

    public static int g(int i9, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i10, i11) : size;
        }
        return Math.min(size, Math.max(i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(int i9, int i10, int i11, int i12, boolean z10) {
        int iMax = Math.max(0, i9 - i11);
        if (z10) {
            if (i12 >= 0) {
                i10 = 1073741824;
            } else if (i12 != -1 || (i10 != Integer.MIN_VALUE && (i10 == 0 || i10 != 1073741824))) {
                i10 = 0;
                i12 = 0;
            } else {
                i12 = iMax;
            }
        } else if (i12 >= 0) {
            i10 = 1073741824;
        } else if (i12 == -1) {
            i12 = iMax;
        } else if (i12 != -2) {
            i10 = 0;
            i12 = 0;
        } else if (i10 == Integer.MIN_VALUE || i10 == 1073741824) {
            i12 = iMax;
            i10 = Integer.MIN_VALUE;
        } else {
            i12 = iMax;
            i10 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i12, i10);
    }

    public static int y(View view) {
        return view.getBottom() + ((f1) view.getLayoutParams()).f2096b.bottom;
    }

    public static int z(View view) {
        return view.getLeft() - ((f1) view.getLayoutParams()).f2096b.left;
    }

    public final boolean A0(View view, int i9, int i10, f1 f1Var) {
        return (this.f2085h && O(view.getMeasuredWidth(), i9, ((ViewGroup.MarginLayoutParams) f1Var).width) && O(view.getMeasuredHeight(), i10, ((ViewGroup.MarginLayoutParams) f1Var).height)) ? false : true;
    }

    public abstract void B0(RecyclerView recyclerView, int i9);

    public void C0(s1 s1Var) {
        s1 s1Var2 = this.f2082e;
        if (s1Var2 != null && s1Var != s1Var2 && s1Var2.g()) {
            this.f2082e.o();
        }
        this.f2082e = s1Var;
        s1Var.n(this.f2081b, this);
    }

    public final int D() {
        RecyclerView recyclerView = this.f2081b;
        t0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public abstract boolean D0();

    public final int E() {
        RecyclerView recyclerView = this.f2081b;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        return androidx.core.view.f0.d(recyclerView);
    }

    public final int F() {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int H() {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int I() {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int L(m1 m1Var, t1 t1Var) {
        return -1;
    }

    public final void M(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((f1) view.getLayoutParams()).f2096b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f2081b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f2081b.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean N();

    public void Q(int i9) {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i9);
        }
    }

    public void R(int i9) {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i9);
        }
    }

    public void S() {
    }

    public abstract void T(RecyclerView recyclerView);

    public abstract View U(View view, int i9, m1 m1Var, t1 t1Var);

    public void V(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f2081b;
        m1 m1Var = recyclerView.mRecycler;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z10 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f2081b.canScrollVertically(-1) && !this.f2081b.canScrollHorizontally(-1) && !this.f2081b.canScrollHorizontally(1)) {
            z10 = false;
        }
        accessibilityEvent.setScrollable(z10);
        t0 t0Var = this.f2081b.mAdapter;
        if (t0Var != null) {
            accessibilityEvent.setItemCount(t0Var.getItemCount());
        }
    }

    public void W(m1 m1Var, t1 t1Var, a0.e eVar) {
        if (this.f2081b.canScrollVertically(-1) || this.f2081b.canScrollHorizontally(-1)) {
            eVar.a(Segment.SIZE);
            eVar.k(true);
        }
        if (this.f2081b.canScrollVertically(1) || this.f2081b.canScrollHorizontally(1)) {
            eVar.a(4096);
            eVar.k(true);
        }
        a0.d dVarO = a0.d.o(L(m1Var, t1Var), x(m1Var, t1Var), 0);
        eVar.getClass();
        eVar.f32a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) dVarO.f31a);
    }

    public final void X(View view, a0.e eVar) {
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null || childViewHolderInt.isRemoved()) {
            return;
        }
        m mVar = this.f2080a;
        if (mVar.c.contains(childViewHolderInt.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f2081b;
        Y(recyclerView.mRecycler, recyclerView.mState, view, eVar);
    }

    public void Y(m1 m1Var, t1 t1Var, View view, a0.e eVar) {
    }

    public void Z(int i9, int i10) {
    }

    public void a0() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final void b(View view, int i9, boolean z10) {
        int iB;
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z10 || childViewHolderInt.isRemoved()) {
            k.j jVar = this.f2081b.mViewInfoStore.f2140a;
            h2 h2VarA = (h2) jVar.getOrDefault(childViewHolderInt, null);
            if (h2VarA == null) {
                h2VarA = h2.a();
                jVar.put(childViewHolderInt, h2VarA);
            }
            h2VarA.f2124a |= 1;
        } else {
            this.f2081b.mViewInfoStore.c(childViewHolderInt);
        }
        f1 f1Var = (f1) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.f2080a.b(view, i9, view.getLayoutParams(), false);
        } else if (view.getParent() == this.f2081b) {
            m mVar = this.f2080a;
            int iIndexOfChild = mVar.f2160a.f2195a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                iB = -1;
            } else {
                l lVar = mVar.f2161b;
                if (lVar.d(iIndexOfChild)) {
                    iB = -1;
                } else {
                    iB = iIndexOfChild - lVar.b(iIndexOfChild);
                }
            }
            if (i9 == -1) {
                i9 = this.f2080a.e();
            }
            if (iB == -1) {
                StringBuilder sb2 = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb2.append(this.f2081b.indexOfChild(view));
                throw new IllegalStateException(androidx.view.e.i(this.f2081b, sb2));
            }
            if (iB != i9) {
                e1 e1Var = this.f2081b.mLayout;
                View viewU = e1Var.u(iB);
                if (viewU == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + e1Var.f2081b.toString());
                }
                e1Var.u(iB);
                e1Var.f2080a.c(iB);
                f1 f1Var2 = (f1) viewU.getLayoutParams();
                w1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(viewU);
                if (childViewHolderInt2.isRemoved()) {
                    k.j jVar2 = e1Var.f2081b.mViewInfoStore.f2140a;
                    h2 h2VarA2 = (h2) jVar2.getOrDefault(childViewHolderInt2, null);
                    if (h2VarA2 == null) {
                        h2VarA2 = h2.a();
                        jVar2.put(childViewHolderInt2, h2VarA2);
                    }
                    h2VarA2.f2124a = 1 | h2VarA2.f2124a;
                } else {
                    e1Var.f2081b.mViewInfoStore.c(childViewHolderInt2);
                }
                e1Var.f2080a.b(viewU, i9, f1Var2, childViewHolderInt2.isRemoved());
            }
        } else {
            this.f2080a.a(view, i9, false);
            f1Var.c = true;
            s1 s1Var = this.f2082e;
            if (s1Var != null && s1Var.g()) {
                this.f2082e.i(view);
            }
        }
        if (f1Var.d) {
            childViewHolderInt.itemView.invalidate();
            f1Var.d = false;
        }
    }

    public void b0(int i9, int i10) {
    }

    public abstract void c(String str);

    public void c0(int i9, int i10) {
    }

    public abstract boolean d();

    public void d0(int i9, int i10) {
    }

    public abstract boolean e();

    public abstract void e0(m1 m1Var, t1 t1Var);

    public boolean f(f1 f1Var) {
        return f1Var != null;
    }

    public abstract void f0(t1 t1Var);

    public abstract void g0(Parcelable parcelable);

    public abstract void h(int i9, int i10, t1 t1Var, z zVar);

    public abstract Parcelable h0();

    public void i(int i9, z zVar) {
    }

    public void i0(int i9) {
    }

    public abstract int j(t1 t1Var);

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r8
      0x0040: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x005d, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean j0(m1 m1Var, t1 t1Var, int i9, Bundle bundle) {
        int I;
        int iG;
        int i10;
        int i11;
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView == null) {
            return false;
        }
        if (i9 == 4096) {
            I = recyclerView.canScrollVertically(1) ? (this.f2092o - I()) - F() : 0;
            if (this.f2081b.canScrollHorizontally(1)) {
                iG = (this.f2091n - G()) - H();
                i10 = I;
                i11 = iG;
            } else {
                i10 = I;
                i11 = 0;
            }
        } else if (i9 != 8192) {
            i11 = 0;
            i10 = 0;
        } else {
            I = recyclerView.canScrollVertically(-1) ? -((this.f2092o - I()) - F()) : 0;
            if (this.f2081b.canScrollHorizontally(-1)) {
                iG = -((this.f2091n - G()) - H());
                i10 = I;
                i11 = iG;
            } else {
                i10 = I;
                i11 = 0;
            }
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        this.f2081b.smoothScrollBy(i11, i10, null, Integer.MIN_VALUE, true);
        return true;
    }

    public abstract int k(t1 t1Var);

    public final void k0(m1 m1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.getChildViewHolderInt(u(iV)).shouldIgnore()) {
                View viewU = u(iV);
                n0(iV);
                m1Var.g(viewU);
            }
        }
    }

    public abstract int l(t1 t1Var);

    public final void l0(m1 m1Var) {
        ArrayList arrayList;
        int size = m1Var.f2162a.size();
        int i9 = size - 1;
        while (true) {
            arrayList = m1Var.f2162a;
            if (i9 < 0) {
                break;
            }
            View view = ((w1) arrayList.get(i9)).itemView;
            w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.f2081b.removeDetachedView(view, false);
                }
                a1 a1Var = this.f2081b.mItemAnimator;
                if (a1Var != null) {
                    a1Var.d(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                w1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                m1Var.h(childViewHolderInt2);
            }
            i9--;
        }
        arrayList.clear();
        ArrayList arrayList2 = m1Var.f2163b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f2081b.invalidate();
        }
    }

    public abstract int m(t1 t1Var);

    public final void m0(View view, m1 m1Var) {
        m mVar = this.f2080a;
        r0 r0Var = mVar.f2160a;
        int iIndexOfChild = r0Var.f2195a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (mVar.f2161b.g(iIndexOfChild)) {
                mVar.j(view);
            }
            r0Var.b(iIndexOfChild);
        }
        m1Var.g(view);
    }

    public abstract int n(t1 t1Var);

    public final void n0(int i9) {
        if (u(i9) != null) {
            m mVar = this.f2080a;
            int iF = mVar.f(i9);
            r0 r0Var = mVar.f2160a;
            View childAt = r0Var.f2195a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            if (mVar.f2161b.g(iF)) {
                mVar.j(childAt);
            }
            r0Var.b(iF);
        }
    }

    public abstract int o(t1 t1Var);

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    public boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iG = G();
        int I = I();
        int iH = this.f2091n - H();
        int iF = this.f2092o - F();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i9 = left - iG;
        int iMin = Math.min(0, i9);
        int i10 = top - I;
        int iMin2 = Math.min(0, i10);
        int i11 = iWidth - iH;
        int iMax = Math.max(0, i11);
        int iMax2 = Math.max(0, iHeight - iF);
        if (E() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i9, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i11);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i10, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i12 = iArr[0];
        int i13 = iArr[1];
        if (z11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iG2 = G();
                int I2 = I();
                int iH2 = this.f2091n - H();
                int iF2 = this.f2092o - F();
                Rect rect2 = this.f2081b.mTempRect;
                RecyclerView.getDecoratedBoundsWithMarginsInt(focusedChild, rect2);
                if (rect2.left - i12 < iH2 && rect2.right - i12 > iG2 && rect2.top - i13 < iF2 && rect2.bottom - i13 > I2) {
                    if (i12 == 0) {
                    }
                    if (z10) {
                        recyclerView.scrollBy(i12, i13);
                    } else {
                        recyclerView.smoothScrollBy(i12, i13);
                    }
                    return true;
                }
            }
        } else if (i12 == 0 || i13 != 0) {
            if (z10) {
                recyclerView.scrollBy(i12, i13);
            } else {
                recyclerView.smoothScrollBy(i12, i13);
            }
            return true;
        }
        return false;
    }

    public final void p(m1 m1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewU);
            if (!childViewHolderInt.shouldIgnore()) {
                if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.f2081b.mAdapter.hasStableIds()) {
                    u(iV);
                    this.f2080a.c(iV);
                    m1Var.i(viewU);
                    this.f2081b.mViewInfoStore.c(childViewHolderInt);
                } else {
                    n0(iV);
                    m1Var.h(childViewHolderInt);
                }
            }
        }
    }

    public final void p0() {
        RecyclerView recyclerView = this.f2081b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public View q(int i9) {
        int iV = v();
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = u(i10);
            w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewU);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i9 && !childViewHolderInt.shouldIgnore() && (this.f2081b.mState.f2223g || !childViewHolderInt.isRemoved())) {
                return viewU;
            }
        }
        return null;
    }

    public abstract int q0(int i9, m1 m1Var, t1 t1Var);

    public abstract f1 r();

    public abstract void r0(int i9);

    public f1 s(Context context, AttributeSet attributeSet) {
        return new f1(context, attributeSet);
    }

    public abstract int s0(int i9, m1 m1Var, t1 t1Var);

    public f1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f1) {
            return new f1((f1) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f1((ViewGroup.MarginLayoutParams) layoutParams) : new f1(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        u0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final View u(int i9) {
        m mVar = this.f2080a;
        if (mVar != null) {
            return mVar.d(i9);
        }
        return null;
    }

    public final void u0(int i9, int i10) {
        this.f2091n = View.MeasureSpec.getSize(i9);
        int mode = View.MeasureSpec.getMode(i9);
        this.f2089l = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.f2091n = 0;
        }
        this.f2092o = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.f2090m = mode2;
        if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            return;
        }
        this.f2092o = 0;
    }

    public final int v() {
        m mVar = this.f2080a;
        if (mVar != null) {
            return mVar.e();
        }
        return 0;
    }

    public void v0(int i9, int i10, Rect rect) {
        int iH = H() + G() + rect.width();
        int iF = F() + I() + rect.height();
        RecyclerView recyclerView = this.f2081b;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        this.f2081b.setMeasuredDimension(g(i9, iH, androidx.core.view.e0.e(recyclerView)), g(i10, iF, androidx.core.view.e0.d(this.f2081b)));
    }

    public final void w0(int i9, int i10) {
        int iV = v();
        if (iV == 0) {
            this.f2081b.defaultOnMeasure(i9, i10);
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < iV; i15++) {
            View viewU = u(i15);
            Rect rect = this.f2081b.mTempRect;
            RecyclerView.getDecoratedBoundsWithMarginsInt(viewU, rect);
            int i16 = rect.left;
            if (i16 < i14) {
                i14 = i16;
            }
            int i17 = rect.right;
            if (i17 > i11) {
                i11 = i17;
            }
            int i18 = rect.top;
            if (i18 < i12) {
                i12 = i18;
            }
            int i19 = rect.bottom;
            if (i19 > i13) {
                i13 = i19;
            }
        }
        this.f2081b.mTempRect.set(i14, i12, i11, i13);
        v0(i9, i10, this.f2081b.mTempRect);
    }

    public int x(m1 m1Var, t1 t1Var) {
        return -1;
    }

    public final void x0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f2081b = null;
            this.f2080a = null;
            this.f2091n = 0;
            this.f2092o = 0;
        } else {
            this.f2081b = recyclerView;
            this.f2080a = recyclerView.mChildHelper;
            this.f2091n = recyclerView.getWidth();
            this.f2092o = recyclerView.getHeight();
        }
        this.f2089l = 1073741824;
        this.f2090m = 1073741824;
    }

    public final boolean y0(View view, int i9, int i10, f1 f1Var) {
        return (!view.isLayoutRequested() && this.f2085h && O(view.getWidth(), i9, ((ViewGroup.MarginLayoutParams) f1Var).width) && O(view.getHeight(), i10, ((ViewGroup.MarginLayoutParams) f1Var).height)) ? false : true;
    }

    public boolean z0() {
        return false;
    }
}
