package com.oplus.systemui.plugins.livealert.lib;

import android.app.PendingIntent;
import android.os.Bundle;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface i {
    static /* synthetic */ boolean a(i iVar, m mVar, View view, List list, boolean z, PendingIntent pendingIntent, int i) {
        if ((i & 16) != 0) {
            pendingIntent = null;
        }
        return iVar.f(mVar, view, list, z, pendingIntent, null);
    }

    boolean f(m mVar, View view, List list, boolean z, PendingIntent pendingIntent, Bundle bundle);
}
