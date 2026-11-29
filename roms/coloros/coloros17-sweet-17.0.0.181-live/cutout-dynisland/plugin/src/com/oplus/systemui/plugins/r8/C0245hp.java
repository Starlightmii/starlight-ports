package com.oplus.systemui.plugins.r8;

import com.pantanal.server.content.upkmanage.database.SeedlingDatabase;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0245hp implements InterfaceC0217gp {
    public final InterfaceC0217gp a = SeedlingDatabase.Companion.d(com.pantanal.server.content.sdk.a.c.h()).upkDao();

    public static void k(UpkEntity upkEntity) {
        C0468pp c0468pp = C0468pp.a;
        CopyOnWriteArraySet copyOnWriteArraySet = C0468pp.c;
        if (copyOnWriteArraySet.size() <= 0 || !L6.a0(copyOnWriteArraySet, upkEntity.getServiceId())) {
            return;
        }
        Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
        Ze.b("UpkMemoryRepository", "insert upkEntity id:" + ((Object) upkEntity.getServiceId()) + " use memory");
        try {
            c0468pp.i(upkEntity);
            C0468pp.k(H6.T(upkEntity));
            Unit unit = Unit.a;
        } catch (Throwable th) {
            kotlin.b.a(th);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final int a(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        try {
            return this.a.a(serviceId);
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "deleteByServiceId error", e);
            C0468pp c0468pp = C0468pp.a;
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            Intrinsics.checkNotNullParameter(e, "e");
            if (C0468pp.l(e)) {
                return c0468pp.a(serviceId);
            }
            return -1;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final UpkEntity b(int i, String str) {
        try {
            return this.a.b(i, str);
        } catch (Exception e) {
            Ze.c("UpkDaoProxy", Intrinsics.stringPlus("query invalid upk error:", e.getMessage()));
            return null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final UpkEntity c(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return this.a.c(packageName);
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "selectByHostPackageName error", e);
            C0468pp c0468pp = C0468pp.a;
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(e, "e");
            if (C0468pp.l(e)) {
                return c0468pp.c(packageName);
            }
            return null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void d(int i, String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        try {
            this.a.d(i, serviceId);
        } catch (Exception e) {
            Ze.c("UpkDaoProxy", Intrinsics.stringPlus("update delete flag error:", e.getMessage()));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final UpkEntity e(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        try {
            return this.a.e(serviceId);
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "selectByServiceId error", e);
            C0468pp c0468pp = C0468pp.a;
            Intrinsics.checkNotNullParameter(serviceId, "serviceId");
            Intrinsics.checkNotNullParameter(e, "e");
            if (!C0468pp.l(e)) {
                return null;
            }
            UpkEntity upkEntityE = c0468pp.e(serviceId);
            if (upkEntityE != null) {
                return upkEntityE;
            }
            C0468pp.c.add(serviceId);
            return upkEntityE;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void f() {
        try {
            Ze.b("UpkDaoProxy", "delete invalid data from db");
            this.a.f();
        } catch (Exception e) {
            Ze.c("UpkDaoProxy", Intrinsics.stringPlus("delete invalid data error", e.getMessage()));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final Qa g() {
        try {
            return this.a.g();
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "selectAll error", e);
            C0468pp c0468pp = C0468pp.a;
            Intrinsics.checkNotNullParameter(e, "e");
            if (!C0468pp.l(e)) {
                return null;
            }
            c0468pp.g();
            return null;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void h(UpkEntity upkEntity) {
        Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
        try {
            UpkEntity upkEntityB = b(upkEntity.getVersionCode(), upkEntity.getServiceId());
            InterfaceC0217gp interfaceC0217gp = this.a;
            if (upkEntityB != null) {
                Ze.e("UpkDaoProxy", Intrinsics.stringPlus("update--- entity:", upkEntity));
                Ze.e("UpkDaoProxy", Intrinsics.stringPlus("update--- db info:", upkEntityB));
                upkEntityB.setNeedDelete(upkEntity.getNeedDelete());
                upkEntityB.setLastLaunchTime(upkEntity.getLastLaunchTime());
                upkEntityB.setFilesDirectoryPath(upkEntity.getFilesDirectoryPath());
                upkEntityB.setHostPackageName(upkEntity.getHostPackageName());
                upkEntityB.setClickJsonString(upkEntity.getClickJsonString());
                upkEntityB.setHostComponentName(upkEntity.getHostComponentName());
                upkEntityB.setUseTemplate(upkEntity.getUseTemplate());
                interfaceC0217gp.h(upkEntityB);
            } else {
                interfaceC0217gp.i(upkEntity);
            }
            C0468pp c0468pp = C0468pp.a;
            CopyOnWriteArraySet copyOnWriteArraySet = C0468pp.c;
            if (copyOnWriteArraySet.size() <= 0 || !L6.a0(copyOnWriteArraySet, upkEntity.getServiceId())) {
                return;
            }
            Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
            c0468pp.h(upkEntity);
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "update error", e);
            C0468pp c0468pp2 = C0468pp.a;
            Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
            Intrinsics.checkNotNullParameter(e, "e");
            if (C0468pp.l(e)) {
                c0468pp2.h(upkEntity);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void i(UpkEntity upkEntity) {
        Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
        try {
            UpkEntity upkEntityB = b(upkEntity.getVersionCode(), upkEntity.getServiceId());
            InterfaceC0217gp interfaceC0217gp = this.a;
            if (upkEntityB != null) {
                Ze.e("UpkDaoProxy", Intrinsics.stringPlus("insert--- update upkEntity:", upkEntity));
                Ze.e("UpkDaoProxy", Intrinsics.stringPlus("insert--- db info:", upkEntityB));
                upkEntityB.setNeedDelete(upkEntity.getNeedDelete());
                upkEntityB.setHostPackageName(upkEntity.getHostPackageName());
                upkEntityB.setClickJsonString(upkEntity.getClickJsonString());
                upkEntityB.setHostComponentName(upkEntity.getHostComponentName());
                upkEntityB.setUseTemplate(upkEntity.getUseTemplate());
                interfaceC0217gp.h(upkEntityB);
            } else {
                Ze.e("UpkDaoProxy", Intrinsics.stringPlus("insert upkEntity:", upkEntity));
                interfaceC0217gp.i(upkEntity);
            }
            k(upkEntity);
        } catch (Exception e) {
            Ze.d("UpkDaoProxy", "insert error", e);
            C0468pp c0468pp = C0468pp.a;
            Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
            Intrinsics.checkNotNullParameter(e, "e");
            if (C0468pp.l(e)) {
                Ze.b("UpkMemoryRepository", "insert upkEntity id:" + ((Object) upkEntity.getServiceId()) + " use memory");
                try {
                    c0468pp.i(upkEntity);
                    C0468pp.k(H6.T(upkEntity));
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    kotlin.b.a(th);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final List j() {
        try {
            return this.a.j();
        } catch (Exception e) {
            Ze.c("UpkDaoProxy", Intrinsics.stringPlus("query invalid upk error:", e.getMessage()));
            return null;
        }
    }
}
