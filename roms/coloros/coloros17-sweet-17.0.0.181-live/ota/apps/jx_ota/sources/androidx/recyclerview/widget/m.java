package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f2160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f2161b = new l();
    public final ArrayList c = new ArrayList();

    public m(r0 r0Var) {
        this.f2160a = r0Var;
    }

    public final void a(View view, int i9, boolean z10) {
        RecyclerView recyclerView = this.f2160a.f2195a;
        int childCount = i9 < 0 ? recyclerView.getChildCount() : f(i9);
        this.f2161b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i9, ViewGroup.LayoutParams layoutParams, boolean z10) {
        RecyclerView recyclerView = this.f2160a.f2195a;
        int childCount = i9 < 0 ? recyclerView.getChildCount() : f(i9);
        this.f2161b.e(childCount, z10);
        if (z10) {
            i(view);
        }
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.view.e.i(recyclerView, sb2));
            }
            childViewHolderInt.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i9) {
        w1 childViewHolderInt;
        int iF = f(i9);
        this.f2161b.g(iF);
        RecyclerView recyclerView = this.f2160a.f2195a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.view.e.i(recyclerView, sb2));
            }
            childViewHolderInt.addFlags(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i9) {
        return this.f2160a.f2195a.getChildAt(f(i9));
    }

    public final int e() {
        return this.f2160a.f2195a.getChildCount() - this.c.size();
    }

    public final int f(int i9) {
        if (i9 < 0) {
            return -1;
        }
        int childCount = this.f2160a.f2195a.getChildCount();
        int i10 = i9;
        while (i10 < childCount) {
            l lVar = this.f2161b;
            int iB = i9 - (i10 - lVar.b(i10));
            if (iB == 0) {
                while (lVar.d(i10)) {
                    i10++;
                }
                return i10;
            }
            i10 += iB;
        }
        return -1;
    }

    public final View g(int i9) {
        return this.f2160a.f2195a.getChildAt(i9);
    }

    public final int h() {
        return this.f2160a.f2195a.getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        r0 r0Var = this.f2160a;
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(r0Var.f2195a);
        }
    }

    public final void j(View view) {
        if (this.c.remove(view)) {
            r0 r0Var = this.f2160a;
            w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(r0Var.f2195a);
            }
        }
    }

    public final String toString() {
        return this.f2161b.toString() + ", hidden list:" + this.c.size();
    }
}
