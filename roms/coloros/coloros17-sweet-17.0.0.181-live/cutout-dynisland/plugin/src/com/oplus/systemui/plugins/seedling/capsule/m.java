package com.oplus.systemui.plugins.seedling.capsule;

import com.oplus.systemui.plugins.seedling.capsule.ui.view.FakePluginFrame;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.livealert.classic.common.a(23));
    public boolean a;
    public FakePluginFrame b;

    public final void a(boolean z) {
        FakePluginFrame fakePluginFrame = this.b;
        if (fakePluginFrame != null) {
            fakePluginFrame.setAlpha(z ? 1.0f : 0.0f);
        }
        FakePluginFrame fakePluginFrame2 = this.b;
        if (fakePluginFrame2 != null) {
            fakePluginFrame2.setShouldInvalidate(z);
        }
    }
}
