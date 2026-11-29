package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.card.ui.model.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.seedling.card.ui.view.touch.a {
    public final /* synthetic */ CardContainer b;

    public /* synthetic */ c(CardContainer cardContainer) {
        this.b = cardContainer;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    public void a(com.oplus.systemui.plugins.seedling.card.ui.model.k uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        CardContainer cardContainer = this.b;
        ?? r0 = cardContainer.c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : r0) {
            o oVar = (o) obj;
            ?? r4 = uiState.a;
            if (r4 == 0 || !r4.isEmpty()) {
                Iterator it = r4.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((o) it.next()).a, oVar.a)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(((o) obj2).b);
        }
        ?? r1 = uiState.a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : r1) {
            o oVar2 = (o) obj3;
            ?? r5 = cardContainer.c;
            if (r5 == 0 || !r5.isEmpty()) {
                Iterator it2 = r5.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((o) it2.next()).a, oVar2.a)) {
                        arrayList3.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList4 = new ArrayList(I6.W(arrayList3));
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            arrayList4.add(((o) obj4).b);
        }
        if (!arrayList2.isEmpty() && !arrayList4.isEmpty()) {
            com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
            Context context = cardContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            kVarR.f(context, "", "", arrayList2, arrayList4);
        }
        ?? r2 = uiState.a;
        com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "CardContainer", AbstractC0517rj.h(r2.size(), "onUiStateChanged:"), null, 8);
        ?? r3 = cardContainer.c;
        ArrayList arrayList5 = new ArrayList(I6.W(r2));
        Iterator it3 = r2.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((o) it3.next()).a);
        }
        Set setU0 = L6.u0(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : r3) {
            if (!setU0.contains(((o) obj5).a)) {
                arrayList6.add(obj5);
            }
        }
        int size3 = arrayList6.size();
        while (i < size3) {
            Object obj6 = arrayList6.get(i);
            i++;
            cardContainer.e.remove(((o) obj6).c);
        }
        cardContainer.c = r2;
        cardContainer.d = uiState;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CardContainer cardContainer = this.b;
        if (cardContainer.k) {
            cardContainer.setOverScrollEnable(false);
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.h hVar = cardContainer.b;
            if (hVar != null) {
                hVar.f(com.oplus.systemui.plugins.seedling.card.ui.model.g.g);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void g(View view, MotionEvent mv) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void h(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void i(View view, MotionEvent mv) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mv, "mv");
        CardContainer cardContainer = this.b;
        CardView lastCardView = cardContainer.getLastCardView();
        boolean z = false;
        if (lastCardView != null) {
            if (cardContainer.getBottomMargin() + lastCardView.getBottom() <= cardContainer.getMeasuredHeight()) {
                z = true;
            }
        }
        cardContainer.k = z;
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void j(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CardContainer cardContainer = this.b;
        if (cardContainer.k) {
            cardContainer.stopScroll();
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void s(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void t(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public void w(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.systemui.plugins.seedling.card.ui.view.touch.a
    public boolean z() {
        return true;
    }
}
