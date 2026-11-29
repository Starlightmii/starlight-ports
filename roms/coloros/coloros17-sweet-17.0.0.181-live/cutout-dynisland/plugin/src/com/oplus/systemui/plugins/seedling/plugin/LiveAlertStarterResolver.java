package com.oplus.systemui.plugins.seedling.plugin;

import android.content.Context;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class LiveAlertStarterResolver {
    private final List<Object> starters = new ArrayList();

    public final synchronized List<Object> getStarters() {
        return L6.r0(this.starters);
    }

    public final synchronized void resolve() {
        try {
            Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
            if (pluginCtx != null) {
                String[] stringArray = pluginCtx.getResources().getStringArray(R.array.live_alert_starter_class_list);
                Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                if (stringArray.length > 0) {
                    if (o.y(stringArray[0], null, new Object[0]) != null) {
                        throw new ClassCastException();
                    }
                    List<Object> list = this.starters;
                    Intrinsics.checkNotNull(null);
                    list.add(null);
                    throw null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
