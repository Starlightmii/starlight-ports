package com.oplus.systemui.plugins.r8;

import android.icu.util.ULocale;
import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0148ec {
    public static ULocale a(Object obj) {
        return ULocale.addLikelySubtags((ULocale) obj);
    }

    public static ULocale b(Locale locale) {
        return ULocale.forLocale(locale);
    }

    public static String c(Object obj) {
        return ((ULocale) obj).getScript();
    }
}
