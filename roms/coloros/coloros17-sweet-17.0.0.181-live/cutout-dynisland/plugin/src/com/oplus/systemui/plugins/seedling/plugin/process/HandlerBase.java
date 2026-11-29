package com.oplus.systemui.plugins.seedling.plugin.process;

import android.content.Context;
import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.common.util.o;
import java.io.PrintWriter;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class HandlerBase {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "HandlerBase";
    private Context hostContext;
    private PluginCheckAvailable pluginAvailable;
    private Context pluginContext;
    private final HashMap<String, Function1<Bundle, Object>> processors = new HashMap<>();
    private SeedlingPlugin.IStub stub;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Bundle invalidStateResponse() {
            o.B("Base", HandlerBase.TAG, "invalid state", 8);
            return new Bundle();
        }

        private Companion() {
        }
    }

    public void bindStub(SeedlingPlugin.IStub iStub) {
        this.stub = iStub;
        PluginCheckAvailable pluginCheckAvailable = this.pluginAvailable;
        if (pluginCheckAvailable != null) {
            pluginCheckAvailable.bindStub(iStub);
        }
    }

    public void destroy() {
        this.hostContext = null;
        this.pluginContext = null;
        this.stub = null;
        PluginCheckAvailable pluginCheckAvailable = this.pluginAvailable;
        if (pluginCheckAvailable != null) {
            pluginCheckAvailable.release();
        }
    }

    public abstract void dump(PrintWriter printWriter);

    public final Context getHostContext() {
        return this.hostContext;
    }

    public final PluginCheckAvailable getPluginAvailable() {
        return this.pluginAvailable;
    }

    public final Context getPluginContext() {
        return this.pluginContext;
    }

    public abstract String getProcessorKey();

    public final HashMap<String, Function1<Bundle, Object>> getProcessors() {
        return this.processors;
    }

    public final SeedlingPlugin.IStub getStub() {
        return this.stub;
    }

    public HandlerBase init(Context hostContext, Context pluginContext) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.hostContext = hostContext;
        this.pluginContext = pluginContext;
        register();
        return this;
    }

    public final Object process(Bundle request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String processorKey = getProcessorKey();
        String string = request.getString(processorKey);
        if (string != null && string.length() != 0) {
            if (!this.processors.containsKey(string)) {
                return null;
            }
            Function1<Bundle, Object> function1 = this.processors.get(string);
            Intrinsics.checkNotNull(function1);
            return function1.invoke(request);
        }
        o.B("Base", TAG, "process unknown " + processorKey + " " + request, 8);
        return Companion.invalidStateResponse();
    }

    public abstract void register();

    public final void setHostContext(Context context) {
        this.hostContext = context;
    }

    public final void setPluginAvailable(PluginCheckAvailable pluginCheckAvailable) {
        this.pluginAvailable = pluginCheckAvailable;
    }

    public final void setPluginContext(Context context) {
        this.pluginContext = context;
    }

    public final void setStub(SeedlingPlugin.IStub iStub) {
        this.stub = iStub;
    }
}
