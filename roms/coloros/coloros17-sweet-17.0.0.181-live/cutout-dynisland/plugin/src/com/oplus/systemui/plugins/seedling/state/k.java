package com.oplus.systemui.plugins.seedling.state;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.UserHandle;
import android.provider.Settings;
import com.oplus.systemui.plugins.r8.Q2;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Q2 {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e f = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(14);
    public static volatile k g;
    public volatile boolean c = true;
    public volatile boolean d = true;
    public final com.oplus.systemui.livealert.seedling.origin.p e;

    public k() {
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        this.e = new com.oplus.systemui.livealert.seedling.origin.p(this, com.heytap.log.core.bean.b.q().a(), 3);
    }

    public static void g(k kVar) {
        ContentResolver contentResolver;
        kVar.getClass();
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx != null && (contentResolver = sysUiCtx.getContentResolver()) != null) {
            kVar.c = Settings.System.getIntForUser(contentResolver, "system_material_stroke_enable", 1, -2) == 1;
            kVar.d = Settings.System.getIntForUser(contentResolver, "system_material_blur_enable", 1, -2) == 1;
            com.oplus.systemui.plugins.common.util.o.d("Base", "MaterialLightSettingsManager", "updateSettings: isStrokeEnable=" + kVar.c + ", isBlurEnable=" + kVar.d, null, 8);
        }
        com.oplus.systemui.plugins.common.util.n.a(new j(kVar, 1));
    }

    public static void h(Context context, k kVar) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriFor = Settings.System.getUriFor("system_material_stroke_enable");
        UserHandle userHandle = UserHandle.ALL;
        com.oplus.systemui.livealert.seedling.origin.p pVar = kVar.e;
        contentResolver.registerContentObserverAsUser(uriFor, false, pVar, userHandle);
        contentResolver.registerContentObserverAsUser(Settings.System.getUriFor("system_material_blur_enable"), false, pVar, userHandle);
        ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).a(new com.oplus.systemui.plugins.seedling.data.config.k(1, kVar));
        kVar.i();
    }

    public final void i() {
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        com.heytap.log.core.bean.b.q().a().post(new j(this, 0));
    }
}
