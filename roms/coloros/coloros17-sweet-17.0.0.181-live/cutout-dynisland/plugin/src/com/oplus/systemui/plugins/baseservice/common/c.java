package com.oplus.systemui.plugins.baseservice.common;

import android.app.ActivityManager;
import com.oplus.app.OplusTaskStackListener;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OplusTaskStackListener {
    public final /* synthetic */ d a;

    public c(d dVar) {
        this.a = dVar;
    }

    @Override // com.oplus.app.OplusTaskStackListener
    public final void onRecentTaskRemovedForAddTask(int i, ActivityManager.RunningTaskInfo taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        o.d("Base", "TaskStackManagerImpl", AbstractC0517rj.g(i, taskInfo.taskId, "onRecentTaskRemovedForAddTask removedTaskId=", ",for add "), null, 8);
        Iterator it = ((CopyOnWriteArrayList) this.a.c).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
