package com.oplus.systemui.plugins.seedling.plugin;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ContextHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ContextHandler";
    private static volatile ContextHandler instance;
    private Context pluginContext;
    private Context sysuiContext;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ContextHandler getInstance() {
            ContextHandler contextHandler;
            ContextHandler contextHandler2 = ContextHandler.instance;
            if (contextHandler2 != null) {
                return contextHandler2;
            }
            synchronized (this) {
                contextHandler = ContextHandler.instance;
                if (contextHandler == null) {
                    contextHandler = new ContextHandler(null);
                    ContextHandler.instance = contextHandler;
                }
            }
            return contextHandler;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ContextHandler(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final Context getPluginCtx() {
        return this.pluginContext;
    }

    public final Context getSysUiCtx() {
        return this.sysuiContext;
    }

    public final void init(Context sysUiCtx, Context pluginCtx) {
        Intrinsics.checkNotNullParameter(sysUiCtx, "sysUiCtx");
        Intrinsics.checkNotNullParameter(pluginCtx, "pluginCtx");
        this.sysuiContext = sysUiCtx;
        this.pluginContext = pluginCtx;
    }

    private ContextHandler() {
    }
}
