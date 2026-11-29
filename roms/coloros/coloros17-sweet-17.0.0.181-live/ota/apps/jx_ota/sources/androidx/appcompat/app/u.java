package androidx.appcompat.app;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static androidx.core.os.f b(Configuration configuration) {
        String languageTags = configuration.getLocales().toLanguageTags();
        if (languageTags != null) {
            androidx.core.os.f fVar = androidx.core.os.f.f1371b;
            if (!languageTags.isEmpty()) {
                String[] strArrSplit = languageTags.split(",", -1);
                int length = strArrSplit.length;
                Locale[] localeArr = new Locale[length];
                for (int i9 = 0; i9 < length; i9++) {
                    localeArr[i9] = androidx.core.os.d.a(strArrSplit[i9]);
                }
                return new androidx.core.os.f(new androidx.core.os.g(androidx.core.os.e.a(localeArr)));
            }
        }
        return androidx.core.os.f.f1371b;
    }

    public static void c(androidx.core.os.f fVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(fVar.f1372a.f1373a.toLanguageTags()));
    }

    public static void d(Configuration configuration, androidx.core.os.f fVar) {
        configuration.setLocales(LocaleList.forLanguageTags(fVar.f1372a.f1373a.toLanguageTags()));
    }
}
