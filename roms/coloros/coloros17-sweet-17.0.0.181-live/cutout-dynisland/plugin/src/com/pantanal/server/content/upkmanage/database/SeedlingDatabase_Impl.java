package com.pantanal.server.content.upkmanage.database;

import com.oplus.systemui.plugins.r8.C0388n1;
import com.oplus.systemui.plugins.r8.C0395n8;
import com.oplus.systemui.plugins.r8.C0555t1;
import com.oplus.systemui.plugins.r8.C0593ub;
import com.oplus.systemui.plugins.r8.Eg;
import com.oplus.systemui.plugins.r8.InterfaceC0048an;
import com.oplus.systemui.plugins.r8.InterfaceC0076bn;
import com.oplus.systemui.plugins.r8.InterfaceC0217gp;
import com.oplus.systemui.plugins.r8.Uc;
import com.oplus.systemui.plugins.r8.Wg;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class SeedlingDatabase_Impl extends SeedlingDatabase {
    public volatile C0388n1 a;

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final void clearAllTables() {
        super.assertNotMainThread();
        InterfaceC0048an interfaceC0048anX = super.getOpenHelper().x();
        try {
            super.beginTransaction();
            interfaceC0048anX.g("DELETE FROM `UpkEntity`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            interfaceC0048anX.z("PRAGMA wal_checkpoint(FULL)").close();
            if (!interfaceC0048anX.o()) {
                interfaceC0048anX.g("VACUUM");
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final Uc createInvalidationTracker() {
        return new Uc(this, new HashMap(0), new HashMap(0), UpkEntity.TABLE_NAME);
    }

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final InterfaceC0076bn createOpenHelper(C0395n8 c0395n8) {
        Wg wg = new Wg(14, this);
        C0555t1 c0555t1 = new C0555t1();
        c0555t1.b = 4;
        c0555t1.c = c0395n8;
        c0555t1.d = wg;
        return new C0593ub(c0395n8.a, "seedling-upk-manager.db", c0555t1);
    }

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final List getAutoMigrations(Map map) {
        return Arrays.asList(new Eg[0]);
    }

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // com.oplus.systemui.plugins.r8.Vj
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC0217gp.class, Collections.EMPTY_LIST);
        return map;
    }

    @Override // com.pantanal.server.content.upkmanage.database.SeedlingDatabase
    public final InterfaceC0217gp upkDao() {
        C0388n1 c0388n1;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new C0388n1(this);
                }
                c0388n1 = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0388n1;
    }
}
