package com.pantanal.server.content.exception;

import android.database.ContentObserver;
import android.net.Uri;
import com.oplus.systemui.plugins.r8.Ze;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        Ze.e("AbnormalCenter", "receive app kill onChange event from ums");
        b.d = kotlinx.coroutines.a.d(b.c, null, new AbnormalCenter$mAppKillContentObserver$1$onChange$1(uri, null), 3);
    }
}
