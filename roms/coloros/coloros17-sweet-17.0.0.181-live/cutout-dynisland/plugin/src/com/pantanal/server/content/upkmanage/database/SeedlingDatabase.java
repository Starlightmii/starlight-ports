package com.pantanal.server.content.upkmanage.database;

import com.oplus.systemui.plugins.r8.Eg;
import com.oplus.systemui.plugins.r8.InterfaceC0217gp;
import com.oplus.systemui.plugins.r8.Vj;
import com.oplus.systemui.plugins.r8.Xk;
import com.oplus.systemui.plugins.r8.Yk;

/* JADX INFO: loaded from: classes.dex */
public abstract class SeedlingDatabase extends Vj {
    public static final Yk Companion = new Yk();
    private static final String DB_NAME = "seedling-upk-manager.db";
    private static final Eg MIGRATION_1_to_2;
    private static final Eg MIGRATION_2_to_3;
    private static final Eg MIGRATION_3_to_4;
    private static final String TAG = "SeedlingDatabase";
    private static final int VERSION_1 = 1;
    private static final int VERSION_2 = 2;
    private static final int VERSION_3 = 3;
    private static final int VERSION_4 = 4;
    private static volatile SeedlingDatabase instance;

    static {
        int i = 2;
        MIGRATION_1_to_2 = new Xk(1, i, 0);
        int i2 = 3;
        MIGRATION_2_to_3 = new Xk(i, i2, 1);
        MIGRATION_3_to_4 = new Xk(i2, 4, 2);
    }

    public abstract InterfaceC0217gp upkDao();
}
