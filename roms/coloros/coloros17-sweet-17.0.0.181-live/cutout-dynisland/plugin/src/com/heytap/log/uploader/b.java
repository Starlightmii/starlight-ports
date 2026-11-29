package com.heytap.log.uploader;

import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                HashMap map = (HashMap) this.b;
                Long l = (Long) map.get((File) obj);
                Long l2 = (Long) map.get((File) obj2);
                if (l == null) {
                    l = 0L;
                }
                if (l2 == null) {
                    l2 = 0L;
                }
                return Long.compare(l2.longValue(), l.longValue());
            case 1:
                int iCompare = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare != 0 ? iCompare : fr.j(Float.valueOf(((n) obj2).c()), Float.valueOf(((n) obj).c()));
            case 2:
                int iCompare2 = ((b) this.b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : fr.j(Long.valueOf(((n) obj2).a.b()), Long.valueOf(((n) obj).a.b()));
            case 3:
                int iCompare3 = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : fr.j(Float.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).i), Float.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).i));
            case 4:
                int iCompare4 = ((b) this.b).compare(obj, obj2);
                return iCompare4 != 0 ? iCompare4 : fr.j(Long.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).j), Long.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).j));
            case 5:
                int iCompare5 = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : fr.j(Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).o), Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).o));
            case 6:
                int iCompare6 = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : fr.j(Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).r), Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).r));
            case 7:
                int iCompare7 = ((b) this.b).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : fr.j(Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).o), Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).o));
            case 8:
                int iCompare8 = ((com.oplus.systemui.plugins.seedling.card.strategy.a) this.b).compare(obj, obj2);
                return iCompare8 != 0 ? iCompare8 : fr.j(Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).r), Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).r));
            case 9:
                int iCompare9 = ((b) this.b).compare(obj, obj2);
                return iCompare9 != 0 ? iCompare9 : fr.j(Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).o), Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).o));
            case 10:
                int iCompare10 = ((com.oplus.systemui.plugins.seedling.card.strategy.a) this.b).compare(obj, obj2);
                return iCompare10 != 0 ? iCompare10 : fr.j(Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).r), Float.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).r));
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                int iCompare11 = ((b) this.b).compare(obj, obj2);
                return iCompare11 != 0 ? iCompare11 : fr.j(Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj2).o), Long.valueOf(((com.oplus.systemui.plugins.seedling.card.data.model.a) obj).o));
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                int iCompare12 = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare12 != 0 ? iCompare12 : fr.j(Float.valueOf(((n) obj2).c()), Float.valueOf(((n) obj).c()));
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                int iCompare13 = ((b) this.b).compare(obj, obj2);
                return iCompare13 != 0 ? iCompare13 : fr.j(Long.valueOf(((n) obj2).a.b()), Long.valueOf(((n) obj).a.b()));
            case 14:
                int iCompare14 = ((b) this.b).compare(obj, obj2);
                return iCompare14 != 0 ? iCompare14 : fr.j(Integer.valueOf(((n) obj).g()), Integer.valueOf(((n) obj2).g()));
            case 15:
                int iCompare15 = ((com.oplus.systemui.plugins.seedling.aod.a) this.b).compare(obj, obj2);
                return iCompare15 != 0 ? iCompare15 : fr.j(Boolean.valueOf(com.heytap.log.core.bean.b.z(((n) obj2).a.q())), Boolean.valueOf(com.heytap.log.core.bean.b.z(((n) obj).a.q())));
            case 16:
                int iCompare16 = ((b) this.b).compare(obj, obj2);
                return iCompare16 != 0 ? iCompare16 : fr.j(Float.valueOf(((n) obj2).c()), Float.valueOf(((n) obj).c()));
            case 17:
                int iCompare17 = ((b) this.b).compare(obj, obj2);
                return iCompare17 != 0 ? iCompare17 : fr.j(Long.valueOf(((n) obj2).a.b()), Long.valueOf(((n) obj).a.b()));
            default:
                int iIntValue = ((Number) obj).intValue();
                ArrayList arrayList = (ArrayList) this.b;
                return fr.j(arrayList != null ? (Integer) arrayList.get(iIntValue) : null, arrayList != null ? (Integer) arrayList.get(((Number) obj2).intValue()) : null);
        }
    }
}
