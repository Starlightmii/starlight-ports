package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class y1 extends androidx.core.view.c {
    private final x1 mItemDelegate;
    final RecyclerView mRecyclerView;

    public y1(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        androidx.core.view.c itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof x1)) {
            this.mItemDelegate = new x1(this);
        } else {
            this.mItemDelegate = (x1) itemDelegate;
        }
    }

    public androidx.core.view.c getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // androidx.core.view.c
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

    @Override // androidx.core.view.c
    public void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        e1 layoutManager = this.mRecyclerView.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f2081b;
        layoutManager.W(recyclerView.mRecycler, recyclerView.mState, eVar);
    }

    @Override // androidx.core.view.c
    public boolean performAccessibilityAction(View view, int i9, Bundle bundle) {
        if (super.performAccessibilityAction(view, i9, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        e1 layoutManager = this.mRecyclerView.getLayoutManager();
        RecyclerView recyclerView = layoutManager.f2081b;
        return layoutManager.j0(recyclerView.mRecycler, recyclerView.mState, i9, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
