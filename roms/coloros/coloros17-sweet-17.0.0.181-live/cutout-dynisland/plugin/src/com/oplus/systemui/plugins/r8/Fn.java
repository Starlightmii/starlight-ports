package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fn extends ContextWrapper {
    public static final Object a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof Hn) {
            return;
        }
        context.getResources();
        int i = Cp.a;
    }
}
