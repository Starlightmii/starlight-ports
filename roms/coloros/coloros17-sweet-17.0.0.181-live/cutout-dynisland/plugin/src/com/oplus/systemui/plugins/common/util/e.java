package com.oplus.systemui.plugins.common.util;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.oplus.utrace.utils.SystemSettingsUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends ContentObserver {
    public final Uri a;
    public final Uri b;

    public e(Handler handler) {
        super(handler);
        this.a = Settings.Global.getUriFor("systemui_debug");
        this.b = Settings.System.getUriFor(SystemSettingsUtilsKt.LOG_SWITCH_TYPE);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        o.d("Capsule", "PluginSeedling--", "onChange, uri:" + uri, null, 8);
        if (uri == null) {
            return;
        }
        if (Intrinsics.areEqual(uri, this.a) || Intrinsics.areEqual(uri, this.b)) {
            o.A();
        }
    }
}
