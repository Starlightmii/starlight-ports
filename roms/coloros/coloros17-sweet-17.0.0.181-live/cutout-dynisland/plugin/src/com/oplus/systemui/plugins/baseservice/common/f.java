package com.oplus.systemui.plugins.baseservice.common;

import com.oplus.app.OplusTaskInfoChangeListener;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.data.interactor.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends OplusTaskInfoChangeListener {
    public final /* synthetic */ g a;

    public f(g gVar) {
        this.a = gVar;
    }

    public final void onVisibleTasksInfoChange(List visibleTasks) {
        Intrinsics.checkNotNullParameter(visibleTasks, "tasks");
        o.d("Base", "TaskVisibleManagerImpl", "onVisibleTasksInfoChange " + this + " size=" + visibleTasks.size() + " tasks = " + visibleTasks, null, 8);
        Iterator it = this.a.a.iterator();
        while (it.hasNext()) {
            ((l) it.next()).getClass();
            Intrinsics.checkNotNullParameter(visibleTasks, "tasks");
            com.oplus.systemui.plugins.seedling.state.c cVarZ = com.oplus.systemui.plugins.seedling.state.c.g.z();
            Intrinsics.checkNotNullParameter(visibleTasks, "visibleTasks");
            n.a(new com.oplus.systemui.plugins.seedling.state.b(cVarZ, visibleTasks, 0));
        }
    }
}
