package com.oplus.systemui.plugins.seedling.data.schedule;

import com.oplus.systemui.plugins.seedling.engine.taskengine.m;
import com.oplus.systemui.plugins.seedling.engine.taskengine.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ViewBuildTaskScheduler$createTask$2$runImpl$1 extends FunctionReferenceImpl implements Function1<Runnable, Boolean> {
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Runnable runnable) {
        boolean z;
        Runnable block = runnable;
        Intrinsics.checkNotNullParameter(block, "p0");
        o oVar = (o) this.receiver;
        oVar.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        if (oVar.l()) {
            com.heytap.log.core.bean.b.l("PriorityParallelTask", new com.oplus.systemui.livealert.classic.origin.a(20, oVar));
            z = false;
        } else {
            com.heytap.log.collect.auto.d dVar = oVar.t;
            if (dVar != null) {
                dVar.g(new m(block, oVar));
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
