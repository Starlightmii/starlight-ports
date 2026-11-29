package com.oplus.systemui.plugins.seedling.util;

import android.os.Bundle;
import android.view.SurfaceControl;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.wrapper.os.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Bundle a;

    static {
        Bundle bundle = new Bundle();
        bundle.putBoolean("frtc_diff_description", true);
        a = bundle;
    }

    public static final void a(Integer reqId, AnimatorSceneType source, int i) {
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.a() == -1) {
            o.d("Capsule", "AnimFrameRateManager", source + " not supported", null, 8);
            return;
        }
        long j = Trace.TRACE_TAG_VIEW;
        Trace.traceBegin(j, "setFrameRateNoContext " + i);
        if (i == -2) {
            n.a.post(new com.oplus.systemui.livealert.seedling.source.f(reqId, source, i));
        } else if (i == -1) {
            DynamicFrameRateManager.setFrameRateNoContext(reqId, (SurfaceControl.Transaction) null, source.a(), i, a);
        }
        Trace.traceEnd(j);
    }
}
