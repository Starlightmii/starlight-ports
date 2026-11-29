package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    private final q0 mObservable = new q0();
    private boolean mHasStableIds = false;
    private o0 mStateRestorationPolicy = o0.f1998a;

    public final void bindViewHolder(s1 s1Var, int i7) {
        boolean z10 = s1Var.mBindingAdapter == null;
        if (z10) {
            s1Var.mPosition = i7;
            if (hasStableIds()) {
                s1Var.mItemId = getItemId(i7);
            }
            s1Var.setFlags(1, 519);
            Trace.beginSection("RV OnBindView");
        }
        s1Var.mBindingAdapter = this;
        onBindViewHolder(s1Var, i7, s1Var.getUnmodifiedPayloads());
        if (z10) {
            s1Var.clearPayload();
            ViewGroup.LayoutParams layoutParams = s1Var.itemView.getLayoutParams();
            if (layoutParams instanceof b1) {
                ((b1) layoutParams).f1862c = true;
            }
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int iOrdinal = this.mStateRestorationPolicy.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
        } else if (getItemCount() <= 0) {
            return false;
        }
        return true;
    }

    public final s1 createViewHolder(ViewGroup viewGroup, int i7) {
        try {
            Trace.beginSection("RV CreateView");
            s1 s1VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i7);
            if (s1VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            s1VarOnCreateViewHolder.mItemViewType = i7;
            Trace.endSection();
            return s1VarOnCreateViewHolder;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(p0 p0Var, s1 s1Var, int i7) {
        if (p0Var == this) {
            return i7;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i7) {
        return -1L;
    }

    public int getItemViewType(int i7) {
        return 0;
    }

    public final o0 getStateRestorationPolicy() {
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

    public final void notifyItemChanged(int i7) {
        this.mObservable.d(i7, 1, null);
    }

    public final void notifyItemInserted(int i7) {
        this.mObservable.e(i7, 1);
    }

    public final void notifyItemMoved(int i7, int i10) {
        this.mObservable.c(i7, i10);
    }

    public final void notifyItemRangeChanged(int i7, int i10) {
        this.mObservable.d(i7, i10, null);
    }

    public final void notifyItemRangeInserted(int i7, int i10) {
        this.mObservable.e(i7, i10);
    }

    public final void notifyItemRangeRemoved(int i7, int i10) {
        this.mObservable.f(i7, i10);
    }

    public final void notifyItemRemoved(int i7) {
        this.mObservable.f(i7, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(s1 s1Var, int i7);

    public void onBindViewHolder(s1 s1Var, int i7, List<Object> list) {
        onBindViewHolder(s1Var, i7);
    }

    public abstract s1 onCreateViewHolder(ViewGroup viewGroup, int i7);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(s1 s1Var) {
        return false;
    }

    public void onViewAttachedToWindow(s1 s1Var) {
    }

    public void onViewDetachedFromWindow(s1 s1Var) {
    }

    public void onViewRecycled(s1 s1Var) {
    }

    public void registerAdapterDataObserver(r0 r0Var) {
        this.mObservable.registerObserver(r0Var);
    }

    public void setHasStableIds(boolean z10) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z10;
    }

    public void setStateRestorationPolicy(o0 o0Var) {
        this.mStateRestorationPolicy = o0Var;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(r0 r0Var) {
        this.mObservable.unregisterObserver(r0Var);
    }

    public final void notifyItemChanged(int i7, Object obj) {
        this.mObservable.d(i7, 1, obj);
    }

    public final void notifyItemRangeChanged(int i7, int i10, Object obj) {
        this.mObservable.d(i7, i10, obj);
    }
}
