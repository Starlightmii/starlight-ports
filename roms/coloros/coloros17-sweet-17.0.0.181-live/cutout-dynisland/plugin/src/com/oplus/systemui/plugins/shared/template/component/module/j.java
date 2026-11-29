package com.oplus.systemui.plugins.shared.template.component.module;

import android.app.PendingIntent;
import android.view.View;
import android.widget.RemoteViews;
import com.android.systemui.plugins.remoteViews.RemoteViewsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements RemoteViewsWrapper.InteractionHandler {
    public final /* synthetic */ k a;

    public j(k kVar) {
        this.a = kVar;
    }

    public final boolean onInteraction(View view, PendingIntent pendingIntent, RemoteViews.RemoteResponse remoteResponse) {
        com.oplus.systemui.plugins.shared.template.action.a aVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(remoteResponse, "remoteResponse");
        try {
            if (pendingIntent.isActivity() && (aVar = this.a.e) != null && aVar.f(pendingIntent)) {
                return true;
            }
            pendingIntent.send();
            return true;
        } catch (PendingIntent.CanceledException unused) {
            return false;
        }
    }
}
