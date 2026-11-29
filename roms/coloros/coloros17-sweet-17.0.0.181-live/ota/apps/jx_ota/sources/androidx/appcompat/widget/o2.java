package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView f837a;

    /* JADX WARN: Illegal instructions before constructor call */
    public o2(ScrollingTabContainerView scrollingTabContainerView, Context context) {
        this.f837a = scrollingTabContainerView;
        int i9 = R$attr.actionBarTabStyle;
        super(context, null, i9);
        n3 n3VarF = n3.f(context, null, new int[]{R.attr.background}, i9, 0);
        if (n3VarF.f820b.hasValue(0)) {
            setBackgroundDrawable(n3VarF.b(0));
        }
        n3VarF.g();
        setGravity(8388627);
        throw null;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        ScrollingTabContainerView scrollingTabContainerView = this.f837a;
        if (scrollingTabContainerView.f638e > 0) {
            int measuredWidth = getMeasuredWidth();
            int i11 = scrollingTabContainerView.f638e;
            if (measuredWidth > i11) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), i10);
            }
        }
    }

    @Override // android.view.View
    public final void setSelected(boolean z10) {
        boolean z11 = isSelected() != z10;
        super.setSelected(z10);
        if (z11 && z10) {
            sendAccessibilityEvent(4);
        }
    }
}
