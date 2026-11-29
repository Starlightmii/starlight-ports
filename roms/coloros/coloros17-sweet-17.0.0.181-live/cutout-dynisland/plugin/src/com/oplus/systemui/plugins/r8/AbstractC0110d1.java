package com.oplus.systemui.plugins.r8;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0110d1 {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static Se b(Configuration configuration) {
        String languageTags = configuration.getLocales().toLanguageTags();
        if (languageTags != null) {
            Se se = Se.b;
            if (!languageTags.isEmpty()) {
                String[] strArrSplit = languageTags.split(",", -1);
                int length = strArrSplit.length;
                Locale[] localeArr = new Locale[length];
                for (int i = 0; i < length; i++) {
                    localeArr[i] = Qe.a(strArrSplit[i]);
                }
                return new Se(new Te(Re.a(localeArr)));
            }
        }
        return Se.b;
    }

    public static void c(Se se) {
        LocaleList.setDefault(LocaleList.forLanguageTags(se.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, Se se) {
        configuration.setLocales(LocaleList.forLanguageTags(se.a.a.toLanguageTags()));
    }
}
