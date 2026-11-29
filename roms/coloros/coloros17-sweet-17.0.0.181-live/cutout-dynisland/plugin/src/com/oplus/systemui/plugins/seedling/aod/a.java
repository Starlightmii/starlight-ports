package com.oplus.systemui.plugins.seedling.aod;

import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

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
                return fr.j(Integer.valueOf(((n) obj).g()), Integer.valueOf(((n) obj2).g()));
            case 1:
                return fr.j(Integer.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).h), Integer.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).h));
            case 2:
                return fr.j(Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).m), Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).m));
            case 3:
                return fr.j(Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).m), Integer.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).m));
            case 4:
                Runnable p0 = (Runnable) obj;
                Runnable p1 = (Runnable) obj2;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                if ((p0 instanceof com.oplus.systemui.plugins.seedling.engine.utils.b) && (p1 instanceof com.oplus.systemui.plugins.seedling.engine.utils.b)) {
                    return ((com.oplus.systemui.plugins.seedling.engine.utils.b) p1).a() - ((com.oplus.systemui.plugins.seedling.engine.utils.b) p0).a();
                }
                return 0;
            case 5:
                return fr.j(Integer.valueOf(((n) obj).g()), Integer.valueOf(((n) obj2).g()));
            default:
                return fr.j(Boolean.valueOf(((n) obj2).M()), Boolean.valueOf(((n) obj).M()));
        }
    }
}
