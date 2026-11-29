package com.oplus.systemui.plugins.r8;

import android.util.Log;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ye {
    public static final boolean a = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static final void a(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (a) {
            Log.i("Material-".concat(tag), msg);
        }
    }
}
