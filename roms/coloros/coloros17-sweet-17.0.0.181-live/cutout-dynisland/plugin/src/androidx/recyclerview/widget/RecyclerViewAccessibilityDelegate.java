package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.oplus.systemui.plugins.r8.D;
import com.oplus.systemui.plugins.r8.E;
import com.oplus.systemui.plugins.r8.K;
import com.oplus.systemui.plugins.r8.L;
import com.oplus.systemui.plugins.r8.Vp;
import com.oplus.systemui.plugins.r8.Yp;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerViewAccessibilityDelegate extends E {
    private final ItemDelegate mItemDelegate;
    final RecyclerView mRecyclerView;

    public static class ItemDelegate extends E {
        private Map<View, E> mOriginalItemDelegates = new WeakHashMap();
        final RecyclerViewAccessibilityDelegate mRecyclerViewDelegate;

        public ItemDelegate(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
            this.mRecyclerViewDelegate = recyclerViewAccessibilityDelegate;
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            E e = this.mOriginalItemDelegates.get(view);
            return e != null ? e.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public L getAccessibilityNodeProvider(View view) {
            E e = this.mOriginalItemDelegates.get(view);
            return e != null ? e.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        public E getAndRemoveOriginalDelegateForItem(View view) {
            return this.mOriginalItemDelegates.remove(view);
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                e.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public void onInitializeAccessibilityNodeInfo(View view, K k) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, k);
                return;
            }
            this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, k);
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                e.onInitializeAccessibilityNodeInfo(view, k);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, k);
            }
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                e.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            E e = this.mOriginalItemDelegates.get(viewGroup);
            return e != null ? e.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                if (e.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            return this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }

        public void saveOriginalDelegate(View view) {
            E e;
            WeakHashMap weakHashMap = Yp.a;
            View.AccessibilityDelegate accessibilityDelegateA = Vp.a(view);
            if (accessibilityDelegateA == null) {
                e = null;
            } else {
                e = accessibilityDelegateA instanceof D ? ((D) accessibilityDelegateA).a : new E(accessibilityDelegateA);
            }
            if (e == null || e == this) {
                return;
            }
            this.mOriginalItemDelegates.put(view, e);
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public void sendAccessibilityEvent(View view, int i) {
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                e.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        }

        @Override // com.oplus.systemui.plugins.r8.E
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            E e = this.mOriginalItemDelegates.get(view);
            if (e != null) {
                e.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public RecyclerViewAccessibilityDelegate(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        E itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof ItemDelegate)) {
            this.mItemDelegate = new ItemDelegate(this);
        } else {
            this.mItemDelegate = (ItemDelegate) itemDelegate;
        }
    }

    public E getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // com.oplus.systemui.plugins.r8.E
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.E
    public void onInitializeAccessibilityNodeInfo(View view, K k) {
        super.onInitializeAccessibilityNodeInfo(view, k);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        this.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(k);
    }

    @Override // com.oplus.systemui.plugins.r8.E
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        return this.mRecyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
