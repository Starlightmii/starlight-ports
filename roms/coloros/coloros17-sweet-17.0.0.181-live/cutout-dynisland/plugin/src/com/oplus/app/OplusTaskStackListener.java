package com.oplus.app;

import android.app.ActivityManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public class OplusTaskStackListener {
    public void onRecentTaskRemovedForAddTask(int i, ActivityManager.RunningTaskInfo taskInfo) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
    }
}
