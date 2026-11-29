package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final /* synthetic */ u a;
    public final /* synthetic */ Context b;

    public /* synthetic */ l(u uVar, Context context) {
        this.a = uVar;
        this.b = context;
    }

    public void a(int i, int i2, int i3, int i4) {
        u uVar = this.a;
        if (uVar.e) {
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", AbstractC0517rj.k(com.heytap.log.a.n("handleSwipe:direction:", i3, i2, ", nextIndex=", " curIndex="), i, uVar.m.size(), ",size="), null, 8);
        }
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i2);
        if (Intrinsics.areEqual(uVar.n, aVar.a)) {
            return;
        }
        uVar.G(aVar.a, aVar.v, false, false);
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = uVar.g;
        uVar.f = fVar;
        uVar.g = com.oplus.systemui.plugins.seedling.capsule.ui.model.f.a(fVar, uVar.n, null, 5);
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_SLIDE", u.m(uVar, Boolean.FALSE, false, false, uVar.f, uVar.g, 155), null));
        uVar.J(i4 == 1 ? 10 : 9, uVar.n, null);
    }

    public void b(int i, int i2, int i3, int i4) {
        u uVar = this.a;
        if (uVar.e) {
            ContentState contentState = uVar.g.c;
            StringBuilder sbN = com.heytap.log.a.n("hideToShow: direction:", i3, i2, ", nextIndex=", " curIndex=");
            sbN.append(i);
            sbN.append(",from:");
            sbN.append(contentState);
            sbN.append(" to show");
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", sbN.toString(), null, 8);
        }
        int i5 = 0;
        if (i2 < 0 || i2 >= uVar.m.size()) {
            uVar.G(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) L6.b0(uVar.m)).a, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) L6.b0(uVar.m)).v, false, true);
            uVar.A(0);
            com.oplus.systemui.plugins.common.util.o.B("Capsule", "BaseCapsuleContainerViewModel", "index outofbounds: nextIndex=" + i2 + ",contentState:" + uVar.g.c, 8);
            return;
        }
        com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i2);
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = uVar.g;
        uVar.f = fVar;
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarA = com.oplus.systemui.plugins.seedling.capsule.ui.model.f.a(fVar, aVar.a, ContentState.b, 1);
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_SLIDE", u.m(uVar, Boolean.FALSE, false, false, uVar.f, fVarA, 155), new h(uVar, aVar, fVarA)));
        com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
        ArrayList arrayList = uVar.m;
        ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
        int size = arrayList.size();
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            arrayList2.add(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj).v);
        }
        kVarR.g(this.b, aVar.a, arrayList2, uVar.l, i4 == 1 ? 16 : 15, com.heytap.log.core.bean.b.c(aVar.a, aVar.C, Integer.valueOf(aVar.z)), com.oplus.systemui.plugins.seedling.notification.c.g.w(this.b).b());
    }

    public void c(int i, int i2, int i3, int i4) {
        u uVar = this.a;
        Object obj = null;
        if (uVar.e) {
            ContentState contentState = uVar.g.c;
            StringBuilder sbN = com.heytap.log.a.n("showToHide: direction:", i3, i2, ", nextIndex=", " curIndex=");
            sbN.append(i);
            sbN.append(",from ");
            sbN.append(contentState);
            sbN.append(" to hide");
            com.oplus.systemui.plugins.common.util.o.d("Capsule", "BaseCapsuleContainerViewModel", sbN.toString(), null, 8);
        }
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVarA = com.oplus.systemui.plugins.seedling.capsule.ui.model.f.a(uVar.g, uVar.v, ContentState.d, 1);
        com.oplus.systemui.plugins.seedling.capsule.ui.model.f fVar = uVar.g;
        uVar.f = fVar;
        com.heytap.log.strategy.f.P(new com.oplus.systemui.plugins.seedling.statemachine.event.c("EVENT_CAPSULE_SLIDE", u.m(uVar, Boolean.FALSE, false, false, fVar, fVarA, 155), new k(uVar, fVarA, 0)));
        int i5 = 0;
        if (i < uVar.m.size()) {
            com.oplus.systemui.plugins.common.track.k kVarR = com.oplus.systemui.plugins.common.track.k.g.r();
            String str = ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i)).a;
            ArrayList arrayList = uVar.m;
            ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                arrayList2.add(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2).v);
            }
            kVarR.g(this.b, str, arrayList2, uVar.l, i4 == 1 ? 14 : 13, com.heytap.log.core.bean.b.c(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i)).a, ((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i)).C, Integer.valueOf(((com.oplus.systemui.plugins.seedling.capsule.data.model.a) uVar.m.get(i)).z)), com.oplus.systemui.plugins.seedling.notification.c.g.w(this.b).b());
        }
        ArrayList arrayList3 = uVar.m;
        int size2 = arrayList3.size();
        while (i5 < size2) {
            Object obj3 = arrayList3.get(i5);
            i5++;
            com.oplus.systemui.plugins.seedling.capsule.data.model.a data = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj3;
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.h != 0) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.E) {
                }
            }
            obj = obj3;
            break;
        }
        if (((com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj) != null) {
            uVar.s.L("call", 1000L, 1, new C0810c(uVar, 3));
            uVar.s.s(-1L, "call");
        }
    }
}
