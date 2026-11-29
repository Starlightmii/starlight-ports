package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class h6 extends d0 {
    public final /* synthetic */ int d;

    public h6(ViewPager viewPager) {
        this.d = 2;
    }

    @Override // defpackage.d0
    public void b(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 1:
                super.b(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.n() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setMaxScrollY(nestedScrollView.n());
                break;
            case 2:
                super.b(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                accessibilityEvent.setScrollable(false);
                accessibilityEvent.getEventType();
                break;
            default:
                super.b(view, accessibilityEvent);
                break;
        }
    }

    @Override // defpackage.d0
    public final void c(View view, f0 f0Var) {
        int iN;
        int i = this.d;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (i) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = f0Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                int[] iArr = DrawerLayout.z;
                WeakHashMap weakHashMap = ng.a;
                if (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) {
                    accessibilityNodeInfo.setParent(null);
                }
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo2 = f0Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityNodeInfo2.setClassName(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (iN = nestedScrollView.n()) > 0) {
                    accessibilityNodeInfo2.setScrollable(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        accessibilityNodeInfo2.addAction((AccessibilityNodeInfo.AccessibilityAction) e0.e.a);
                        accessibilityNodeInfo2.addAction((AccessibilityNodeInfo.AccessibilityAction) e0.f.a);
                    }
                    if (nestedScrollView.getScrollY() < iN) {
                        accessibilityNodeInfo2.addAction((AccessibilityNodeInfo.AccessibilityAction) e0.d.a);
                        accessibilityNodeInfo2.addAction((AccessibilityNodeInfo.AccessibilityAction) e0.g.a);
                    }
                    break;
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = f0Var.a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                accessibilityNodeInfo3.setClassName(ViewPager.class.getName());
                accessibilityNodeInfo3.setScrollable(false);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    @Override // defpackage.d0
    public boolean e(View view, int i, Bundle bundle) {
        int iMin;
        switch (this.d) {
            case 1:
                if (super.e(view, i, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    if (i == 4096) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.n());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), true, iMin - nestedScrollView.getScrollY());
                            return true;
                        }
                    } else if (i == 8192 || i == 16908344) {
                        int iMax = Math.max(nestedScrollView.getScrollY() - ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (iMax != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), true, iMax - nestedScrollView.getScrollY());
                            return true;
                        }
                    } else if (i == 16908346) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((nestedScrollView.getHeight() - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.n());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.u(0 - nestedScrollView.getScrollX(), true, iMin - nestedScrollView.getScrollY());
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                return super.e(view, i, bundle);
            default:
                return super.e(view, i, bundle);
        }
    }

    public /* synthetic */ h6(int i) {
        this.d = i;
    }
}
