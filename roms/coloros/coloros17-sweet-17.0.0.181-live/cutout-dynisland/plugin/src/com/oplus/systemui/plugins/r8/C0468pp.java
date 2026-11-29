package com.oplus.systemui.plugins.r8;

import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteException;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0468pp implements InterfaceC0217gp {
    public static final C0468pp a = new C0468pp();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final CopyOnWriteArraySet c = new CopyOnWriteArraySet();

    public static void k(ArrayList arrayList) {
        Ze.b("UpkMemoryRepository", Intrinsics.stringPlus("isTooManyUpk, upkEntities size: ", Integer.valueOf(arrayList.size())));
        boolean z = arrayList.size() >= 30;
        Ze.e("UpkMemoryRepository", Intrinsics.stringPlus("database changed, isTooManyUpk: ", Boolean.valueOf(z)));
        if (z) {
            List listN0 = L6.n0(arrayList, new N0(7));
            UpkEntity upkEntity = (listN0 == null || listN0.isEmpty()) ? null : (UpkEntity) listN0.get(0);
            if (upkEntity != null) {
                C0468pp c0468pp = a;
                String serviceId = upkEntity.getServiceId();
                if (serviceId == null) {
                    serviceId = "";
                }
                c0468pp.a(serviceId);
            }
            Ze.e("UpkMemoryRepository", "upks cache size: " + b.size() + ' ');
        }
    }

    public static boolean l(Exception exc) {
        return (exc instanceof SQLiteCantOpenDatabaseException) || (exc instanceof IllegalStateException) || (exc instanceof SQLiteException);
    }

    public static long m(String str) {
        Object objA;
        try {
            objA = Long.valueOf(Long.parseLong(str));
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        if (objA instanceof Result.Failure) {
            objA = 0L;
        }
        return ((Number) objA).longValue();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized int a(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.b("UpkMemoryRepository", Intrinsics.stringPlus("deleteByServiceId use memory:", serviceId));
        ConcurrentHashMap concurrentHashMap = b;
        if (!concurrentHashMap.containsKey(serviceId)) {
            return 0;
        }
        concurrentHashMap.remove(serviceId);
        return 1;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final UpkEntity b(int i, String str) {
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized UpkEntity c(String packageName) {
        Object next;
        try {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Collection collectionValues = b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "upks.values");
            Iterator it = collectionValues.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((UpkEntity) next).getHostPackageName(), packageName));
        } catch (Throwable th) {
            throw th;
        }
        return (UpkEntity) next;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void d(int i, String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized UpkEntity e(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Ze.b("UpkMemoryRepository", Intrinsics.stringPlus("selectByServiceId use memory:", serviceId));
        return (UpkEntity) b.get(serviceId);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final void f() {
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized Qa g() {
        Ze.b("UpkMemoryRepository", "selectAll use memory");
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized void h(UpkEntity upkEntity) {
        Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
        String serviceId = upkEntity.getServiceId();
        if (serviceId != null) {
            upkEntity.setId(m(serviceId));
            Ze.b("UpkMemoryRepository", Intrinsics.stringPlus("update use memory : ", upkEntity.getServiceId()));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final synchronized void i(UpkEntity upkEntity) {
        Intrinsics.checkNotNullParameter(upkEntity, "upkEntity");
        String serviceId = upkEntity.getServiceId();
        if (serviceId != null) {
            upkEntity.setId(m(serviceId));
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public final List j() {
        return EmptyList.b;
    }
}
