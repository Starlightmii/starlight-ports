package com.oplus.systemui.plugins.seedling.common.transition;

import android.app.ActivityManager;
import android.util.SparseBooleanArray;
import com.oplus.wrapper.app.ActivityTaskManager;
import com.oplus.wrapper.app.TaskInfo;
import com.oplus.wrapper.window.TransitionInfo;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements Predicate {
    public final SparseBooleanArray a = new SparseBooleanArray();

    @Override // java.util.function.Predicate
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final boolean test(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (change == null || (taskInfo = change.getTaskInfo()) == null) {
            return false;
        }
        SparseBooleanArray sparseBooleanArray = this.a;
        boolean z = sparseBooleanArray.get(taskInfo.taskId);
        int parentTaskId = new TaskInfo(taskInfo).getParentTaskId();
        if (parentTaskId != ActivityTaskManager.INVALID_TASK_ID) {
            sparseBooleanArray.put(parentTaskId, true);
        }
        return !z;
    }
}
