package com.oplus.systemui.plugins.shared.template.section.media;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Ra;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class d1 implements Ra {
    public final /* synthetic */ int b;
    public final /* synthetic */ e1 c;

    public /* synthetic */ d1(e1 e1Var, int i) {
        this.b = i;
        this.c = e1Var;
    }

    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        int currentItem;
        switch (this.b) {
            case 0:
                List list = (List) obj;
                e1 e1Var = this.c;
                e1Var.r.setDotsCount(list.size());
                e1Var.t.b(list, new com.oplus.systemui.plugins.seedling.notification.surface.viewholder.e(e1Var, ((com.oplus.systemui.plugins.shared.data.model.h) e1Var.l.b.getValue()).u));
                e1Var.s.a();
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerMultiCardPage", AbstractC0517rj.h(list.size(), "Cards updated, count: "), null, 8);
                break;
            case 1:
                this.c.r.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 2:
                this.c.s.setUserInputEnabled(((Boolean) obj).booleanValue());
                break;
            case 3:
                ((Boolean) obj).getClass();
                e1 e1Var2 = this.c;
                if (((Boolean) ((kotlinx.coroutines.flow.p) e1Var2.l.e.b).getValue()).booleanValue()) {
                    boolean z = e1Var2.u;
                    ViewPager2 viewPager2 = e1Var2.s;
                    if (!z || e1Var2.t.getItemCount() <= 0) {
                        currentItem = viewPager2.getCurrentItem();
                    } else {
                        e1.r(e1Var2, 0);
                        viewPager2.a();
                        Bundle bundle = new Bundle();
                        bundle.putInt("index", 0);
                        com.oplus.systemui.plugins.shared.template.animator.page.d dVar = e1Var2.v;
                        if (dVar != null) {
                            dVar.onStatusChanged("onMediaIndexChanged", bundle);
                        }
                        currentItem = 0;
                    }
                    e1Var2.u = false;
                    e1.q(e1Var2, currentItem);
                    if (currentItem >= 0) {
                        COUIPageIndicator cOUIPageIndicator = e1Var2.r;
                        if (currentItem < cOUIPageIndicator.getDotsCount()) {
                            cOUIPageIndicator.setCurrentPosition(currentItem);
                        }
                    }
                }
                break;
            default:
                ((Boolean) obj).booleanValue();
                e1 e1Var3 = this.c;
                int currentItem2 = e1Var3.s.getCurrentItem();
                e1.q(e1Var3, currentItem2);
                if (currentItem2 >= 0) {
                    COUIPageIndicator cOUIPageIndicator2 = e1Var3.r;
                    if (currentItem2 < cOUIPageIndicator2.getDotsCount()) {
                        cOUIPageIndicator2.setCurrentPosition(currentItem2);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
