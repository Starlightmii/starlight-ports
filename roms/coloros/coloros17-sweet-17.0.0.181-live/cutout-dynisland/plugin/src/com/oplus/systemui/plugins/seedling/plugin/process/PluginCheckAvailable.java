package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.data.interactor.q;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PluginCheckAvailable {
    private AtomicBoolean available;
    private SeedlingPlugin.IStub stub;
    private final String tag;

    public PluginCheckAvailable(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.available = new AtomicBoolean(false);
    }

    public final void bindStub(SeedlingPlugin.IStub iStub) {
        this.stub = iStub;
    }

    public final void checkAndRetry() {
        o.t("Base", this.tag, "retry attach");
        q.c.v().a();
    }

    public final String getTag() {
        return this.tag;
    }

    public final void notifyPluginAvailableAndRetry(boolean z) {
        o.d("Base", this.tag, AbstractC0517rj.j("check result: ", z), null, 8);
        if (!z) {
            this.available.set(false);
            o.d("Base", this.tag, "check unavailable", null, 8);
            return;
        }
        this.available.set(true);
        Bundle bundle = new Bundle();
        bundle.putString("method", "onAvailableCallback");
        bundle.putBoolean("available", true);
        SeedlingPlugin.IStub iStub = this.stub;
        if (iStub != null) {
            iStub.call(bundle);
        }
    }

    public final void release() {
        this.available.set(false);
        this.stub = null;
    }
}
