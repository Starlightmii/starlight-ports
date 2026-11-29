package com.oplus.systemui.plugins.seedling.notification.surface.viewholder;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceView;
import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnAttachStateChangeListener {
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ i d;

    public g(String str, int i, i iVar) {
        this.b = str;
        this.c = i;
        this.d = iVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = new StringBuilder("[onViewAttachedToWindow] cardKey=");
        sb.append(this.b);
        sb.append(", immersiveType=");
        int i = this.c;
        sb.append(i);
        o.t("Notification", "SurfaceViewHolder", sb.toString());
        if (i == -1) {
            return;
        }
        i iVar = this.d;
        SurfaceControlViewHost surfaceControlViewHost = iVar.n;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        iVar.n = null;
        Context context = iVar.l;
        Display display = context.getDisplay();
        SurfaceView surfaceView = iVar.m;
        SurfaceControlViewHost surfaceControlViewHost2 = new SurfaceControlViewHost(context, display, surfaceView.getHostToken());
        surfaceControlViewHost2.setView(new d(context), surfaceView.getMeasuredWidth(), surfaceView.getMeasuredHeight());
        iVar.n = surfaceControlViewHost2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View p0) {
        com.oplus.systemui.plugins.seedling.notification.surface.b bVar;
        Intrinsics.checkNotNullParameter(p0, "p0");
        StringBuilder sb = new StringBuilder("[onViewDetachedFromWindow] cardKey=");
        String cardKey = this.b;
        sb.append(cardKey);
        o.t("Notification", "SurfaceViewHolder", sb.toString());
        i iVar = this.d;
        IBinder inputToken = iVar.m.getHostToken();
        if (inputToken != null && (bVar = (com.oplus.systemui.plugins.seedling.notification.surface.b) iVar.e.get()) != null) {
            Intrinsics.checkNotNullParameter(cardKey, "cardKey");
            Intrinsics.checkNotNullParameter(inputToken, "inputToken");
            o.d("Notification", "IntentMessenger", "[sendUnBindHost] cardKey=" + cardKey, null, 8);
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            bundle2.putString("cardKey", cardKey);
            bundle.putBundle("livealert.immersive.card", bundle2);
            Bundle bundle3 = new Bundle();
            bundle3.putBinder("hostToken", inputToken);
            bundle3.putBundle("extra", bundle);
            bVar.e(14, bundle3);
        }
        if (Build.VERSION.SDK_INT >= 36) {
            iVar.m.clearChildSurfacePackage();
        }
        SurfaceControlViewHost surfaceControlViewHost = iVar.n;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        iVar.n = null;
        iVar.h().c();
        iVar.g().c();
        d dVarJ = iVar.j();
        if (dVarJ != null) {
            dVarJ.f();
        }
        iVar.c.getViewTreeObserver().removeOnPreDrawListener(iVar);
    }
}
