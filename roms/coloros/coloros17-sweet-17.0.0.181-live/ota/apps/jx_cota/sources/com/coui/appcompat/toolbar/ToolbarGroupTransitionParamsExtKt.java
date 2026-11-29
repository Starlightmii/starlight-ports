package com.coui.appcompat.toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class ToolbarGroupTransitionParamsExtKt {
    private static final ToolbarGroupTransitionParams toolbarGroupTransitionParamsDefault = new ToolbarGroupTransitionParams(new z5.a(0.0f, 0.2f), new z5.a(0.35f, 0.3f), new z5.a(0.0f, 0.2f), 0.8f, 10.0f, new z5.a(0.0f, 0.2f), new z5.a(0.0f, 0.2f), new z5.a(0.0f, 0.2f), 0.8f, 10.0f, 1.0f, 1.0f, 1.0f, new z5.a(0.0f, 0.2f), new z5.a(0.0f, 0.2f), 1.0f);

    public static final ToolbarGroupTransitionParams get(ToolbarGroupTransitionParams.Companion companion) {
        ka.i.e(companion, "<this>");
        return toolbarGroupTransitionParamsDefault;
    }

    public static /* synthetic */ ToolbarGroupTransitionParams get$default(ToolbarGroupTransitionParams.Companion companion, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        return get(companion, str, str2);
    }

    public static final void observe(ToolbarGroupTransitionParams toolbarGroupTransitionParams, Object obj, ja.l lVar) {
        ka.i.e(toolbarGroupTransitionParams, "<this>");
        ka.i.e(obj, "owner");
        ka.i.e(lVar, "listener");
    }

    public static final ToolbarGroupTransitionParams get(ToolbarGroupTransitionParams.Companion companion, String str, String str2) {
        ka.i.e(companion, "<this>");
        ka.i.e(str, "instanceKey");
        return toolbarGroupTransitionParamsDefault;
    }
}
