package com.oplus.systemui.plugins.shared.utils;

import android.graphics.drawable.Icon;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();

    public static final boolean a(Icon icon, Icon icon2) {
        if (icon == icon2) {
            return true;
        }
        if (icon == null || icon2 == null || icon.getType() != icon2.getType()) {
            return false;
        }
        int type = icon.getType();
        return (type == 1 || type == 5) ? com.heytap.log.strategy.f.k(icon.getBitmap(), icon2.getBitmap()) : icon.sameAs(icon2);
    }
}
