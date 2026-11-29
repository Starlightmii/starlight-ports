package androidx.slidingpanelayout.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import i0.o0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f2140a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SlidingPaneLayout f2141b;

    public f(SlidingPaneLayout slidingPaneLayout) {
        this.f2141b = slidingPaneLayout;
    }

    @Override // i0.b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, j0.g gVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        super.onInitializeAccessibilityNodeInfo(view, new j0.g(accessibilityNodeInfoObtain));
        Rect rect = this.f2140a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect);
        accessibilityNodeInfo.setBoundsInScreen(rect);
        accessibilityNodeInfo.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
        accessibilityNodeInfo.setPackageName(accessibilityNodeInfoObtain.getPackageName());
        gVar.i(accessibilityNodeInfoObtain.getClassName());
        gVar.k(accessibilityNodeInfoObtain.getContentDescription());
        accessibilityNodeInfo.setEnabled(accessibilityNodeInfoObtain.isEnabled());
        accessibilityNodeInfo.setClickable(accessibilityNodeInfoObtain.isClickable());
        accessibilityNodeInfo.setFocusable(accessibilityNodeInfoObtain.isFocusable());
        accessibilityNodeInfo.setFocused(accessibilityNodeInfoObtain.isFocused());
        accessibilityNodeInfo.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
        accessibilityNodeInfo.setSelected(accessibilityNodeInfoObtain.isSelected());
        accessibilityNodeInfo.setLongClickable(accessibilityNodeInfoObtain.isLongClickable());
        gVar.a(accessibilityNodeInfoObtain.getActions());
        accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities());
        gVar.i("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        gVar.f6408b = -1;
        accessibilityNodeInfo.setSource(view);
        WeakHashMap weakHashMap = o0.f6329a;
        Object parentForAccessibility = view.getParentForAccessibility();
        if (parentForAccessibility instanceof View) {
            accessibilityNodeInfo.setParent((View) parentForAccessibility);
        }
        SlidingPaneLayout slidingPaneLayout = this.f2141b;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = slidingPaneLayout.getChildAt(i7);
            if (!slidingPaneLayout.a(childAt) && childAt.getVisibility() == 0) {
                childAt.setImportantForAccessibility(1);
                accessibilityNodeInfo.addChild(childAt);
            }
        }
    }

    @Override // i0.b
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (this.f2141b.a(view)) {
            return false;
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }
}
