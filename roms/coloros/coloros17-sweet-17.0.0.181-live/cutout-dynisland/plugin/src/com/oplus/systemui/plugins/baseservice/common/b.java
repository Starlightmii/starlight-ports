package com.oplus.systemui.plugins.baseservice.common;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.plugin.SeedlingPluginService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {
    public final Context a;
    public final ArrayList b;
    public int c;

    public b(SeedlingPluginService plugin, Context hostContext, Context pluginContext) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = hostContext;
        this.b = new ArrayList();
        this.c = -1;
    }
}
