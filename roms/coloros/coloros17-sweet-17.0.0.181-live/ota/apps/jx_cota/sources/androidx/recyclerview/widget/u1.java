package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class u1 extends i0.b {
    private final t1 mItemDelegate;
    final RecyclerView mRecyclerView;

    public u1(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        i0.b itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof t1)) {
            this.mItemDelegate = new t1(this);
        } else {
            this.mItemDelegate = (t1) itemDelegate;
        }
    }

    public i0.b getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // i0.b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().V(accessibilityEvent);
        }
    }

    @Override // i0.b
    public void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        super.onInitializeAccessibilityNodeInfo(view, gVar);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        a1 layoutManager = this.mRecyclerView.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1843b;
        layoutManager.W(recyclerView.mRecycler, recyclerView.mState, gVar);
    }

    @Override // i0.b
    public boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        if (super.performAccessibilityAction(view, i7, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        a1 layoutManager = this.mRecyclerView.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f1843b;
        return layoutManager.j0(recyclerView.mRecycler, recyclerView.mState, i7, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
