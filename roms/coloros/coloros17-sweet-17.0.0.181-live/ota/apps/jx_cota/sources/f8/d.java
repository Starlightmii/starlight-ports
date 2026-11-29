package f8;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import ka.p;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5742m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public HashMap f5746q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5732a = p.a(d.class).b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5733b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5734c = "";
    public String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5735e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f5736f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f5737g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5738h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f5739i = "";
    public String j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f5740k = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f5743n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5744o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f5745p = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f5747r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5748s = true;

    public final String a() {
        return this.f5737g;
    }

    public final String b(Context context) {
        ka.i.e(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        ka.i.d(locale, "get(...)");
        return c(locale);
    }

    public final String c(Locale locale) {
        String[] strArr = {locale.getLanguage() + "_r" + locale.getCountry(), String.valueOf(locale.getLanguage()), "default"};
        StringBuilder sb = new StringBuilder("mMultiLangAppNames=");
        HashMap map = this.f5746q;
        if (map == null) {
            ka.i.h("multiLangAppNames");
            throw null;
        }
        sb.append(map);
        sb.append(", locale=");
        sb.append(locale);
        String string = sb.toString();
        String str = this.f5732a;
        g0.a(str, string);
        String strValueOf = "";
        for (int i7 = 0; i7 < 3; i7++) {
            String str2 = strArr[i7];
            try {
                HashMap map2 = this.f5746q;
                if (map2 == null) {
                    ka.i.h("multiLangAppNames");
                    throw null;
                }
                if (map2.containsKey(str2)) {
                    HashMap map3 = this.f5746q;
                    if (map3 == null) {
                        ka.i.h("multiLangAppNames");
                        throw null;
                    }
                    strValueOf = String.valueOf(map3.get(str2));
                    g0.a(str, "match key=" + str2 + ", label=" + strValueOf);
                    break;
                }
            } catch (Exception unused) {
                g0.b(str, "get app name with locale error. " + str2);
            }
        }
        if (!TextUtils.isEmpty(strValueOf)) {
            return strValueOf;
        }
        g0.b(str, "can not match locale, should not happen. use the package name");
        return this.f5736f;
    }

    public final String toString() {
        return "ModuleInfo{" + this.f5736f + ", " + this.d + ", " + this.f5739i + ", " + this.f5740k + ", " + this.f5741l + ", " + this.f5744o + ", " + this.f5733b + '}';
    }
}
