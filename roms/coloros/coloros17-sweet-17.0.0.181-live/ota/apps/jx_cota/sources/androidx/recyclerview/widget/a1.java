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

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1 f1844c;
    public final z1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o1 f1845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1849i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1854o;

    public a1() {
        y0 y0Var = new y0(0, this);
        y0 y0Var2 = new y0(1, this);
        this.f1844c = new z1(y0Var);
        this.d = new z1(y0Var2);
        this.f1846f = false;
        this.f1847g = false;
        this.f1848h = true;
        this.f1849i = true;
    }

    public static int A(View view) {
        Rect rect = ((b1) view.getLayoutParams()).f1861b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public static int B(View view) {
        return view.getRight() + ((b1) view.getLayoutParams()).f1861b.right;
    }

    public static int C(View view) {
        return view.getTop() - ((b1) view.getLayoutParams()).f1861b.top;
    }

    public static int J(View view) {
        return ((b1) view.getLayoutParams()).f1860a.getLayoutPosition();
    }

    public static z0 K(Context context, AttributeSet attributeSet, int i7, int i10) {
        z0 z0Var = new z0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i7, i10);
        z0Var.f2100a = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
        z0Var.f2101b = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
        z0Var.f2102c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
        z0Var.d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
        typedArrayObtainStyledAttributes.recycle();
        return z0Var;
    }

    public static boolean O(int i7, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (i11 > 0 && i7 != i11) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i7;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i7;
        }
        return true;
    }

    public static void P(View view, int i7, int i10, int i11, int i12) {
        b1 b1Var = (b1) view.getLayoutParams();
        Rect rect = b1Var.f1861b;
        view.layout(i7 + rect.left + ((ViewGroup.MarginLayoutParams) b1Var).leftMargin, i10 + rect.top + ((ViewGroup.MarginLayoutParams) b1Var).topMargin, (i11 - rect.right) - ((ViewGroup.MarginLayoutParams) b1Var).rightMargin, (i12 - rect.bottom) - ((ViewGroup.MarginLayoutParams) b1Var).bottomMargin);
    }

    public static int g(int i7, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i10, i11) : size;
        }
        return Math.min(size, Math.max(i10, i11));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(int i7, int i10, int i11, int i12, boolean z10) {
        int iMax = Math.max(0, i7 - i11);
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
        return view.getBottom() + ((b1) view.getLayoutParams()).f1861b.bottom;
    }

    public static int z(View view) {
        return view.getLeft() - ((b1) view.getLayoutParams()).f1861b.left;
    }

    public final boolean A0(View view, int i7, int i10, b1 b1Var) {
        return (this.f1848h && O(view.getMeasuredWidth(), i7, ((ViewGroup.MarginLayoutParams) b1Var).width) && O(view.getMeasuredHeight(), i10, ((ViewGroup.MarginLayoutParams) b1Var).height)) ? false : true;
    }

    public abstract void B0(RecyclerView recyclerView, int i7);

    public void C0(o1 o1Var) {
        o1 o1Var2 = this.f1845e;
        if (o1Var2 != null && o1Var != o1Var2 && o1Var2.g()) {
            this.f1845e.o();
        }
        this.f1845e = o1Var;
        o1Var.n(this.f1843b, this);
    }

    public final int D() {
        RecyclerView recyclerView = this.f1843b;
        p0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public abstract boolean D0();

    public final int E() {
        RecyclerView recyclerView = this.f1843b;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        return recyclerView.getLayoutDirection();
    }

    public final int F() {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int H() {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int I() {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int L(i1 i1Var, p1 p1Var) {
        return -1;
    }

    public final void M(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((b1) view.getLayoutParams()).f1861b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f1843b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f1843b.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public abstract boolean N();

    public void Q(int i7) {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i7);
        }
    }

    public void R(int i7) {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i7);
        }
    }

    public void S() {
    }

    public abstract void T(RecyclerView recyclerView);

    public abstract View U(View view, int i7, i1 i1Var, p1 p1Var);

    public void V(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1843b;
        i1 i1Var = recyclerView.mRecycler;
        if (accessibilityEvent == null) {
            return;
        }
        boolean z10 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1843b.canScrollVertically(-1) && !this.f1843b.canScrollHorizontally(-1) && !this.f1843b.canScrollHorizontally(1)) {
            z10 = false;
        }
        accessibilityEvent.setScrollable(z10);
        p0 p0Var = this.f1843b.mAdapter;
        if (p0Var != null) {
            accessibilityEvent.setItemCount(p0Var.getItemCount());
        }
    }

    public void W(i1 i1Var, p1 p1Var, j0.g gVar) {
        if (this.f1843b.canScrollVertically(-1) || this.f1843b.canScrollHorizontally(-1)) {
            gVar.a(8192);
            gVar.l(true);
        }
        if (this.f1843b.canScrollVertically(1) || this.f1843b.canScrollHorizontally(1)) {
            gVar.a(4096);
            gVar.l(true);
        }
        r7.c cVarE = r7.c.e(L(i1Var, p1Var), x(i1Var, p1Var), 0);
        gVar.getClass();
        gVar.f6407a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) cVarE.f8511a);
    }

    public final void X(View view, j0.g gVar) {
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null || childViewHolderInt.isRemoved()) {
            return;
        }
        i iVar = this.f1842a;
        if (iVar.f1951c.contains(childViewHolderInt.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f1843b;
        Y(recyclerView.mRecycler, recyclerView.mState, view, gVar);
    }

    public void Y(i1 i1Var, p1 p1Var, View view, j0.g gVar) {
    }

    public void Z(int i7, int i10) {
    }

    public void a0() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    public final void b(View view, int i7, boolean z10) {
        int iB;
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z10 || childViewHolderInt.isRemoved()) {
            l.l lVar = this.f1843b.mViewInfoStore.f1922a;
            d2 d2VarA = (d2) lVar.getOrDefault(childViewHolderInt, null);
            if (d2VarA == null) {
                d2VarA = d2.a();
                lVar.put(childViewHolderInt, d2VarA);
            }
            d2VarA.f1891a |= 1;
        } else {
            this.f1843b.mViewInfoStore.c(childViewHolderInt);
        }
        b1 b1Var = (b1) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.f1842a.b(view, i7, view.getLayoutParams(), false);
        } else if (view.getParent() == this.f1843b) {
            i iVar = this.f1842a;
            int iIndexOfChild = iVar.f1949a.f1993a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                iB = -1;
            } else {
                l9.g gVar = iVar.f1950b;
                if (gVar.d(iIndexOfChild)) {
                    iB = -1;
                } else {
                    iB = iIndexOfChild - gVar.b(iIndexOfChild);
                }
            }
            if (i7 == -1) {
                i7 = this.f1842a.e();
            }
            if (iB == -1) {
                StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb.append(this.f1843b.indexOfChild(view));
                throw new IllegalStateException(a0.c.k(this.f1843b, sb));
            }
            if (iB != i7) {
                a1 a1Var = this.f1843b.mLayout;
                View viewU = a1Var.u(iB);
                if (viewU == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + a1Var.f1843b.toString());
                }
                a1Var.u(iB);
                a1Var.f1842a.c(iB);
                b1 b1Var2 = (b1) viewU.getLayoutParams();
                s1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(viewU);
                if (childViewHolderInt2.isRemoved()) {
                    l.l lVar2 = a1Var.f1843b.mViewInfoStore.f1922a;
                    d2 d2VarA2 = (d2) lVar2.getOrDefault(childViewHolderInt2, null);
                    if (d2VarA2 == null) {
                        d2VarA2 = d2.a();
                        lVar2.put(childViewHolderInt2, d2VarA2);
                    }
                    d2VarA2.f1891a = 1 | d2VarA2.f1891a;
                } else {
                    a1Var.f1843b.mViewInfoStore.c(childViewHolderInt2);
                }
                a1Var.f1842a.b(viewU, i7, b1Var2, childViewHolderInt2.isRemoved());
            }
        } else {
            this.f1842a.a(view, i7, false);
            b1Var.f1862c = true;
            o1 o1Var = this.f1845e;
            if (o1Var != null && o1Var.g()) {
                this.f1845e.i(view);
            }
        }
        if (b1Var.d) {
            childViewHolderInt.itemView.invalidate();
            b1Var.d = false;
        }
    }

    public void b0(int i7, int i10) {
    }

    public abstract void c(String str);

    public void c0(int i7, int i10) {
    }

    public abstract boolean d();

    public void d0(int i7, int i10) {
    }

    public abstract boolean e();

    public abstract void e0(i1 i1Var, p1 p1Var);

    public boolean f(b1 b1Var) {
        return b1Var != null;
    }

    public abstract void f0(p1 p1Var);

    public abstract void g0(Parcelable parcelable);

    public abstract void h(int i7, int i10, p1 p1Var, v vVar);

    public abstract Parcelable h0();

    public void i(int i7, v vVar) {
    }

    public void i0(int i7) {
    }

    public abstract int j(p1 p1Var);

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[PHI: r8
      0x0040: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x005d, B:15:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean j0(i1 i1Var, p1 p1Var, int i7, Bundle bundle) {
        int I;
        int iG;
        int i10;
        int i11;
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView == null) {
            return false;
        }
        if (i7 == 4096) {
            I = recyclerView.canScrollVertically(1) ? (this.f1854o - I()) - F() : 0;
            if (this.f1843b.canScrollHorizontally(1)) {
                iG = (this.f1853n - G()) - H();
                i10 = I;
                i11 = iG;
            } else {
                i10 = I;
                i11 = 0;
            }
        } else if (i7 != 8192) {
            i11 = 0;
            i10 = 0;
        } else {
            I = recyclerView.canScrollVertically(-1) ? -((this.f1854o - I()) - F()) : 0;
            if (this.f1843b.canScrollHorizontally(-1)) {
                iG = -((this.f1853n - G()) - H());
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
        this.f1843b.smoothScrollBy(i11, i10, null, Integer.MIN_VALUE, true);
        return true;
    }

    public abstract int k(p1 p1Var);

    public final void k0(i1 i1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.getChildViewHolderInt(u(iV)).shouldIgnore()) {
                View viewU = u(iV);
                n0(iV);
                i1Var.g(viewU);
            }
        }
    }

    public abstract int l(p1 p1Var);

    public final void l0(i1 i1Var) {
        ArrayList arrayList;
        int size = i1Var.f1952a.size();
        int i7 = size - 1;
        while (true) {
            arrayList = i1Var.f1952a;
            if (i7 < 0) {
                break;
            }
            View view = ((s1) arrayList.get(i7)).itemView;
            s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.f1843b.removeDetachedView(view, false);
                }
                w0 w0Var = this.f1843b.mItemAnimator;
                if (w0Var != null) {
                    w0Var.d(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                s1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                i1Var.h(childViewHolderInt2);
            }
            i7--;
        }
        arrayList.clear();
        ArrayList arrayList2 = i1Var.f1953b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f1843b.invalidate();
        }
    }

    public abstract int m(p1 p1Var);

    public final void m0(View view, i1 i1Var) {
        i iVar = this.f1842a;
        n0 n0Var = iVar.f1949a;
        int iIndexOfChild = n0Var.f1993a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (iVar.f1950b.g(iIndexOfChild)) {
                iVar.j(view);
            }
            n0Var.b(iIndexOfChild);
        }
        i1Var.g(view);
    }

    public abstract int n(p1 p1Var);

    public final void n0(int i7) {
        if (u(i7) != null) {
            i iVar = this.f1842a;
            int iF = iVar.f(i7);
            n0 n0Var = iVar.f1949a;
            View childAt = n0Var.f1993a.getChildAt(iF);
            if (childAt == null) {
                return;
            }
            if (iVar.f1950b.g(iF)) {
                iVar.j(childAt);
            }
            n0Var.b(iF);
        }
    }

    public abstract int o(p1 p1Var);

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    public boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iG = G();
        int I = I();
        int iH = this.f1853n - H();
        int iF = this.f1854o - F();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i7 = left - iG;
        int iMin = Math.min(0, i7);
        int i10 = top - I;
        int iMin2 = Math.min(0, i10);
        int i11 = iWidth - iH;
        int iMax = Math.max(0, i11);
        int iMax2 = Math.max(0, iHeight - iF);
        if (E() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i7, iMax);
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
                int iH2 = this.f1853n - H();
                int iF2 = this.f1854o - F();
                Rect rect2 = this.f1843b.mTempRect;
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

    public final void p(i1 i1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewU);
            if (!childViewHolderInt.shouldIgnore()) {
                if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.f1843b.mAdapter.hasStableIds()) {
                    u(iV);
                    this.f1842a.c(iV);
                    i1Var.i(viewU);
                    this.f1843b.mViewInfoStore.c(childViewHolderInt);
                } else {
                    n0(iV);
                    i1Var.h(childViewHolderInt);
                }
            }
        }
    }

    public final void p0() {
        RecyclerView recyclerView = this.f1843b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public View q(int i7) {
        int iV = v();
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = u(i10);
            s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewU);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i7 && !childViewHolderInt.shouldIgnore() && (this.f1843b.mState.f2024g || !childViewHolderInt.isRemoved())) {
                return viewU;
            }
        }
        return null;
    }

    public abstract int q0(int i7, i1 i1Var, p1 p1Var);

    public abstract b1 r();

    public abstract void r0(int i7);

    public b1 s(Context context, AttributeSet attributeSet) {
        return new b1(context, attributeSet);
    }

    public abstract int s0(int i7, i1 i1Var, p1 p1Var);

    public b1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof b1) {
            return new b1((b1) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b1((ViewGroup.MarginLayoutParams) layoutParams) : new b1(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        u0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final View u(int i7) {
        i iVar = this.f1842a;
        if (iVar != null) {
            return iVar.d(i7);
        }
        return null;
    }

    public final void u0(int i7, int i10) {
        this.f1853n = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        this.f1851l = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.f1853n = 0;
        }
        this.f1854o = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i10);
        this.f1852m = mode2;
        if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            return;
        }
        this.f1854o = 0;
    }

    public final int v() {
        i iVar = this.f1842a;
        if (iVar != null) {
            return iVar.e();
        }
        return 0;
    }

    public void v0(int i7, int i10, Rect rect) {
        int iH = H() + G() + rect.width();
        int iF = F() + I() + rect.height();
        RecyclerView recyclerView = this.f1843b;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        this.f1843b.setMeasuredDimension(g(i7, iH, recyclerView.getMinimumWidth()), g(i10, iF, this.f1843b.getMinimumHeight()));
    }

    public final void w0(int i7, int i10) {
        int iV = v();
        if (iV == 0) {
            this.f1843b.defaultOnMeasure(i7, i10);
            return;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < iV; i15++) {
            View viewU = u(i15);
            Rect rect = this.f1843b.mTempRect;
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
        this.f1843b.mTempRect.set(i14, i12, i11, i13);
        v0(i7, i10, this.f1843b.mTempRect);
    }

    public int x(i1 i1Var, p1 p1Var) {
        return -1;
    }

    public final void x0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1843b = null;
            this.f1842a = null;
            this.f1853n = 0;
            this.f1854o = 0;
        } else {
            this.f1843b = recyclerView;
            this.f1842a = recyclerView.mChildHelper;
            this.f1853n = recyclerView.getWidth();
            this.f1854o = recyclerView.getHeight();
        }
        this.f1851l = 1073741824;
        this.f1852m = 1073741824;
    }

    public final boolean y0(View view, int i7, int i10, b1 b1Var) {
        return (!view.isLayoutRequested() && this.f1848h && O(view.getWidth(), i7, ((ViewGroup.MarginLayoutParams) b1Var).width) && O(view.getHeight(), i10, ((ViewGroup.MarginLayoutParams) b1Var).height)) ? false : true;
    }

    public boolean z0() {
        return false;
    }
}
