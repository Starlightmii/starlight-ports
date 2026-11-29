package com.oplus.systemui.livealert.seedling.origin;

import android.view.View;
import android.view.ViewParent;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import pantanal.app.Card;
import pantanal.app.CardLaunchInterceptor;
import pantanal.app.SeedlingCard;
import pantanal.app.bean.CardCategory;

/* JADX INFO: loaded from: classes.dex */
public final class s implements com.oplus.systemui.plugins.livealert.lib.j, CardLaunchInterceptor {
    public final /* synthetic */ v b;

    public /* synthetic */ s(v vVar) {
        this.b = vVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void k(ViewSize oldSize, ViewSize newSize) {
        Intrinsics.checkNotNullParameter(oldSize, "oldSize");
        Intrinsics.checkNotNullParameter(newSize, "newSize");
        Card card = this.b.E;
        SeedlingCard seedlingCard = card instanceof SeedlingCard ? (SeedlingCard) card : null;
        if (seedlingCard != null) {
            seedlingCard.notifySizeChange(com.heytap.log.core.bean.b.P(oldSize), com.heytap.log.core.bean.b.P(newSize));
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onHide() {
        v vVar = this.b;
        vVar.s = false;
        if (vVar.H == 3) {
            vVar.w();
            return;
        }
        Card card = vVar.E;
        if (card != null) {
            card.onHide();
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.j
    public void onShow() {
        v vVar = this.b;
        vVar.s = true;
        Card card = vVar.E;
        if (card != null) {
            card.onShow();
        }
    }

    @Override // pantanal.app.CardLaunchInterceptor
    public boolean onStartActivity(View view, CardCategory cardCategory, String str, List intentList, Card card) throws JSONException {
        F f;
        View viewF;
        com.oplus.systemui.plugins.livealert.lib.i iVar;
        Intrinsics.checkNotNullParameter(cardCategory, "cardCategory");
        Intrinsics.checkNotNullParameter(intentList, "intentList");
        Object obj = null;
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingDataModel", "onStartActivity " + view + ", parent: " + (view != null ? view.getParent() : null) + ", card: " + card);
        v vVar = this.b;
        int i = vVar.a;
        ArrayList arrayList = vVar.K;
        if (i != 16) {
            if (view != null) {
                int size = arrayList.size();
                int i2 = 0;
                loop1: while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    View viewF2 = ((F) obj2).f(true);
                    if (viewF2 != null) {
                        if (!Intrinsics.areEqual(viewF2, view)) {
                            ViewParent parent = view.getParent();
                            while (true) {
                                if (parent != null) {
                                    if (!Intrinsics.areEqual(parent instanceof View ? (View) parent : null, viewF2)) {
                                        parent = parent.getParent();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        obj = obj2;
                        break loop1;
                    }
                }
                f = (F) obj;
            }
            return false;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ViewSize viewSize = ((F) obj3).c;
            if (viewSize == ViewSize.e || viewSize == ViewSize.d) {
                obj = obj3;
                break;
            }
        }
        f = (F) obj;
        if (f != null && (viewF = f.f(true)) != null && (iVar = f.d) != null) {
            return iVar.f(vVar, viewF, intentList, vVar.F(), null, null);
        }
        return false;
    }
}
