package com.oplus.systemui.plugins.seedling.common.transition;

import com.oplus.wrapper.os.SystemProperties;
import com.oplus.wrapper.view.IRemoteAnimationRunner;
import com.oplus.wrapper.view.WindowManager;
import com.oplus.wrapper.window.TransitionInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends IRemoteAnimationRunner.Stub {
    public static final boolean a;

    static {
        int i;
        boolean z = true;
        if (!SystemProperties.getBoolean("persist.full_scene_continuous.enable", true) || ((i = com.oplus.systemui.plugins.common.util.a.a) == -1 ? com.oplus.systemui.plugins.common.util.a.b == 4 : i == 4)) {
            z = false;
        }
        a = z;
    }

    public static boolean b(TransitionInfo.Change change) {
        if (change.getMode() == WindowManager.TRANSIT_OPEN || change.getMode() == WindowManager.TRANSIT_TO_FRONT) {
            return true;
        }
        return change.getMode() == WindowManager.TRANSIT_CHANGE && change.hasFlags(TransitionInfo.FLAG_MOVED_TO_TOP);
    }
}
