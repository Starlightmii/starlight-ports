package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f1949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l9.g f1950b = new l9.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1951c = new ArrayList();

    public i(n0 n0Var) {
        this.f1949a = n0Var;
    }

    public final void a(View view, int i7, boolean z10) {
        RecyclerView recyclerView = this.f1949a.f1993a;
        int childCount = i7 < 0 ? recyclerView.getChildCount() : f(i7);
        this.f1950b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i7, ViewGroup.LayoutParams layoutParams, boolean z10) {
        RecyclerView recyclerView = this.f1949a.f1993a;
        int childCount = i7 < 0 ? recyclerView.getChildCount() : f(i7);
        this.f1950b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(a0.c.k(recyclerView, sb));
            }
            childViewHolderInt.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i7) {
        s1 childViewHolderInt;
        int iF = f(i7);
        this.f1950b.g(iF);
        RecyclerView recyclerView = this.f1949a.f1993a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(a0.c.k(recyclerView, sb));
            }
            childViewHolderInt.addFlags(CpioConstants.C_IRUSR);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i7) {
        return this.f1949a.f1993a.getChildAt(f(i7));
    }

    public final int e() {
        return this.f1949a.f1993a.getChildCount() - this.f1951c.size();
    }

    public final int f(int i7) {
        if (i7 < 0) {
            return -1;
        }
        int childCount = this.f1949a.f1993a.getChildCount();
        int i10 = i7;
        while (i10 < childCount) {
            l9.g gVar = this.f1950b;
            int iB = i7 - (i10 - gVar.b(i10));
            if (iB == 0) {
                while (gVar.d(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += iB;
        }
        return -1;
    }

    public final View g(int i7) {
        return this.f1949a.f1993a.getChildAt(i7);
    }

    public final int h() {
        return this.f1949a.f1993a.getChildCount();
    }

    public final void i(View view) {
        this.f1951c.add(view);
        n0 n0Var = this.f1949a;
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(n0Var.f1993a);
        }
    }

    public final void j(View view) {
        if (this.f1951c.remove(view)) {
            n0 n0Var = this.f1949a;
            s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(n0Var.f1993a);
            }
        }
    }

    public final String toString() {
        return this.f1950b.toString() + ", hidden list:" + this.f1951c.size();
    }
}
