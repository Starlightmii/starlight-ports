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

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1954c;
    public final List d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h1 f1957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1958h;

    public i1(RecyclerView recyclerView) {
        this.f1958h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f1952a = arrayList;
        this.f1953b = null;
        this.f1954c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.f1955e = 2;
        this.f1956f = 2;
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

    public final void a(s1 s1Var, boolean z10) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(s1Var);
        View view = s1Var.itemView;
        RecyclerView recyclerView = this.f1958h;
        u1 u1Var = recyclerView.mAccessibilityDelegate;
        if (u1Var != null) {
            i0.b itemDelegate = u1Var.getItemDelegate();
            i0.o0.j(view, itemDelegate instanceof t1 ? (i0.b) ((t1) itemDelegate).f2066b.remove(view) : null);
        }
        if (z10) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                throw new ClassCastException();
            }
            p0 p0Var = recyclerView.mAdapter;
            if (p0Var != null) {
                p0Var.onViewRecycled(s1Var);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.d(s1Var);
            }
        }
        s1Var.mBindingAdapter = null;
        s1Var.mOwnerRecyclerView = null;
        h1 h1VarC = c();
        h1VarC.getClass();
        int itemViewType = s1Var.getItemViewType();
        ArrayList arrayList = h1VarC.a(itemViewType).f1932a;
        if (((g1) h1VarC.f1947a.get(itemViewType)).f1933b <= arrayList.size()) {
            return;
        }
        s1Var.resetInternal();
        arrayList.add(s1Var);
    }

    public final int b(int i7) {
        RecyclerView recyclerView = this.f1958h;
        if (i7 >= 0 && i7 < recyclerView.mState.b()) {
            return !recyclerView.mState.f2024g ? i7 : recyclerView.mAdapterHelper.f(i7, 0);
        }
        StringBuilder sbS = a0.c.s("invalid position ", i7, ". State item count is ");
        sbS.append(recyclerView.mState.b());
        sbS.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(sbS.toString());
    }

    public final h1 c() {
        if (this.f1957g == null) {
            h1 h1Var = new h1();
            h1Var.f1947a = new SparseArray();
            h1Var.f1948b = 0;
            this.f1957g = h1Var;
        }
        return this.f1957g;
    }

    public final void e() {
        ArrayList arrayList = this.f1954c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            f(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            v vVar = this.f1958h.mPrefetchRegistry;
            int[] iArr = vVar.f2069c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            vVar.d = 0;
        }
    }

    public final void f(int i7) {
        ArrayList arrayList = this.f1954c;
        a((s1) arrayList.get(i7), true);
        arrayList.remove(i7);
    }

    public final void g(View view) {
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zIsTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f1958h;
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
    public final void h(s1 s1Var) {
        boolean z10;
        int i7;
        int i10;
        v vVar;
        int i11;
        int i12;
        boolean zIsScrap = s1Var.isScrap();
        RecyclerView recyclerView = this.f1958h;
        boolean z11 = false;
        boolean z12 = true;
        if (zIsScrap || s1Var.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(s1Var.isScrap());
            sb.append(" isAttached:");
            sb.append(s1Var.itemView.getParent() != null);
            sb.append(recyclerView.exceptionLabel());
            throw new IllegalArgumentException(sb.toString());
        }
        if (s1Var.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(s1Var);
            throw new IllegalArgumentException(a0.c.k(recyclerView, sb2));
        }
        if (s1Var.shouldIgnore()) {
            throw new IllegalArgumentException(a0.c.k(recyclerView, new StringBuilder("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.")));
        }
        boolean zDoesTransientStatePreventRecycling = s1Var.doesTransientStatePreventRecycling();
        p0 p0Var = recyclerView.mAdapter;
        if ((p0Var != null && zDoesTransientStatePreventRecycling && p0Var.onFailedToRecycleView(s1Var)) || s1Var.isRecyclable()) {
            if (this.f1956f <= 0 || s1Var.hasAnyOfTheFlags(526)) {
                z10 = false;
            } else {
                ArrayList arrayList = this.f1954c;
                int size = arrayList.size();
                if (size >= this.f1956f && size > 0) {
                    f(0);
                    size--;
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0) {
                    v vVar2 = recyclerView.mPrefetchRegistry;
                    int i13 = s1Var.mPosition;
                    if (vVar2.f2069c != null) {
                        int i14 = vVar2.d * 2;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= i14) {
                                i7 = size - 1;
                                loop1: while (i7 >= 0) {
                                    i10 = ((s1) arrayList.get(i7)).mPosition;
                                    vVar = recyclerView.mPrefetchRegistry;
                                    if (vVar.f2069c != null) {
                                        break;
                                    }
                                    i11 = vVar.d * 2;
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < i11) {
                                            break loop1;
                                        } else if (vVar.f2069c[i12] == i10) {
                                            break;
                                        } else {
                                            i12 += 2;
                                        }
                                    }
                                    i7--;
                                }
                                size = i7 + 1;
                            } else if (vVar2.f2069c[i15] != i13) {
                                i15 += 2;
                            }
                        }
                    } else {
                        i7 = size - 1;
                        loop1: while (i7 >= 0) {
                            i10 = ((s1) arrayList.get(i7)).mPosition;
                            vVar = recyclerView.mPrefetchRegistry;
                            if (vVar.f2069c != null) {
                                break;
                                break;
                            }
                            i11 = vVar.d * 2;
                            i12 = 0;
                            while (true) {
                                if (i12 < i11) {
                                    break loop1;
                                    break loop1;
                                } else if (vVar.f2069c[i12] == i10) {
                                    break;
                                } else {
                                    i12 += 2;
                                }
                            }
                            i7--;
                        }
                        size = i7 + 1;
                    }
                }
                arrayList.add(size, s1Var);
                z10 = true;
            }
            if (z10) {
                z12 = false;
            } else {
                a(s1Var, true);
            }
            z11 = z10;
        } else {
            z12 = false;
        }
        recyclerView.mViewInfoStore.d(s1Var);
        if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        s1Var.mBindingAdapter = null;
        s1Var.mOwnerRecyclerView = null;
    }

    public final void i(View view) {
        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean zHasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f1958h;
        if (!zHasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f1953b == null) {
                this.f1953b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.f1953b.add(childViewHolderInt);
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            throw new IllegalArgumentException(a0.c.k(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        childViewHolderInt.setScrapContainer(this, false);
        this.f1952a.add(childViewHolderInt);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0326 A[EDGE_INSN: B:178:0x0326->B:179:0x0327 BREAK  A[LOOP:3: B:173:0x030e->B:177:0x0323]] */
    /* JADX WARN: Code duplicated, block: B:265:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:266:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:268:0x04be  */
    /* JADX WARN: Code duplicated, block: B:269:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:274:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0082 A[EDGE_INSN: B:35:0x0082->B:36:0x0083 BREAK  A[LOOP:0: B:14:0x0028->B:20:0x0042]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v67 */
    public final s1 j(int i7, long j) {
        int i10;
        s1 s1VarCreateViewHolder;
        int i11;
        long j3;
        long j4;
        int i12;
        int i13;
        ViewGroup.LayoutParams layoutParams;
        b1 b1Var;
        ?? r5;
        RecyclerView recyclerViewFindNestedRecyclerView;
        s1 s1Var;
        View view;
        int iB;
        ?? r10;
        boolean z10;
        int size;
        int iF;
        int i14 = 1;
        RecyclerView recyclerView = this.f1958h;
        if (i7 < 0 || i7 >= recyclerView.mState.b()) {
            StringBuilder sbR = a0.c.r("Invalid item position ", i7, i7, "(", "). Item count:");
            sbR.append(recyclerView.mState.b());
            sbR.append(recyclerView.exceptionLabel());
            throw new IndexOutOfBoundsException(sbR.toString());
        }
        if (recyclerView.mState.f2024g) {
            ArrayList arrayList = this.f1953b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i15 = 0;
                while (true) {
                    if (i15 >= size) {
                        if (recyclerView.mAdapter.hasStableIds() && (iF = recyclerView.mAdapterHelper.f(i7, 0)) > 0 && iF < recyclerView.mAdapter.getItemCount()) {
                            long itemId = recyclerView.mAdapter.getItemId(iF);
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size) {
                                    s1VarCreateViewHolder = null;
                                    break;
                                }
                                s1 s1Var2 = (s1) this.f1953b.get(i16);
                                if (!s1Var2.wasReturnedFromScrap() && s1Var2.getItemId() == itemId) {
                                    s1Var2.addFlags(32);
                                    s1VarCreateViewHolder = s1Var2;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            s1VarCreateViewHolder = null;
                            break;
                        }
                    } else {
                        s1VarCreateViewHolder = (s1) this.f1953b.get(i15);
                        if (!s1VarCreateViewHolder.wasReturnedFromScrap() && s1VarCreateViewHolder.getLayoutPosition() == i7) {
                            s1VarCreateViewHolder.addFlags(32);
                            break;
                        }
                        i15++;
                    }
                }
            } else {
                s1VarCreateViewHolder = null;
                break;
            }
            i10 = s1VarCreateViewHolder != null ? 1 : 0;
        } else {
            i10 = 0;
            s1VarCreateViewHolder = null;
        }
        ArrayList arrayList2 = this.f1954c;
        ArrayList arrayList3 = this.f1952a;
        if (s1VarCreateViewHolder == null) {
            int size2 = arrayList3.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size2) {
                    ArrayList arrayList4 = recyclerView.mChildHelper.f1951c;
                    int size3 = arrayList4.size();
                    int i18 = 0;
                    while (true) {
                        if (i18 >= size3) {
                            i11 = i14;
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i18);
                        s1 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
                        i11 = i14;
                        if (childViewHolderInt.getLayoutPosition() == i7 && !childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved()) {
                            break;
                        }
                        i18++;
                        i14 = i11;
                    }
                    if (view == null) {
                        int size4 = arrayList2.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= size4) {
                                s1VarCreateViewHolder = null;
                                break;
                            }
                            s1 s1Var3 = (s1) arrayList2.get(i19);
                            if (!s1Var3.isInvalid() && s1Var3.getLayoutPosition() == i7 && !s1Var3.isAttachedToTransitionOverlay()) {
                                arrayList2.remove(i19);
                                s1VarCreateViewHolder = s1Var3;
                                break;
                            }
                            i19++;
                        }
                    } else {
                        s1 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                        i iVar = recyclerView.mChildHelper;
                        int iIndexOfChild = iVar.f1949a.f1993a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                        }
                        l9.g gVar = iVar.f1950b;
                        if (!gVar.d(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                        }
                        gVar.a(iIndexOfChild);
                        iVar.j(view);
                        i iVar2 = recyclerView.mChildHelper;
                        int iIndexOfChild2 = iVar2.f1949a.f1993a.indexOfChild(view);
                        if (iIndexOfChild2 == -1) {
                            iB = -1;
                        } else {
                            l9.g gVar2 = iVar2.f1950b;
                            if (gVar2.d(iIndexOfChild2)) {
                                iB = -1;
                            } else {
                                iB = iIndexOfChild2 - gVar2.b(iIndexOfChild2);
                            }
                        }
                        if (iB == -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(childViewHolderInt2);
                            throw new IllegalStateException(a0.c.k(recyclerView, sb));
                        }
                        recyclerView.mChildHelper.c(iB);
                        i(view);
                        childViewHolderInt2.addFlags(8224);
                        s1VarCreateViewHolder = childViewHolderInt2;
                        break;
                    }
                } else {
                    s1 s1Var4 = (s1) arrayList3.get(i17);
                    if (!s1Var4.wasReturnedFromScrap() && s1Var4.getLayoutPosition() == i7 && !s1Var4.isInvalid() && (recyclerView.mState.f2024g || !s1Var4.isRemoved())) {
                        s1Var4.addFlags(32);
                        i11 = 1;
                        s1VarCreateViewHolder = s1Var4;
                        break;
                    }
                    i17++;
                }
            }
            if (s1VarCreateViewHolder != null) {
                if (s1VarCreateViewHolder.isRemoved()) {
                    z10 = recyclerView.mState.f2024g;
                } else {
                    int i20 = s1VarCreateViewHolder.mPosition;
                    if (i20 < 0 || i20 >= recyclerView.mAdapter.getItemCount()) {
                        StringBuilder sb2 = new StringBuilder("Inconsistency detected. Invalid view holder adapter position");
                        sb2.append(s1VarCreateViewHolder);
                        throw new IndexOutOfBoundsException(a0.c.k(recyclerView, sb2));
                    }
                    r10 = ((recyclerView.mState.f2024g || recyclerView.mAdapter.getItemViewType(s1VarCreateViewHolder.mPosition) == s1VarCreateViewHolder.getItemViewType()) && (!recyclerView.mAdapter.hasStableIds() || s1VarCreateViewHolder.getItemId() == recyclerView.mAdapter.getItemId(s1VarCreateViewHolder.mPosition))) ? i11 : 0;
                }
                if (r10 == 0) {
                    s1VarCreateViewHolder.addFlags(4);
                    if (s1VarCreateViewHolder.isScrap()) {
                        r10 = z10;
                        recyclerView.removeDetachedView(s1VarCreateViewHolder.itemView, false);
                        s1VarCreateViewHolder.unScrap();
                    } else if (s1VarCreateViewHolder.wasReturnedFromScrap()) {
                        r10 = z10;
                        s1VarCreateViewHolder.clearReturnedFromScrapFlag();
                    }
                    r10 = z10;
                    h(s1VarCreateViewHolder);
                    s1VarCreateViewHolder = null;
                } else {
                    r10 = z10;
                    i10 = i11;
                }
            }
        } else {
            i11 = 1;
        }
        if (s1VarCreateViewHolder == null) {
            int iF2 = recyclerView.mAdapterHelper.f(i7, 0);
            if (iF2 < 0 || iF2 >= recyclerView.mAdapter.getItemCount()) {
                StringBuilder sbR2 = a0.c.r("Inconsistency detected. Invalid item position ", i7, iF2, "(offset:", ").state:");
                sbR2.append(recyclerView.mState.b());
                sbR2.append(recyclerView.exceptionLabel());
                throw new IndexOutOfBoundsException(sbR2.toString());
            }
            int itemViewType = recyclerView.mAdapter.getItemViewType(iF2);
            j3 = 3;
            if (recyclerView.mAdapter.hasStableIds()) {
                long itemId2 = recyclerView.mAdapter.getItemId(iF2);
                int size5 = arrayList3.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        j4 = 4;
                        int size6 = arrayList2.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                s1VarCreateViewHolder = (s1) arrayList2.get(size6);
                                if (s1VarCreateViewHolder.getItemId() != itemId2 || s1VarCreateViewHolder.isAttachedToTransitionOverlay()) {
                                    size6--;
                                } else {
                                    if (itemViewType == s1VarCreateViewHolder.getItemViewType()) {
                                        arrayList2.remove(size6);
                                        break;
                                    }
                                    f(size6);
                                }
                            }
                            s1VarCreateViewHolder = null;
                            break;
                        }
                    }
                    j4 = 4;
                    s1 s1Var5 = (s1) arrayList3.get(size5);
                    if (s1Var5.getItemId() == itemId2 && !s1Var5.wasReturnedFromScrap()) {
                        if (itemViewType == s1Var5.getItemViewType()) {
                            s1Var5.addFlags(32);
                            if (s1Var5.isRemoved() && !recyclerView.mState.f2024g) {
                                s1Var5.setFlags(2, 14);
                            }
                            s1VarCreateViewHolder = s1Var5;
                            break;
                        }
                        arrayList3.remove(size5);
                        recyclerView.removeDetachedView(s1Var5.itemView, false);
                        s1 childViewHolderInt3 = RecyclerView.getChildViewHolderInt(s1Var5.itemView);
                        childViewHolderInt3.mScrapContainer = null;
                        childViewHolderInt3.mInChangeScrap = false;
                        childViewHolderInt3.clearReturnedFromScrapFlag();
                        h(childViewHolderInt3);
                    }
                    size5--;
                }
                if (s1VarCreateViewHolder != null) {
                    s1VarCreateViewHolder.mPosition = iF2;
                    i10 = i11;
                }
            } else {
                j4 = 4;
            }
            if (s1VarCreateViewHolder == null) {
                g1 g1Var = (g1) c().f1947a.get(itemViewType);
                if (g1Var == null) {
                    s1Var = null;
                    break;
                }
                ArrayList arrayList5 = g1Var.f1932a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            s1Var = null;
                            break;
                        }
                        if (!((s1) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                            s1Var = (s1) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    s1Var = null;
                    break;
                }
                if (s1Var != null) {
                    s1Var.resetInternal();
                    if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                        View view2 = s1Var.itemView;
                        if (view2 instanceof ViewGroup) {
                            d((ViewGroup) view2, false);
                        }
                    }
                }
                s1VarCreateViewHolder = s1Var;
            }
            if (s1VarCreateViewHolder == null) {
                long nanoTime = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j6 = this.f1957g.a(itemViewType).f1934c;
                    if (((j6 == 0 || j6 + nanoTime < j) ? i11 : 0) == 0) {
                        return null;
                    }
                }
                s1VarCreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType);
                if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(s1VarCreateViewHolder.itemView)) != null) {
                    s1VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                }
                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                g1 g1VarA = this.f1957g.a(itemViewType);
                long j7 = g1VarA.f1934c;
                if (j7 != 0) {
                    nanoTime2 = (nanoTime2 / j4) + ((j7 / j4) * 3);
                }
                g1VarA.f1934c = nanoTime2;
            }
        } else {
            j3 = 3;
            j4 = 4;
        }
        if (i10 != 0 && !recyclerView.mState.f2024g && s1VarCreateViewHolder.hasAnyOfTheFlags(8192)) {
            s1VarCreateViewHolder.setFlags(0, 8192);
            if (recyclerView.mState.j) {
                w0.b(s1VarCreateViewHolder);
                w0 w0Var = recyclerView.mItemAnimator;
                s1VarCreateViewHolder.getUnmodifiedPayloads();
                w0Var.getClass();
                v0 v0Var = new v0();
                v0Var.a(s1VarCreateViewHolder);
                recyclerView.recordAnimationInfoIfBouncedHiddenView(s1VarCreateViewHolder, v0Var);
            }
        }
        if (!recyclerView.mState.f2024g || !s1VarCreateViewHolder.isBound()) {
            if (!s1VarCreateViewHolder.isBound() || s1VarCreateViewHolder.needsUpdate() || s1VarCreateViewHolder.isInvalid()) {
                int iF3 = recyclerView.mAdapterHelper.f(i7, 0);
                s1VarCreateViewHolder.mBindingAdapter = null;
                s1VarCreateViewHolder.mOwnerRecyclerView = recyclerView;
                int itemViewType2 = s1VarCreateViewHolder.getItemViewType();
                long nanoTime3 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j10 = this.f1957g.a(itemViewType2).d;
                    if (j10 == 0 || j10 + nanoTime3 < j) {
                    }
                }
                recyclerView.mAdapter.bindViewHolder(s1VarCreateViewHolder, iF3);
                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                g1 g1VarA2 = this.f1957g.a(s1VarCreateViewHolder.getItemViewType());
                long j11 = g1VarA2.d;
                if (j11 != 0) {
                    nanoTime4 = (nanoTime4 / j4) + ((j11 / j4) * j3);
                }
                g1VarA2.d = nanoTime4;
                if (recyclerView.isAccessibilityEnabled()) {
                    View view3 = s1VarCreateViewHolder.itemView;
                    WeakHashMap weakHashMap = i0.o0.f6329a;
                    if (view3.getImportantForAccessibility() == 0) {
                        i12 = i11;
                        view3.setImportantForAccessibility(i12);
                    } else {
                        i12 = i11;
                    }
                    u1 u1Var = recyclerView.mAccessibilityDelegate;
                    if (u1Var != null) {
                        i0.b itemDelegate = u1Var.getItemDelegate();
                        if (itemDelegate instanceof t1) {
                            t1 t1Var = (t1) itemDelegate;
                            t1Var.getClass();
                            i0.b bVarC = i0.o0.c(view3);
                            if (bVarC != null && bVarC != t1Var) {
                                t1Var.f2066b.put(view3, bVarC);
                            }
                        }
                        i0.o0.j(view3, itemDelegate);
                    }
                } else {
                    i12 = i11;
                }
                if (recyclerView.mState.f2024g) {
                    s1VarCreateViewHolder.mPreLayoutPosition = i7;
                }
                i13 = i12;
            }
            layoutParams = s1VarCreateViewHolder.itemView.getLayoutParams();
            if (layoutParams == null) {
                b1Var = (b1) recyclerView.generateDefaultLayoutParams();
                s1VarCreateViewHolder.itemView.setLayoutParams(b1Var);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                b1Var = (b1) layoutParams;
            } else {
                b1Var = (b1) recyclerView.generateLayoutParams(layoutParams);
                s1VarCreateViewHolder.itemView.setLayoutParams(b1Var);
            }
            b1Var.f1860a = s1VarCreateViewHolder;
            if (i10 != 0 || i13 == 0) {
                r5 = 0;
            } else {
                r5 = i12;
            }
            b1Var.d = r5;
            return s1VarCreateViewHolder;
        }
        s1VarCreateViewHolder.mPreLayoutPosition = i7;
        i13 = 0;
        i12 = i11;
        layoutParams = s1VarCreateViewHolder.itemView.getLayoutParams();
        if (layoutParams == null) {
            b1Var = (b1) recyclerView.generateDefaultLayoutParams();
            s1VarCreateViewHolder.itemView.setLayoutParams(b1Var);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            b1Var = (b1) recyclerView.generateLayoutParams(layoutParams);
            s1VarCreateViewHolder.itemView.setLayoutParams(b1Var);
        } else {
            b1Var = (b1) layoutParams;
        }
        b1Var.f1860a = s1VarCreateViewHolder;
        if (i10 != 0) {
            r5 = 0;
        } else {
            r5 = 0;
        }
        b1Var.d = r5;
        return s1VarCreateViewHolder;
    }

    public final void k(s1 s1Var) {
        if (s1Var.mInChangeScrap) {
            this.f1953b.remove(s1Var);
        } else {
            this.f1952a.remove(s1Var);
        }
        s1Var.mScrapContainer = null;
        s1Var.mInChangeScrap = false;
        s1Var.clearReturnedFromScrapFlag();
    }

    public final void l() {
        a1 a1Var = this.f1958h.mLayout;
        this.f1956f = this.f1955e + (a1Var != null ? a1Var.j : 0);
        ArrayList arrayList = this.f1954c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f1956f; size--) {
            f(size);
        }
    }
}
