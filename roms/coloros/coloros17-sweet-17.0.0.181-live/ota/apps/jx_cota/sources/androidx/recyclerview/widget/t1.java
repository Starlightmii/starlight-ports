package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f2065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f2066b = new WeakHashMap();

    public t1(u1 u1Var) {
        this.f2065a = u1Var;
    }

    @Override // i0.b
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        return bVar != null ? bVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // i0.b
    public final j0.i getAccessibilityNodeProvider(View view) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        return bVar != null ? bVar.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    @Override // i0.b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            bVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        u1 u1Var = this.f2065a;
        if (u1Var.shouldIgnore() || u1Var.mRecyclerView.getLayoutManager() == null) {
            super.onInitializeAccessibilityNodeInfo(view, gVar);
            return;
        }
        u1Var.mRecyclerView.getLayoutManager().X(view, gVar);
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            bVar.onInitializeAccessibilityNodeInfo(view, gVar);
        } else {
            super.onInitializeAccessibilityNodeInfo(view, gVar);
        }
    }

    @Override // i0.b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            bVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // i0.b
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        i0.b bVar = (i0.b) this.f2066b.get(viewGroup);
        return bVar != null ? bVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // i0.b
    public final boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        u1 u1Var = this.f2065a;
        if (u1Var.shouldIgnore() || u1Var.mRecyclerView.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i7, bundle);
        }
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            if (bVar.performAccessibilityAction(view, i7, bundle)) {
                return true;
            }
        } else if (super.performAccessibilityAction(view, i7, bundle)) {
            return true;
        }
        i1 i1Var = u1Var.mRecyclerView.getLayoutManager().f1843b.mRecycler;
        return false;
    }

    @Override // i0.b
    public final void sendAccessibilityEvent(View view, int i7) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEvent(view, i7);
        } else {
            super.sendAccessibilityEvent(view, i7);
        }
    }

    @Override // i0.b
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        i0.b bVar = (i0.b) this.f2066b.get(view);
        if (bVar != null) {
            bVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
