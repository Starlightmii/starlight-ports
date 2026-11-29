package com.oplus.systemui.livealert.classic.origin;

import android.os.Bundle;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.systemui.plugins.seedling.data.interactor.r;
import com.oplus.systemui.plugins.shared.data.media.model.t;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pantanal.annotaions.EntranceTypeKt;
import pantanal.decision.ServiceInfo;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Function1 {
    public final /* synthetic */ int b;

    public /* synthetic */ m(int i) {
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.b) {
            case 0:
                com.oplus.systemui.plugins.shared.data.model.h it = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it, false, false, false, null, 0.0f, false, false, true, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -129);
            case 1:
                com.oplus.systemui.plugins.shared.data.model.h it2 = (com.oplus.systemui.plugins.shared.data.model.h) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return com.oplus.systemui.plugins.shared.data.model.h.a(it2, false, false, false, null, 0.0f, false, false, true, false, false, false, 0, false, false, 0, 0, false, false, false, false, 0, false, 0, false, false, null, 0, false, 0, 0, false, -129);
            case 2:
                ServiceInfo it3 = (ServiceInfo) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return it3.getServiceId() + "/" + it3.getTimeStamp();
            case 3:
                String it4 = (String) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                return Integer.valueOf(Integer.parseInt(it4));
            case 4:
                String it5 = (String) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return Float.valueOf(Float.parseFloat(it5));
            case 5:
                String it6 = (String) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                return Integer.valueOf(Integer.parseInt(it6));
            case 6:
                String it7 = (String) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                return Integer.valueOf(Integer.parseInt(it7));
            case 7:
                Bundle it8 = (Bundle) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                com.oplus.systemui.plugins.common.util.o.d("CapsuleCard", "SeedlingViewWrapper", "notifyCanStartPreAnimation", null, 8);
                it8.putBoolean("notifyCanStartPreAnimation", true);
                return Unit.a;
            case 8:
                Intrinsics.checkNotNullParameter((String) obj, "it");
                return Boolean.FALSE;
            case 9:
                return Boolean.valueOf(obj == null);
            case 10:
                com.oplus.systemui.plugins.seedling.capsule.data.model.a it9 = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                return it9.v;
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                View it10 = (View) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                return Boolean.valueOf(it10.getBackground() != null);
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                com.oplus.systemui.plugins.seedling.card.data.model.a it11 = (com.oplus.systemui.plugins.seedling.card.data.model.a) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                r rVar = it11.u;
                r rVar2 = r.f;
                return Boolean.valueOf(Intrinsics.areEqual(rVar.a(rVar2), rVar2));
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                Integer num = (Integer) obj;
                num.intValue();
                return Boolean.valueOf(com.oplus.systemui.plugins.seedling.data.config.a.g.contains(num));
            case 14:
                Integer num2 = (Integer) obj;
                num2.intValue();
                return Boolean.valueOf(com.oplus.systemui.plugins.seedling.data.config.a.h.contains(num2));
            case 15:
                Map.Entry it12 = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(it12, "it");
                com.oplus.systemui.plugins.seedling.notification.surface.e eVar = (com.oplus.systemui.plugins.seedling.notification.surface.e) it12.getValue();
                if (eVar.c().isEmpty() && eVar.d().g == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 16:
                com.oplus.systemui.plugins.seedling.util.h hVar = com.oplus.systemui.plugins.seedling.util.h.a;
                com.oplus.systemui.plugins.common.util.o.d("Base", "OplusScreenshotHelper", "[setThreadUxFlag] enable false", null, 8);
                return Unit.a;
            case 17:
                String it13 = (String) obj;
                Intrinsics.checkNotNullParameter(it13, "it");
                return it13 + it13;
            case 18:
                return String.valueOf(((Float) obj).floatValue());
            case 19:
                return String.valueOf(((Float) obj).floatValue());
            case EntranceTypeKt.ENTRANCE_HOST_ID_STATUS_BAR /* 20 */:
                return String.valueOf(((Float) obj).floatValue());
            case 21:
                return String.valueOf(((Float) obj).floatValue());
            case 22:
                C0858n it14 = (C0858n) obj;
                Intrinsics.checkNotNullParameter(it14, "it");
                return it14.h;
            case 23:
                t tVar = (t) obj;
                if (tVar != null) {
                    return Integer.valueOf(tVar.hashCode());
                }
                return null;
            case 24:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                if (oVar != null) {
                    return Integer.valueOf(oVar.hashCode());
                }
                return null;
            case VibrateUtils.MIN_VIBRATOR_TIME /* 25 */:
                t tVar2 = (t) obj;
                if (tVar2 != null) {
                    return Integer.valueOf(tVar2.hashCode());
                }
                return null;
            case 26:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar2 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                if (oVar2 != null) {
                    return Integer.valueOf(oVar2.hashCode());
                }
                return null;
            case 27:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar3 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                if (oVar3 != null) {
                    return Integer.valueOf(oVar3.hashCode());
                }
                return null;
            case 28:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar4 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                if (oVar4 != null) {
                    return Integer.valueOf(oVar4.hashCode());
                }
                return null;
            default:
                com.oplus.systemui.plugins.shared.data.media.model.o oVar5 = (com.oplus.systemui.plugins.shared.data.media.model.o) obj;
                if (oVar5 != null) {
                    return Integer.valueOf(oVar5.hashCode());
                }
                return null;
        }
    }
}
