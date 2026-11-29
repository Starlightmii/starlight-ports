package com.oplus.systemui.plugins.r8;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Gh extends AbstractC0329kq {
    public final C0301jq a;
    public InterfaceC0385mq b;

    public Gh(C0301jq c0301jq) {
        this.a = c0301jq;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void a(int i) {
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void b(float f, int i, int i2) {
        if (this.b == null) {
            return;
        }
        float f2 = -f;
        int i3 = 0;
        while (true) {
            C0301jq c0301jq = this.a;
            if (i3 >= c0301jq.getChildCount()) {
                return;
            }
            View childAt = c0301jq.getChildAt(i3);
            if (childAt == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException("LayoutManager returned a null child at pos " + i3 + "/" + c0301jq.getChildCount() + " while transforming pages");
            }
            float position = (c0301jq.getPosition(childAt) - i) + f2;
            Gb gb = (Gb) this.b;
            gb.getClass();
            ViewParent parent = childAt.getParent();
            ViewParent parent2 = parent.getParent();
            if (!(parent instanceof RecyclerView) || !(parent2 instanceof ViewPager2)) {
                throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
            }
            ViewPager2 viewPager2 = (ViewPager2) parent2;
            float f3 = gb.b * position;
            if (viewPager2.getOrientation() == 0) {
                if (viewPager2.h.getLayoutDirection() == 1) {
                    f3 = -f3;
                }
                childAt.setTranslationX(f3);
            } else {
                childAt.setTranslationY(f3);
            }
            i3++;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0329kq
    public final void c(int i) {
    }
}
