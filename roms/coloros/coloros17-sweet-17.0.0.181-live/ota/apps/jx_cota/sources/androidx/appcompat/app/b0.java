package androidx.appcompat.app;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static e0.h b(Configuration configuration) {
        String languageTags = configuration.getLocales().toLanguageTags();
        if (languageTags != null) {
            e0.h hVar = e0.h.f5535b;
            if (!languageTags.isEmpty()) {
                String[] strArrSplit = languageTags.split(",", -1);
                int length = strArrSplit.length;
                Locale[] localeArr = new Locale[length];
                for (int i7 = 0; i7 < length; i7++) {
                    localeArr[i7] = e0.f.a(strArrSplit[i7]);
                }
                return new e0.h(new e0.i(e0.g.a(localeArr)));
            }
        }
        return e0.h.f5535b;
    }

    public static void c(e0.h hVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hVar.f5536a.f5537a.toLanguageTags()));
    }

    public static void d(Configuration configuration, e0.h hVar) {
        configuration.setLocales(LocaleList.forLanguageTags(hVar.f5536a.f5537a.toLanguageTags()));
    }
}
