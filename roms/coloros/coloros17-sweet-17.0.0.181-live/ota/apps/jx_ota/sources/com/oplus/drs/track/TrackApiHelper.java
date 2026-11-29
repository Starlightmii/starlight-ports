package com.oplus.drs.track;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.o;
import mb.c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/drs/track/TrackApiHelper;", "", "", "getRegion", "()Ljava/lang/String;", "regionMark", "checkUserRegion", "(Ljava/lang/String;)Ljava/lang/String;", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackApiHelper {
    public static final String getRegion() {
        Class cls = c.f11562a;
        String strA = c.a(lb.a.c);
        if (strA.length() <= 0) {
            strA = c.a(lb.a.f11439b);
            if (strA.length() <= 0) {
                strA = c.a(lb.a.f11438a);
                if (strA.length() <= 0) {
                    strA = c.a(lb.a.f11441f);
                }
            }
        }
        if (strA.length() > 0) {
            return strA;
        }
        String strA2 = c.a(lb.a.f11440e);
        if (strA2.length() == 0) {
            strA2 = c.a(lb.a.d);
        }
        return strA2.length() > 0 ? strA2 : "";
    }

    public final String checkUserRegion(String regionMark) {
        j.g(regionMark, "regionMark");
        String string = o.w0(regionMark).toString();
        Locale locale = Locale.getDefault();
        j.f(locale, "getDefault()");
        String upperCase = string.toUpperCase(locale);
        j.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        if (new Regex("[A-Z]{2,4}").matches(upperCase)) {
            return upperCase;
        }
        String string2 = o.w0(getRegion()).toString();
        Locale locale2 = Locale.getDefault();
        j.f(locale2, "getDefault()");
        String upperCase2 = string2.toUpperCase(locale2);
        j.f(upperCase2, "this as java.lang.String).toUpperCase(locale)");
        return upperCase2;
    }
}
