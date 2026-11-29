package com.pantanal.server.content.upkmanage.protocol;

import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0510rc;
import com.oplus.systemui.plugins.r8.C0161ep;
import com.oplus.systemui.plugins.r8.C0245hp;
import com.oplus.systemui.plugins.r8.C0369ma;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Wk;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final C0161ep d = new C0161ep();
    public static volatile a e;
    public final InterfaceC0206ge a = kotlin.a.b(new Function0<C0245hp>() { // from class: com.pantanal.server.content.upkmanage.protocol.UpkDaoRoomImpl$upkDao$2
        @Override // kotlin.jvm.functions.Function0
        public final C0245hp invoke() {
            Wk wk = SeedlingDBManager.Companion;
            wk.getClass();
            SeedlingDBManager seedlingDBManager = SeedlingDBManager.instance;
            if (seedlingDBManager == null) {
                synchronized (wk) {
                    seedlingDBManager = SeedlingDBManager.instance;
                    if (seedlingDBManager == null) {
                        SeedlingDatabase seedlingDatabaseD = SeedlingDatabase.Companion.d(com.pantanal.server.content.sdk.a.c.h());
                        SeedlingDBManager.upkDao = new C0245hp();
                        SeedlingDBManager.seedlingDatabase = seedlingDatabaseD;
                        seedlingDBManager = new SeedlingDBManager();
                        SeedlingDBManager.instance = seedlingDBManager;
                    }
                }
            }
            return seedlingDBManager.getUpkDao();
        }
    });
    public final C0369ma b = AbstractC0510rc.u("#entrance_database");
    public Cm c;

    public final C0245hp a() {
        return (C0245hp) this.a.getValue();
    }

    public final void b() {
        this.c = kotlinx.coroutines.a.d(AbstractC0200g8.a(this.b), null, new UpkDaoRoomImpl$watchDatabase$1(this, null), 3);
    }
}
