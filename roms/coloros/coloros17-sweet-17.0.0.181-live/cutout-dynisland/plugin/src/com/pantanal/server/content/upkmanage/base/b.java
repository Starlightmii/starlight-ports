package com.pantanal.server.content.upkmanage.base;

import android.content.Context;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.C0161ep;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.So;
import com.oplus.systemui.plugins.r8.Ze;
import com.oplus.systemui.plugins.r8.fr;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import com.pantanal.server.content.utils.UTraceCode;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final C0161ep b = new C0161ep();
    public static volatile b c;
    public final InterfaceC0206ge a = kotlin.a.b(new Function0<com.pantanal.server.content.upkmanage.protocol.a>() { // from class: com.pantanal.server.content.upkmanage.base.UpkRepository$upkDao$2
        @Override // kotlin.jvm.functions.Function0
        public final com.pantanal.server.content.upkmanage.protocol.a invoke() {
            return com.pantanal.server.content.upkmanage.protocol.a.d.a();
        }
    });

    public final void a(Context context, UpkEntity upkEntity) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(context, "context");
        String serviceId = upkEntity == null ? null : upkEntity.getServiceId();
        Ze.e("UpkRepository", Intrinsics.stringPlus("checkUpkValid, serviceId: ", serviceId));
        if (serviceId == null) {
            Ze.e("UpkRepository", "checkUpkValid, serviceId is null, return");
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(((Object) context.getFilesDir().getPath()) + "/upk/" + fr.w(serviceId));
        boolean z = false;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            z = true;
        }
        if (!(upkEntity == null && z) && (upkEntity == null || z)) {
            return;
        }
        Ze.e("UpkRepository", "upk is invalid, delete");
        Intrinsics.checkNotNullParameter(context, "context");
        So.e(null, UTraceCode.KEY_TRACE_NODE_INFO_6_012.a(), "tranceNode_A_6000");
        Ze.e("UpkRepository", Intrinsics.stringPlus("deleteUpk, serviceId: ", serviceId));
        AbstractC0324kl.I(new File(((Object) context.getFilesDir().getPath()) + "/upk/" + fr.w(serviceId)));
        com.pantanal.server.content.upkmanage.protocol.a aVar = (com.pantanal.server.content.upkmanage.protocol.a) this.a.getValue();
        aVar.getClass();
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        aVar.a().a(serviceId);
    }
}
