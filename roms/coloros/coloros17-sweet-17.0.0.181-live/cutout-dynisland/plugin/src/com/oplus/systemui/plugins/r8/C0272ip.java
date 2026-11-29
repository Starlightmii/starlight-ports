package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272ip implements Ra, SuspendFunction {
    public final /* synthetic */ com.pantanal.server.content.upkmanage.protocol.a b;

    public C0272ip(com.pantanal.server.content.upkmanage.protocol.a aVar) {
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // com.oplus.systemui.plugins.r8.Ra
    public final Object a(Object obj, Continuation continuation) {
        boolean z;
        List list = (List) obj;
        if (list == null) {
            z = false;
        } else {
            Ze.e("UpkUtils", Intrinsics.stringPlus("isTooManyUpk, upkEntities size: ", Integer.valueOf(list.size())));
            z = true;
            if (list.size() < 60) {
                long jR = AbstractC0324kl.r(new File(com.pantanal.server.content.sdk.a.c.h().getFilesDir() + "/upk"));
                Ze.e("UpkUtils", Intrinsics.stringPlus("isTooManyUpk, dir size: ", Long.valueOf(jR)));
                if (jR < 157286400) {
                    z = false;
                }
            }
        }
        Ze.e("UpkDaoRoomImpl", Intrinsics.stringPlus("database changed, isTooManyUpk: ", Boxing.boxBoolean(z)));
        if (z) {
            com.pantanal.server.content.upkmanage.protocol.a aVar = this.b;
            aVar.getClass();
            UpkEntity upkEntity = null;
            List listN0 = list == null ? null : L6.n0(list, new N0(6));
            if (listN0 != null && !listN0.isEmpty()) {
                upkEntity = (UpkEntity) listN0.get(0);
            }
            if (upkEntity != null) {
                Context contextH = com.pantanal.server.content.sdk.a.c.h();
                String serviceId = upkEntity.getServiceId();
                if (serviceId == null) {
                    Ze.g("UpkDaoRoomImpl", "deleteUpk, serviceId is null, return");
                } else {
                    Ze.e("UpkDaoRoomImpl", Intrinsics.stringPlus("deleteUpk, serviceId: ", serviceId));
                    AbstractC0324kl.I(new File(((Object) contextH.getFilesDir().getPath()) + "/upk/" + fr.w(serviceId)));
                    aVar.a().a(serviceId);
                }
            }
        }
        return Unit.a;
    }
}
