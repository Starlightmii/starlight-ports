package com.oplus.systemui.plugins.seedling.notification.surface.viewholder;

import android.os.Build;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceHolder;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements SurfaceHolder.Callback {
    public final /* synthetic */ String a;
    public final /* synthetic */ i b;

    public h(String str, i iVar) {
        this.a = str;
        this.b = iVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = new StringBuilder("[surfaceChanged] for ");
        com.heytap.log.a.y(sb, this.a, ", width=", i2, ", height=");
        sb.append(i3);
        o.t("Notification", "SurfaceViewHolder", sb.toString());
        SurfaceControlViewHost surfaceControlViewHost = this.b.n;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.relayout(i2, i3);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder p0) {
        SurfaceControlViewHost surfaceControlViewHost;
        SurfaceControlViewHost.SurfacePackage surfacePackage;
        Intrinsics.checkNotNullParameter(p0, "p0");
        o.t("Notification", "SurfaceViewHolder", "[surfaceCreated] for " + this.a);
        i iVar = this.b;
        SurfaceControl surfaceControl = iVar.m.getSurfaceControl();
        SurfaceControl surfaceControl2 = (Build.VERSION.SDK_INT < 34 || (surfaceControlViewHost = iVar.n) == null || (surfacePackage = surfaceControlViewHost.getSurfacePackage()) == null) ? null : surfacePackage.getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid() || surfaceControl2 == null || !surfaceControl2.isValid()) {
            o.B("Notification", "SurfaceViewHolder", "Cannot reparent: parentSc=" + (surfaceControl != null ? Boolean.valueOf(surfaceControl.isValid()) : null) + ", childSc=" + (surfaceControl2 != null ? Boolean.valueOf(surfaceControl2.isValid()) : null), 8);
            return;
        }
        o.t("Notification", "SurfaceViewHolder", "reparent " + surfaceControl2 + " to " + surfaceControl + ", and show it");
        new SurfaceControl.Transaction().reparent(surfaceControl2, surfaceControl).setLayer(surfaceControl2, 1).setVisibility(surfaceControl2, true).apply();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }
}
