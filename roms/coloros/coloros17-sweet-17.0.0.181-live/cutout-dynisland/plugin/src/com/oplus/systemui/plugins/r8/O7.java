package com.oplus.systemui.plugins.r8;

import android.database.ContentObserver;
import com.oplus.pantanal.log.common.ILog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O7 extends ContentObserver {
    public final /* synthetic */ pantanal.content.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O7(pantanal.content.c cVar) {
        super(null);
        this.a = cVar;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.oplus.systemui.plugins.r8.ge, java.lang.Object] */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Oh oh = Oh.b;
        pantanal.content.c cVar = this.a;
        ILog.DefaultImpls.i$default(oh, "ContentManager", AbstractC0517rj.h(((ConcurrentHashMap) cVar.e.getValue()).size(), "receive card convert change cardConvertObserverMap.size:"), false, null, false, 0, false, null, 252, null);
        for (Map.Entry entry : ((ConcurrentHashMap) cVar.e.getValue()).entrySet()) {
            ((Number) entry.getKey()).intValue();
        }
    }
}
