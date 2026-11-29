package com.oplus.systemui.plugins.seedling.notification;

import android.content.Context;
import com.oplus.systemui.livealert.seedling.origin.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e e = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(9);
    public static d f;
    public final Context a;
    public com.oplus.systemui.plugins.seedling.card.ui.viewmodel.d b;
    public boolean c;
    public final q d;

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.d = new q(8, this);
    }
}
