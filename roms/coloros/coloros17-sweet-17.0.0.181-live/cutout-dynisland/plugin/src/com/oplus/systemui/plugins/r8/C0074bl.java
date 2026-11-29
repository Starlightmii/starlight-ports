package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.manager.ISeedlingManager;
import com.oplus.seedling.sdk.seedling.SeedlingIntent;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.CardViewInfoKt;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0074bl implements InterfaceC0046al {
    public final /* synthetic */ pantanal.app.seedling.d a;
    public final /* synthetic */ Context b;

    public C0074bl(pantanal.app.seedling.d dVar, Context context) {
        this.a = dVar;
        this.b = context;
    }

    public final void a(ISeedlingManager seedlingManagerFromCallback) {
        SeedlingIntent seedlingIntent;
        Intrinsics.checkNotNullParameter(seedlingManagerFromCallback, "seedlingManagerFromCallback");
        Rh rh = pantanal.app.seedling.a.a;
        pantanal.app.seedling.d dVar = this.a;
        ISeedlingManager iSeedlingManagerA = pantanal.app.seedling.a.a(dVar.a.getEntrance());
        Oh oh = Oh.b;
        String str = dVar.g;
        StringBuilder sb = new StringBuilder();
        String str2 = dVar.e;
        com.heytap.log.a.z(sb, str2, ",InitSuccessCallback onSuccess,execute pending task,begin to startSeedling,cardName = ", str, ",iSeedlingManager = ");
        sb.append(seedlingManagerFromCallback);
        sb.append("targetSeedlingManager = ");
        sb.append(iSeedlingManagerA);
        ILog.DefaultImpls.i$default(oh, "SeedCardEngine", sb.toString(), true, null, false, 0, false, null, 248, null);
        SeedlingIntent seedlingIntentB = dVar.b();
        CardViewInfoKt.getLoadEvent(dVar.a).a(VibrateUtils.STRENGTH_OFFSET, 50, false);
        if (Intrinsics.areEqual(iSeedlingManagerA, seedlingManagerFromCallback)) {
            seedlingIntent = seedlingIntentB;
        } else {
            seedlingIntent = seedlingIntentB;
            ILog.DefaultImpls.w$default(oh, "SeedCardEngine", com.heytap.log.a.f(str2, ",InitSuccessCallback onSuccess,execute pending task,begin to startSeedling,seedlingManger not match"), false, null, false, 0, false, null, 252, null);
        }
        AbstractC0212gk.a("panta:sdk:SeedlingEngine.startSeedling");
        if (dVar.d()) {
            pantanal.app.seedling.c cVar = dVar.t;
            Context context = this.b;
            if (iSeedlingManagerA != null) {
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(str2, ",InitSuccessCallback onSuccess,execute pending task,use seedlingManager from map to startSeedling"), false, null, false, 0, false, null, 252, null);
                iSeedlingManagerA.startSeedling(context, seedlingIntent, cVar);
            } else {
                ILog.DefaultImpls.i$default(oh, "SeedCardEngine", com.heytap.log.a.f(str2, ",InitSuccessCallback onSuccess,execute pending task,use seedlingManager from callback to startSeedling"), false, null, false, 0, false, null, 252, null);
                seedlingManagerFromCallback.startSeedling(context, seedlingIntent, cVar);
            }
        }
        AbstractC0212gk.b();
    }
}
