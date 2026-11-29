package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2163b;
    public final ArrayList c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l1 f2166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2167h;

    public m1(RecyclerView recyclerView) {
        this.f2167h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f2162a = arrayList;
        this.f2163b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.f2164e = 2;
        this.f2165f = 2;
    }

    public static void d(ViewGroup viewGroup, boolean z10) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                d((ViewGroup) childAt, true);
            }
        }
        if (z10) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    public final void a(w1 w1Var, boolean z10) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(w1Var);
        View view = w1Var.itemView;
        RecyclerView recyclerView = this.f2167h;
        y1 y1Var = recyclerView.mAccessibilityDelegate;
        if (y1Var != null) {
            androidx.core.view.c itemDelegate = y1Var.getItemDelegate();
            androidx.core.view.t0.j(view, itemDelegate instanceof x1 ? (androidx.core.view.c) ((x1) itemDelegate).f2264b.remove(view) : null);
        }
        if (z10) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                throw new ClassCastException();
            }
            t0 t0Var = recyclerView.mAdapter;
            if (t0Var != null) {
                t0Var.onViewRecycled(w1Var);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.d(w1Var);
            }
        }
        w1Var.mBindingAdapter = null;
        w1Var.mOwnerRecyclerView = null;
        c().b(w1Var);
    }

    public final int b(int i9) {
        RecyclerView recyclerView = this.f2167h;
        if (i9 >= 0 && i9 < recyclerView.mState.b()) {
            return !recyclerView.mState.f2223g ? i9 : recyclerView.mAdapterHelper.f(i9, 0);
        }
        StringBuilder sbR = androidx.view.e.r(i9, "invalid position ", ". State item count is ");
        sbR.append(recyclerView.mState.b());
        sbR.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public final l1 c() {
        if (this.f2166g == null) {
            l1 l1Var = new l1();
            l1Var.f2158a = new SparseArray();
            l1Var.f2159b = 0;
            this.f2166g = l1Var;
        }
        return this.f2166g;
    }

    public final void e() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            z zVar = this.f2167h.mPrefetchRegistry;
            int[] iArr = zVar.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            zVar.d = 0;
        }
    }

    public final void f(int i9) {
        ArrayList arrayList = this.c;
        a((w1) arrayList.get(i9), true);
        arrayList.remove(i9);
    }

    public final void g(View view) {
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zIsTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f2167h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        h(childViewHolderInt);
        if (recyclerView.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
            return;
        }
        recyclerView.mItemAnimator.d(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[LOOP:2: B:43:0x008a->B:47:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0098 A[EDGE_INSN: B:74:0x0098->B:48:0x0098 BREAK  A[LOOP:1: B:39:0x0075->B:46:0x0092], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0098 A[EDGE_INSN: B:75:0x0098->B:48:0x0098 BREAK  A[LOOP:1: B:39:0x0075->B:46:0x0092, LOOP_LABEL: LOOP:1: B:39:0x0075->B:46:0x0092], SYNTHETIC] */
    public final void h(w1 w1Var) {
        boolean z10;
        int i9;
        int i10;
        z zVar;
        int i11;
        int i12;
        boolean zIsScrap = w1Var.isScrap();
        boolean z11 = false;
        boolean z12 = true;
        RecyclerView recyclerView = this.f2167h;
        if (zIsScrap || w1Var.itemView.getParent() != null) {
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(w1Var.isScrap());
            sb2.append(" isAttached:");
            sb2.append(w1Var.itemView.getParent() != null);
            sb2.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb2.toString());
        }
        if (w1Var.isTmpDetached()) {
            StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb3.append(w1Var);
            throw new IllegalArgumentException(androidx.view.e.i(recyclerView, sb3));
        }
        if (w1Var.shouldIgnore()) {
            throw new IllegalArgumentException(androidx.view.e.i(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        boolean zDoesTransientStatePreventRecycling = w1Var.doesTransientStatePreventRecycling();
        t0 t0Var = recyclerView.mAdapter;
        if ((t0Var != null && zDoesTransientStatePreventRecycling && t0Var.onFailedToRecycleView(w1Var)) || w1Var.isRecyclable()) {
            if (this.f2165f <= 0 || w1Var.hasAnyOfTheFlags(526)) {
                z10 = false;
            } else {
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                if (size >= this.f2165f && size > 0) {
                    f(0);
                    size--;
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                    z zVar2 = recyclerView.mPrefetchRegistry;
                    int i13 = w1Var.mPosition;
                    if (zVar2.c != null) {
                        int i14 = zVar2.d * 2;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                i9 = size - 1;
                                loop1: while (i9 >= 0) {
                                    i10 = ((w1) arrayList.get(i9)).mPosition;
                                    zVar = recyclerView.mPrefetchRegistry;
                                    if (zVar.c != null) {
                                        break;
                                    }
                                    i11 = zVar.d * 2;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < i11) {
                                            break loop1;
                                        } else if (zVar.c[i12] == i10) {
                                            break;
                                        } else {
                                            i12 += 2;
                                        }
                                    }
                                    i9--;
                                }
                                size = i9 + 1;
                            } else if (zVar2.c[i15] != i13) {
                                i15 += 2;
                            }
                        }
                    } else {
                        i9 = size - 1;
                        loop1: while (i9 >= 0) {
                            i10 = ((w1) arrayList.get(i9)).mPosition;
                            zVar = recyclerView.mPrefetchRegistry;
                            if (zVar.c != null) {
                                break;
                                break;
                            }
                            i11 = zVar.d * 2;
                            i12 = 0;
                            while (true) {
                                if (i12 < i11) {
                                    break loop1;
                                    break loop1;
                                } else if (zVar.c[i12] == i10) {
                                    break;
                                } else {
                                    i12 += 2;
                                }
                            }
                            i9--;
                        }
                        size = i9 + 1;
                    }
                }
                arrayList.add(size, w1Var);
                z10 = true;
            }
            if (z10) {
                z12 = false;
            } else {
                a(w1Var, true);
            }
            z11 = z10;
        } else {
            z12 = false;
        }
        recyclerView.mViewInfoStore.d(w1Var);
        if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        w1Var.mBindingAdapter = null;
        w1Var.mOwnerRecyclerView = null;
    }

    public final void i(View view) {
        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zHasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f2167h;
        if (!zHasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f2163b == null) {
                this.f2163b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.f2163b.add(childViewHolderInt);
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            throw new IllegalArgumentException(androidx.view.e.i(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        childViewHolderInt.setScrapContainer(this, false);
        this.f2162a.add(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0305 A[EDGE_INSN: B:176:0x0305->B:177:0x0306 BREAK  A[LOOP:6: B:171:0x02ee->B:175:0x0303]] */
    /* JADX WARN: Code duplicated, block: B:261:0x0481  */
    /* JADX WARN: Code duplicated, block: B:262:0x048d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0493  */
    /* JADX WARN: Code duplicated, block: B:265:0x049f  */
    /* JADX WARN: Code duplicated, block: B:270:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[EDGE_INSN: B:35:0x0081->B:36:0x0082 BREAK  A[LOOP:0: B:14:0x0027->B:20:0x0041]] */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    public final w1 j(int i9, long j2) {
        boolean z10;
        w1 w1VarCreateViewHolder;
        boolean z11;
        ViewGroup.LayoutParams layoutParams;
        f1 f1Var;
        RecyclerView recyclerViewFindNestedRecyclerView;
        w1 w1Var;
        w1 w1Var2;
        View view;
        int iB;
        boolean z12;
        int size;
        int iF;
        RecyclerView recyclerView = this.f2167h;
        if (i9 < 0 || i9 >= recyclerView.mState.b()) {
            StringBuilder sbT = androidx.view.e.t("Invalid item position ", i9, "(", i9, "). Item count:");
            sbT.append(recyclerView.mState.b());
            sbT.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbT.toString());
        }
        if (recyclerView.mState.f2223g) {
            ArrayList arrayList = this.f2163b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        if (recyclerView.mAdapter.hasStableIds() && (iF = recyclerView.mAdapterHelper.f(i9, 0)) > 0 && iF < recyclerView.mAdapter.getItemCount()) {
                            long itemId = recyclerView.mAdapter.getItemId(iF);
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size) {
                                    w1VarCreateViewHolder = null;
                                    break;
                                }
                                w1 w1Var3 = (w1) this.f2163b.get(i11);
                                if (!w1Var3.wasReturnedFromScrap() && w1Var3.getItemId() == itemId) {
                                    w1Var3.addFlags(32);
                                    w1VarCreateViewHolder = w1Var3;
                                    break;
                                }
                                i11++;
                            }
                        } else {
                            w1VarCreateViewHolder = null;
                            break;
                        }
                    } else {
                        w1VarCreateViewHolder = (w1) this.f2163b.get(i10);
                        if (!w1VarCreateViewHolder.wasReturnedFromScrap() && w1VarCreateViewHolder.getLayoutPosition() == i9) {
                            w1VarCreateViewHolder.addFlags(32);
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                w1VarCreateViewHolder = null;
                break;
            }
            z10 = w1VarCreateViewHolder != null;
        } else {
            z10 = false;
            w1VarCreateViewHolder = null;
        }
        ArrayList arrayList2 = this.c;
        ArrayList arrayList3 = this.f2162a;
        if (w1VarCreateViewHolder == null) {
            int size2 = arrayList3.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size2) {
                    ArrayList arrayList4 = recyclerView.mChildHelper.c;
                    int size3 = arrayList4.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size3) {
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i13);
                        w1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                        if (childViewHolderInt.getLayoutPosition() == i9 && !childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                            break;
                        }
                        i13++;
                    }
                    if (view == null) {
                        int size4 = arrayList2.size();
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size4) {
                                w1VarCreateViewHolder = null;
                                break;
                            }
                            w1 w1Var4 = (w1) arrayList2.get(i14);
                            if (!w1Var4.isInvalid() && w1Var4.getLayoutPosition() == i9 && !w1Var4.isAttachedToTransitionOverlay()) {
                                arrayList2.remove(i14);
                                w1VarCreateViewHolder = w1Var4;
                                break;
                            }
                            i14++;
                        }
                    } else {
                        w1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                        m mVar = recyclerView.mChildHelper;
                        int iIndexOfChild = mVar.f2160a.f2195a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        l lVar = mVar.f2161b;
                        if (!lVar.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        lVar.a(iIndexOfChild);
                        mVar.j(view);
                        m mVar2 = recyclerView.mChildHelper;
                        int iIndexOfChild2 = mVar2.f2160a.f2195a.indexOfChild(view);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            l lVar2 = mVar2.f2161b;
                            if (lVar2.d(iIndexOfChild2)) {
                                iB = -1;
                            } else {
                                iB = iIndexOfChild2 - lVar2.b(iIndexOfChild2);
                            }
                        }
                        if (iB == -1) {
                            StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb2.append(childViewHolderInt2);
                            throw new IllegalStateException(androidx.view.e.i(recyclerView, sb2));
                        }
                        recyclerView.mChildHelper.c(iB);
                        i(view);
                        childViewHolderInt2.addFlags(8224);
                        w1VarCreateViewHolder = childViewHolderInt2;
                        break;
                    }
                } else {
                    w1 w1Var5 = (w1) arrayList3.get(i12);
                    if (!w1Var5.wasReturnedFromScrap() && w1Var5.getLayoutPosition() == i9 && !w1Var5.isInvalid() && (recyclerView.mState.f2223g || !w1Var5.isRemoved())) {
                        w1Var5.addFlags(32);
                        w1VarCreateViewHolder = w1Var5;
                        break;
                    }
                    i12++;
                }
            }
            if (w1VarCreateViewHolder != null) {
                if (w1VarCreateViewHolder.isRemoved()) {
                    z12 = recyclerView.mState.f2223g;
                } else {
                    int i15 = w1VarCreateViewHolder.mPosition;
                    if (i15 < 0 || i15 >= recyclerView.mAdapter.getItemCount()) {
                        StringBuilder sb3 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb3.append(w1VarCreateViewHolder);
                        throw new IndexOutOfBoundsException(androidx.view.e.i(recyclerView, sb3));
                    }
                    z12 = (recyclerView.mState.f2223g || recyclerView.mAdapter.getItemViewType(w1VarCreateViewHolder.mPosition) == w1VarCreateViewHolder.getItemViewType()) && (!recyclerView.mAdapter.hasStableIds() || w1VarCreateViewHolder.getItemId() == recyclerView.mAdapter.getItemId(w1VarCreateViewHolder.mPosition));
                }
                if (z12) {
                    z10 = true;
                } else {
                    w1VarCreateViewHolder.addFlags(4);
                    if (w1VarCreateViewHolder.isScrap()) {
                        recyclerView.removeDetachedView(w1VarCreateViewHolder.itemView, false);
                        w1VarCreateViewHolder.unScrap();
                    } else if (w1VarCreateViewHolder.wasReturnedFromScrap()) {
                        w1VarCreateViewHolder.clearReturnedFromScrapFlag();
                    }
                    h(w1VarCreateViewHolder);
                    w1VarCreateViewHolder = null;
                }
            }
        }
        if (w1VarCreateViewHolder == null) {
            int iF2 = recyclerView.mAdapterHelper.f(i9, 0);
            if (iF2 < 0 || iF2 >= recyclerView.mAdapter.getItemCount()) {
                StringBuilder sbT2 = androidx.view.e.t("Inconsistency detected. Invalid item position ", i9, "(offset:", iF2, ").state:");
                sbT2.append(recyclerView.mState.b());
                sbT2.append(recyclerView.exceptionLabel());
                throw new IndexOutOfBoundsException(sbT2.toString());
            }
            int itemViewType = recyclerView.mAdapter.getItemViewType(iF2);
            if (recyclerView.mAdapter.hasStableIds()) {
                long itemId2 = recyclerView.mAdapter.getItemId(iF2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                w1 w1Var6 = (w1) arrayList2.get(size6);
                                if (w1Var6.getItemId() != itemId2 || w1Var6.isAttachedToTransitionOverlay()) {
                                    size6--;
                                } else {
                                    if (itemViewType == w1Var6.getItemViewType()) {
                                        arrayList2.remove(size6);
                                        w1Var2 = w1Var6;
                                        break;
                                    }
                                    f(size6);
                                }
                            }
                            w1Var2 = null;
                            break;
                        }
                    }
                    w1Var2 = (w1) arrayList3.get(size5);
                    if (w1Var2.getItemId() == itemId2 && !w1Var2.wasReturnedFromScrap()) {
                        if (itemViewType == w1Var2.getItemViewType()) {
                            w1Var2.addFlags(32);
                            if (!w1Var2.isRemoved() || recyclerView.mState.f2223g) {
                                break;
                                break;
                            }
                            w1Var2.setFlags(2, 14);
                            break;
                        }
                        arrayList3.remove(size5);
                        recyclerView.removeDetachedView(w1Var2.itemView, false);
                        w1 childViewHolderInt3 = RecyclerView.getChildViewHolderInt(w1Var2.itemView);
                        childViewHolderInt3.mScrapContainer = null;
                        childViewHolderInt3.mInChangeScrap = false;
                        childViewHolderInt3.clearReturnedFromScrapFlag();
                        h(childViewHolderInt3);
                    }
                    size5--;
                }
                if (w1Var2 != null) {
                    w1Var2.mPosition = iF2;
                    z10 = true;
                }
                w1VarCreateViewHolder = w1Var2;
            }
            if (w1VarCreateViewHolder == null) {
                k1 k1Var = (k1) c().f2158a.get(itemViewType);
                if (k1Var == null) {
                    w1Var = null;
                    break;
                }
                ArrayList arrayList5 = k1Var.f2146a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            w1Var = null;
                            break;
                        }
                        if (!((w1) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                            w1Var = (w1) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    w1Var = null;
                    break;
                }
                if (w1Var != null) {
                    w1Var.resetInternal();
                    if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                        View view2 = w1Var.itemView;
                        if (view2 instanceof ViewGroup) {
                            d((ViewGroup) view2, false);
                        }
                    }
                }
                w1VarCreateViewHolder = w1Var;
            }
            if (w1VarCreateViewHolder == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j2 != Long.MAX_VALUE) {
                    long j3 = this.f2166g.a(itemViewType).c;
                    if (!(j3 == 0 || j3 + nanoTime < j2)) {
                        return null;
                    }
                }
                w1VarCreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType);
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(w1VarCreateViewHolder.itemView)) != null) {
                    w1VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                k1 k1VarA = this.f2166g.a(itemViewType);
                long j4 = k1VarA.c;
                if (j4 != 0) {
                    nanoTime2 = (nanoTime2 / 4) + ((j4 / 4) * 3);
                }
                k1VarA.c = nanoTime2;
            }
        }
        if (z10 && !recyclerView.mState.f2223g && w1VarCreateViewHolder.hasAnyOfTheFlags(Segment.SIZE)) {
            w1VarCreateViewHolder.setFlags(0, Segment.SIZE);
            if (recyclerView.mState.f2226j) {
                a1.b(w1VarCreateViewHolder);
                a1 a1Var = recyclerView.mItemAnimator;
                w1VarCreateViewHolder.getUnmodifiedPayloads();
                a1Var.getClass();
                z0 z0Var = new z0();
                z0Var.a(w1VarCreateViewHolder);
                recyclerView.recordAnimationInfoIfBouncedHiddenView(w1VarCreateViewHolder, z0Var);
            }
        }
        if (!recyclerView.mState.f2223g || !w1VarCreateViewHolder.isBound()) {
            if (!w1VarCreateViewHolder.isBound() || w1VarCreateViewHolder.needsUpdate() || w1VarCreateViewHolder.isInvalid()) {
                int iF3 = recyclerView.mAdapterHelper.f(i9, 0);
                w1VarCreateViewHolder.mBindingAdapter = null;
                w1VarCreateViewHolder.mOwnerRecyclerView = recyclerView;
                int itemViewType2 = w1VarCreateViewHolder.getItemViewType();
                long nanoTime3 = recyclerView.getNanoTime();
                if (j2 != Long.MAX_VALUE) {
                    long j10 = this.f2166g.a(itemViewType2).d;
                    if (j10 == 0 || j10 + nanoTime3 < j2) {
                    }
                }
                recyclerView.mAdapter.bindViewHolder(w1VarCreateViewHolder, iF3);
                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                k1 k1VarA2 = this.f2166g.a(w1VarCreateViewHolder.getItemViewType());
                long j11 = k1VarA2.d;
                if (j11 != 0) {
                    nanoTime4 = (nanoTime4 / 4) + ((j11 / 4) * 3);
                }
                k1VarA2.d = nanoTime4;
                if (recyclerView.isAccessibilityEnabled()) {
                    View view3 = w1VarCreateViewHolder.itemView;
                    WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                    if (androidx.core.view.e0.c(view3) == 0) {
                        androidx.core.view.e0.s(view3, 1);
                    }
                    y1 y1Var = recyclerView.mAccessibilityDelegate;
                    if (y1Var != null) {
                        androidx.core.view.c itemDelegate = y1Var.getItemDelegate();
                        if (itemDelegate instanceof x1) {
                            x1 x1Var = (x1) itemDelegate;
                            x1Var.getClass();
                            androidx.core.view.c cVarC = androidx.core.view.t0.c(view3);
                            if (cVarC != null && cVarC != x1Var) {
                                x1Var.f2264b.put(view3, cVarC);
                            }
                        }
                        androidx.core.view.t0.j(view3, itemDelegate);
                    }
                }
                if (recyclerView.mState.f2223g) {
                    w1VarCreateViewHolder.mPreLayoutPosition = i9;
                }
                z11 = true;
            }
            layoutParams = w1VarCreateViewHolder.itemView.getLayoutParams();
            if (layoutParams == null) {
                f1Var = (f1) recyclerView.generateDefaultLayoutParams();
                w1VarCreateViewHolder.itemView.setLayoutParams(f1Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                f1Var = (f1) layoutParams;
            } else {
                f1Var = (f1) recyclerView.generateLayoutParams(layoutParams);
                w1VarCreateViewHolder.itemView.setLayoutParams(f1Var);
            }
            f1Var.f2095a = w1VarCreateViewHolder;
            f1Var.d = !z10 && z11;
            return w1VarCreateViewHolder;
        }
        w1VarCreateViewHolder.mPreLayoutPosition = i9;
        z11 = false;
        layoutParams = w1VarCreateViewHolder.itemView.getLayoutParams();
        if (layoutParams == null) {
            f1Var = (f1) recyclerView.generateDefaultLayoutParams();
            w1VarCreateViewHolder.itemView.setLayoutParams(f1Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            f1Var = (f1) recyclerView.generateLayoutParams(layoutParams);
            w1VarCreateViewHolder.itemView.setLayoutParams(f1Var);
        } else {
            f1Var = (f1) layoutParams;
        }
        f1Var.f2095a = w1VarCreateViewHolder;
        f1Var.d = !z10 && z11;
        return w1VarCreateViewHolder;
    }

    public final void k(w1 w1Var) {
        if (w1Var.mInChangeScrap) {
            this.f2163b.remove(w1Var);
        } else {
            this.f2162a.remove(w1Var);
        }
        w1Var.mScrapContainer = null;
        w1Var.mInChangeScrap = false;
        w1Var.clearReturnedFromScrapFlag();
    }

    public final void l() {
        e1 e1Var = this.f2167h.mLayout;
        this.f2165f = this.f2164e + (e1Var != null ? e1Var.f2087j : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f2165f; size--) {
            f(size);
        }
    }
}
