package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.log.common.ILog;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public final class E6 {
    public final pantanal.internal.datachannel.b a(Entrance entrance) {
        pantanal.internal.datachannel.b bVar;
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        pantanal.internal.datachannel.b bVar2 = pantanal.internal.datachannel.b.l;
        if (bVar2 != null) {
            return bVar2;
        }
        synchronized (this) {
            bVar = pantanal.internal.datachannel.b.l;
            if (bVar == null) {
                bVar = new pantanal.internal.datachannel.b(entrance);
                pantanal.internal.datachannel.b.l = bVar;
                ILog.DefaultImpls.i$default(Oh.b, "ClientProxyManager", "getInstance entrance:" + entrance, false, null, false, 0, false, null, 252, null);
            }
        }
        return bVar;
    }
}
