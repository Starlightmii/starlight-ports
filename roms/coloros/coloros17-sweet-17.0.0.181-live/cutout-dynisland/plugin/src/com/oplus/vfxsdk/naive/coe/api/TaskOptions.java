package com.oplus.vfxsdk.naive.coe.api;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class TaskOptions {
    public final boolean taskBindWithGLContext;
    public final long taskDelay;
    public final ExecutionType taskExecutionType;
    public final boolean taskMainContext;
    public final String taskName;
    public final long taskPeriod;
    public final int taskPriority;
    public final int taskRepeat;

    public TaskOptions() {
        this(null, 0, 0L, 0L, 0, null, false, false, 255, null);
    }

    public static /* synthetic */ TaskOptions copy$default(TaskOptions taskOptions, String str, int i, long j, long j2, int i2, ExecutionType executionType, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = taskOptions.taskName;
        }
        if ((i3 & 2) != 0) {
            i = taskOptions.taskPriority;
        }
        if ((i3 & 4) != 0) {
            j = taskOptions.taskDelay;
        }
        if ((i3 & 8) != 0) {
            j2 = taskOptions.taskPeriod;
        }
        if ((i3 & 16) != 0) {
            i2 = taskOptions.taskRepeat;
        }
        if ((i3 & 32) != 0) {
            executionType = taskOptions.taskExecutionType;
        }
        if ((i3 & 64) != 0) {
            z = taskOptions.taskBindWithGLContext;
        }
        if ((i3 & 128) != 0) {
            z2 = taskOptions.taskMainContext;
        }
        long j3 = j2;
        long j4 = j;
        return taskOptions.copy(str, i, j4, j3, i2, executionType, z, z2);
    }

    public final String component1() {
        return this.taskName;
    }

    public final int component2() {
        return this.taskPriority;
    }

    public final long component3() {
        return this.taskDelay;
    }

    public final long component4() {
        return this.taskPeriod;
    }

    public final int component5() {
        return this.taskRepeat;
    }

    public final ExecutionType component6() {
        return this.taskExecutionType;
    }

    public final boolean component7() {
        return this.taskBindWithGLContext;
    }

    public final boolean component8() {
        return this.taskMainContext;
    }

    public final TaskOptions copy(String taskName, int i, long j, long j2, int i2, ExecutionType taskExecutionType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(taskExecutionType, "taskExecutionType");
        return new TaskOptions(taskName, i, j, j2, i2, taskExecutionType, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskOptions)) {
            return false;
        }
        TaskOptions taskOptions = (TaskOptions) obj;
        return Intrinsics.areEqual(this.taskName, taskOptions.taskName) && this.taskPriority == taskOptions.taskPriority && this.taskDelay == taskOptions.taskDelay && this.taskPeriod == taskOptions.taskPeriod && this.taskRepeat == taskOptions.taskRepeat && this.taskExecutionType == taskOptions.taskExecutionType && this.taskBindWithGLContext == taskOptions.taskBindWithGLContext && this.taskMainContext == taskOptions.taskMainContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = (this.taskExecutionType.hashCode() + a.c(this.taskRepeat, AbstractC0517rj.c(this.taskPeriod, AbstractC0517rj.c(this.taskDelay, a.c(this.taskPriority, this.taskName.hashCode() * 31, 31), 31), 31), 31)) * 31;
        boolean z = this.taskBindWithGLContext;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode + r0) * 31;
        boolean z2 = this.taskMainContext;
        return i + (z2 ? 1 : z2);
    }

    public String toString() {
        String str = this.taskName;
        int i = this.taskPriority;
        long j = this.taskDelay;
        long j2 = this.taskPeriod;
        int i2 = this.taskRepeat;
        ExecutionType executionType = this.taskExecutionType;
        boolean z = this.taskBindWithGLContext;
        boolean z2 = this.taskMainContext;
        StringBuilder sbL = a.l(i, "TaskOptions(taskName=", str, ", taskPriority=", ", taskDelay=");
        sbL.append(j);
        sbL.append(", taskPeriod=");
        sbL.append(j2);
        sbL.append(", taskRepeat=");
        sbL.append(i2);
        sbL.append(", taskExecutionType=");
        sbL.append(executionType);
        sbL.append(", taskBindWithGLContext=");
        sbL.append(z);
        sbL.append(", taskMainContext=");
        sbL.append(z2);
        sbL.append(")");
        return sbL.toString();
    }

    public TaskOptions(String taskName, int i, long j, long j2, int i2, ExecutionType taskExecutionType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(taskExecutionType, "taskExecutionType");
        this.taskName = taskName;
        this.taskPriority = i;
        this.taskDelay = j;
        this.taskPeriod = j2;
        this.taskRepeat = i2;
        this.taskExecutionType = taskExecutionType;
        this.taskBindWithGLContext = z;
        this.taskMainContext = z2;
    }

    public /* synthetic */ TaskOptions(String str, int i, long j, long j2, int i2, ExecutionType executionType, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0L : j, (i3 & 8) != 0 ? 0L : j2, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? ExecutionType.Deferred : executionType, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? false : z2);
    }
}
