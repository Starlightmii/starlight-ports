package com.oplus.systemui.plugins.seedling.notification.surface;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.SurfaceControlViewHost;
import com.oplus.systemui.plugins.seedling.notification.surface.viewholder.i;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ e a;

    public c(e eVar) {
        this.a = eVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        SurfaceControlViewHost.SurfacePackage childSurfacePackage;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        e eVar = this.a;
        if (!eVar.h.a(newConfig) || eVar.d().g == null) {
            return;
        }
        Iterator it = eVar.f.entrySet().iterator();
        while (it.hasNext()) {
            i iVar = (i) ((Map.Entry) it.next()).getValue();
            iVar.getClass();
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            if (Build.VERSION.SDK_INT >= 36 && (childSurfacePackage = iVar.m.getChildSurfacePackage()) != null) {
                childSurfacePackage.notifyConfigurationChanged(newConfig);
            }
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            Bundle bundle = new Bundle();
            bundle.putParcelable("config", newConfig);
            b bVar = (b) iVar.e.get();
            if (bVar != null) {
                bVar.f(0, bundle, iVar.b);
            }
        }
    }
}
