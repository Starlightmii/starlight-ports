package com.google.android.material.button;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R$string;
import com.google.android.material.datepicker.s;
import i0.o0;
import j0.g;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4345b;

    public /* synthetic */ e(int i7, Object obj) {
        this.f4344a = i7;
        this.f4345b = obj;
    }

    @Override // i0.b
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4344a) {
            case 3:
                if (accessibilityEvent.getEventType() != 32) {
                    return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                DrawerLayout drawerLayout = (DrawerLayout) this.f4345b;
                View viewF = drawerLayout.f();
                if (viewF != null) {
                    int iH = drawerLayout.h(viewF);
                    drawerLayout.getClass();
                    WeakHashMap weakHashMap = o0.f6329a;
                    Gravity.getAbsoluteGravity(iH, drawerLayout.getLayoutDirection());
                }
                return true;
            default:
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // i0.b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4344a) {
            case 2:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) this.f4345b;
                viewPager.getClass();
                accessibilityEvent.setScrollable(false);
                if (accessibilityEvent.getEventType() == 4096) {
                    viewPager.getClass();
                }
                break;
            case 3:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // i0.b
    public final void onInitializeAccessibilityNodeInfo(View view, g gVar) {
        int i7;
        Object obj = this.f4345b;
        switch (this.f4344a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                int i10 = MaterialButtonToggleGroup.f4317k;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                if (view instanceof MaterialButton) {
                    i7 = 0;
                    for (int i11 = 0; i11 < materialButtonToggleGroup.getChildCount(); i11++) {
                        if (materialButtonToggleGroup.getChildAt(i11) != view) {
                            if ((materialButtonToggleGroup.getChildAt(i11) instanceof MaterialButton) && materialButtonToggleGroup.c(i11)) {
                                i7++;
                            }
                        }
                    }
                    i7 = -1;
                } else {
                    i7 = -1;
                }
                gVar.j(j0.f.a(0, 1, i7, 1, ((MaterialButton) view).f4313n));
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                s sVar = (s) obj;
                gVar.f6407a.setHintText(sVar.f4479k.getVisibility() == 0 ? sVar.getString(R$string.mtrl_picker_toggle_to_year_selection) : sVar.getString(R$string.mtrl_picker_toggle_to_day_selection));
                break;
            case 2:
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                gVar.i(ViewPager.class.getName());
                ViewPager viewPager = (ViewPager) obj;
                viewPager.getClass();
                gVar.l(false);
                viewPager.getClass();
                break;
            default:
                int[] iArr = DrawerLayout.B;
                super.onInitializeAccessibilityNodeInfo(view, gVar);
                gVar.i("androidx.drawerlayout.widget.DrawerLayout");
                AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6407a;
                accessibilityNodeInfo.setFocusable(false);
                accessibilityNodeInfo.setFocused(false);
                gVar.g(j0.b.f6393e);
                gVar.g(j0.b.f6394f);
                break;
        }
    }

    @Override // i0.b
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f4344a) {
            case 3:
                int[] iArr = DrawerLayout.B;
                break;
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // i0.b
    public boolean performAccessibilityAction(View view, int i7, Bundle bundle) {
        switch (this.f4344a) {
            case 2:
                if (super.performAccessibilityAction(view, i7, bundle)) {
                    return true;
                }
                ViewPager viewPager = (ViewPager) this.f4345b;
                if (i7 == 4096 || i7 == 8192) {
                    viewPager.getClass();
                }
                return false;
            default:
                return super.performAccessibilityAction(view, i7, bundle);
        }
    }

    public e(DrawerLayout drawerLayout) {
        this.f4344a = 3;
        this.f4345b = drawerLayout;
        new Rect();
    }
}
