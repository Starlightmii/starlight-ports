package com.oplus.systemui.plugins.seedling.card.strategy;

import com.oplus.systemui.plugins.r8.fr;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return fr.j(Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).m), Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).m));
            default:
                return fr.j(Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).n), Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).n));
        }
    }
}
