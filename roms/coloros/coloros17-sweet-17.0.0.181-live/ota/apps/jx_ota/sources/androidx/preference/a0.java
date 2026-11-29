package androidx.preference;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.t0;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends androidx.core.view.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1927b;

    public /* synthetic */ a0(Object obj, int i9) {
        this.f1926a = i9;
        this.f1927b = obj;
    }

    @Override // androidx.core.view.c
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        Object obj = this.f1927b;
        switch (this.f1926a) {
            case 3:
                if (accessibilityEvent.getEventType() != 32) {
                    return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                DrawerLayout drawerLayout = (DrawerLayout) obj;
                View viewF = drawerLayout.f();
                if (viewF != null) {
                    int iH = drawerLayout.h(viewF);
                    drawerLayout.getClass();
                    WeakHashMap weakHashMap = t0.f1408a;
                    Gravity.getAbsoluteGravity(iH, androidx.core.view.f0.d(drawerLayout));
                }
                return true;
            case 4:
            default:
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            case 5:
                return ((androidx.core.view.c) obj).dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // androidx.core.view.c
    public a0.g getAccessibilityNodeProvider(View view) {
        switch (this.f1926a) {
            case 5:
                return ((androidx.core.view.c) this.f1927b).getAccessibilityNodeProvider(view);
            default:
                return super.getAccessibilityNodeProvider(view);
        }
    }

    @Override // androidx.core.view.c
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1926a) {
            case 3:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            case 4:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) this.f1927b;
                viewPager.getClass();
                accessibilityEvent.setScrollable(false);
                if (accessibilityEvent.getEventType() == 4096) {
                    viewPager.getClass();
                }
                break;
            case 5:
                ((androidx.core.view.c) this.f1927b).onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // androidx.core.view.c
    public final void onInitializeAccessibilityNodeInfo(View view, a0.e eVar) {
        Object obj = this.f1927b;
        switch (this.f1926a) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.f1931b.onInitializeAccessibilityNodeInfo(view, eVar);
                RecyclerView recyclerView = b0Var.f1930a;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                androidx.recyclerview.widget.t0 adapter = recyclerView.getAdapter();
                if (adapter instanceof u) {
                    ((u) adapter).c(childAdapterPosition);
                    break;
                }
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                int i9 = MaterialButtonToggleGroup.f5401p;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                materialButtonToggleGroup.getClass();
                int i10 = -1;
                if (view instanceof MaterialButton) {
                    int i11 = 0;
                    for (int i12 = 0; i12 < materialButtonToggleGroup.getChildCount(); i12++) {
                        if (materialButtonToggleGroup.getChildAt(i12) == view) {
                            i10 = i11;
                        } else {
                            if ((materialButtonToggleGroup.getChildAt(i12) instanceof MaterialButton) && materialButtonToggleGroup.c(i12)) {
                                i11++;
                            }
                        }
                    }
                }
                eVar.i(com.coui.appcompat.progressbar.o.g(0, 1, i10, 1, ((MaterialButton) view).f5397t));
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                MaterialCalendar materialCalendar = (MaterialCalendar) obj;
                eVar.f32a.setHintText(materialCalendar.f5484i0.getVisibility() == 0 ? materialCalendar.o(com.google.android.material.R$string.mtrl_picker_toggle_to_year_selection) : materialCalendar.o(com.google.android.material.R$string.mtrl_picker_toggle_to_day_selection));
                break;
            case 3:
                int[] iArr = DrawerLayout.H;
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.h("androidx.drawerlayout.widget.DrawerLayout");
                AccessibilityNodeInfo accessibilityNodeInfo = eVar.f32a;
                accessibilityNodeInfo.setFocusable(false);
                accessibilityNodeInfo.setFocused(false);
                eVar.f(a0.c.f18e);
                eVar.f(a0.c.f19f);
                break;
            case 4:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                eVar.h(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) obj;
                viewPager.getClass();
                eVar.k(false);
                viewPager.getClass();
                break;
            default:
                ((androidx.core.view.c) obj).onInitializeAccessibilityNodeInfo(view, eVar);
                break;
        }
    }

    @Override // androidx.core.view.c
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1926a) {
            case 5:
                ((androidx.core.view.c) this.f1927b).onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
            default:
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // androidx.core.view.c
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1926a) {
            case 3:
                int[] iArr = DrawerLayout.H;
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            case 4:
            default:
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            case 5:
                return ((androidx.core.view.c) this.f1927b).onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    @Override // androidx.core.view.c
    public boolean performAccessibilityAction(View view, int i9, Bundle bundle) {
        switch (this.f1926a) {
            case 0:
                return ((b0) this.f1927b).f1931b.performAccessibilityAction(view, i9, bundle);
            case 4:
                if (super.performAccessibilityAction(view, i9, bundle)) {
                    return true;
                }
                ViewPager viewPager = (ViewPager) this.f1927b;
                if (i9 == 4096 || i9 == 8192) {
                    viewPager.getClass();
                }
                return false;
            case 5:
                return ((androidx.core.view.c) this.f1927b).performAccessibilityAction(view, i9, bundle);
            default:
                return super.performAccessibilityAction(view, i9, bundle);
        }
    }

    @Override // androidx.core.view.c
    public void sendAccessibilityEvent(View view, int i9) {
        switch (this.f1926a) {
            case 5:
                ((androidx.core.view.c) this.f1927b).sendAccessibilityEvent(view, i9);
                break;
            default:
                super.sendAccessibilityEvent(view, i9);
                break;
        }
    }

    @Override // androidx.core.view.c
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1926a) {
            case 5:
                ((androidx.core.view.c) this.f1927b).sendAccessibilityEventUnchecked(view, accessibilityEvent);
                break;
            default:
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
                break;
        }
    }

    public a0() {
        this.f1926a = 5;
        this.f1927b = new androidx.core.view.c();
    }

    public a0(DrawerLayout drawerLayout) {
        this.f1926a = 3;
        this.f1927b = drawerLayout;
        new Rect();
    }
}
