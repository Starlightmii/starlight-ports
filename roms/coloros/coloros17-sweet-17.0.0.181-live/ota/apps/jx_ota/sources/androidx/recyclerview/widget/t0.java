package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {
    private final u0 mObservable = new u0();
    private boolean mHasStableIds = false;
    private RecyclerView$Adapter$StateRestorationPolicy mStateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;

    public final void bindViewHolder(w1 w1Var, int i9) {
        boolean z10 = w1Var.mBindingAdapter == null;
        if (z10) {
            w1Var.mPosition = i9;
            if (hasStableIds()) {
                w1Var.mItemId = getItemId(i9);
            }
            w1Var.setFlags(1, 519);
            androidx.core.os.h.a("RV OnBindView");
        }
        w1Var.mBindingAdapter = this;
        onBindViewHolder(w1Var, i9, w1Var.getUnmodifiedPayloads());
        if (z10) {
            w1Var.clearPayload();
            ViewGroup.LayoutParams layoutParams = w1Var.itemView.getLayoutParams();
            if (layoutParams instanceof f1) {
                ((f1) layoutParams).c = true;
            }
            androidx.core.os.h.b();
        }
    }

    public boolean canRestoreState() {
        int i9 = s0.f2199a[this.mStateRestorationPolicy.ordinal()];
        if (i9 != 1) {
            return i9 != 2 || getItemCount() > 0;
        }
        return false;
    }

    public final w1 createViewHolder(ViewGroup viewGroup, int i9) {
        try {
            androidx.core.os.h.a("RV CreateView");
            w1 w1VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i9);
            if (w1VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            w1VarOnCreateViewHolder.mItemViewType = i9;
            androidx.core.os.h.b();
            return w1VarOnCreateViewHolder;
        } catch (Throwable th) {
            androidx.core.os.h.b();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(t0 t0Var, w1 w1Var, int i9) {
        if (t0Var == this) {
            return i9;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i9) {
        return -1L;
    }

    public int getItemViewType(int i9) {
        return 0;
    }

    public final RecyclerView$Adapter$StateRestorationPolicy getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i9) {
        this.mObservable.d(i9, 1, null);
    }

    public final void notifyItemInserted(int i9) {
        this.mObservable.e(i9, 1);
    }

    public final void notifyItemMoved(int i9, int i10) {
        this.mObservable.c(i9, i10);
    }

    public final void notifyItemRangeChanged(int i9, int i10) {
        this.mObservable.d(i9, i10, null);
    }

    public final void notifyItemRangeInserted(int i9, int i10) {
        this.mObservable.e(i9, i10);
    }

    public final void notifyItemRangeRemoved(int i9, int i10) {
        this.mObservable.f(i9, i10);
    }

    public final void notifyItemRemoved(int i9) {
        this.mObservable.f(i9, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(w1 w1Var, int i9);

    public void onBindViewHolder(w1 w1Var, int i9, List<Object> list) {
        onBindViewHolder(w1Var, i9);
    }

    public abstract w1 onCreateViewHolder(ViewGroup viewGroup, int i9);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(w1 w1Var) {
        return false;
    }

    public void onViewAttachedToWindow(w1 w1Var) {
    }

    public void onViewDetachedFromWindow(w1 w1Var) {
    }

    public void onViewRecycled(w1 w1Var) {
    }

    public void registerAdapterDataObserver(v0 v0Var) {
        this.mObservable.registerObserver(v0Var);
    }

    public void setHasStableIds(boolean z10) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z10;
    }

    public void setStateRestorationPolicy(RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        this.mStateRestorationPolicy = recyclerView$Adapter$StateRestorationPolicy;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(v0 v0Var) {
        this.mObservable.unregisterObserver(v0Var);
    }

    public final void notifyItemChanged(int i9, Object obj) {
        this.mObservable.d(i9, 1, obj);
    }

    public final void notifyItemRangeChanged(int i9, int i10, Object obj) {
        this.mObservable.d(i9, i10, obj);
    }
}
