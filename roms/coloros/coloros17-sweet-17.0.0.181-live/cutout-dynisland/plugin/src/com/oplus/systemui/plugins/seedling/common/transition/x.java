package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.animation.RemoteTransitionManager;
import com.oplus.wrapper.view.WindowManager;
import com.oplus.wrapper.window.TransitionInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x {
    public static final int a = TransitionInfo.FLAG_FIRST_CUSTOM;

    public static boolean a(TransitionInfo.Change change) {
        return change.getTaskInfo() == null && !change.hasFlags(TransitionInfo.FLAG_IS_WALLPAPER) && !change.hasFlags(TransitionInfo.FLAG_IN_TASK_WITH_EMBEDDED_ACTIVITY) && change.hasFlags(a);
    }

    public static boolean b(int i) {
        return i == WindowManager.TRANSIT_OPEN || i == WindowManager.TRANSIT_TO_FRONT || i == RemoteTransitionManager.TRANSIT_KEYGUARD_GOING_AWAY;
    }

    public static int c(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        int iFindRootIndex = transitionInfo.findRootIndex(change.getEndDisplayId());
        if (iFindRootIndex >= 0) {
            return iFindRootIndex;
        }
        int iFindRootIndex2 = transitionInfo.findRootIndex(((Integer) com.oplus.systemui.plugins.common.util.o.x(change, "getStartDisplayId", null, new Object[0])).intValue());
        if (iFindRootIndex2 >= 0) {
            return iFindRootIndex2;
        }
        return 0;
    }
}
