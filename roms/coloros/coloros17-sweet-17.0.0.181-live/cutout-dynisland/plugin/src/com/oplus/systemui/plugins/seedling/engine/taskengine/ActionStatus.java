package com.oplus.systemui.plugins.seedling.engine.taskengine;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ActionStatus {
    public static final ActionStatus b;
    public static final ActionStatus c;
    public static final ActionStatus d;
    public static final ActionStatus e;
    public static final /* synthetic */ ActionStatus[] f;

    static {
        ActionStatus actionStatus = new ActionStatus("WAIT", 0);
        b = actionStatus;
        ActionStatus actionStatus2 = new ActionStatus("RUNNING", 1);
        c = actionStatus2;
        ActionStatus actionStatus3 = new ActionStatus("DONE", 2);
        d = actionStatus3;
        ActionStatus actionStatus4 = new ActionStatus("INTERRUPTED", 3);
        e = actionStatus4;
        ActionStatus[] actionStatusArr = {actionStatus, actionStatus2, actionStatus3, actionStatus4};
        f = actionStatusArr;
        kotlin.enums.a.a(actionStatusArr);
    }

    public static ActionStatus valueOf(String str) {
        return (ActionStatus) Enum.valueOf(ActionStatus.class, str);
    }

    public static ActionStatus[] values() {
        return (ActionStatus[]) f.clone();
    }
}
