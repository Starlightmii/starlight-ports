package org.apache.commons.lang3.time;

import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f12444a = Pattern.compile("^(?:(?i)GMT)?([+-])?(\\d\\d?)?(:?(\\d\\d?))?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TimeZone f12445b = new GmtTimeZone(false, 0, 0);

    public static TimeZone a(String str) {
        boolean zEquals = "Z".equals(str);
        TimeZone timeZone = f12445b;
        if (zEquals || "UTC".equals(str)) {
            return timeZone;
        }
        Matcher matcher = f12444a.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(2);
        boolean z10 = false;
        int i9 = strGroup != null ? Integer.parseInt(strGroup) : 0;
        String strGroup2 = matcher.group(4);
        int i10 = strGroup2 != null ? Integer.parseInt(strGroup2) : 0;
        if (i9 == 0 && i10 == 0) {
            return timeZone;
        }
        String strGroup3 = matcher.group(1);
        if (strGroup3 != null && strGroup3.charAt(0) == '-') {
            z10 = true;
        }
        return new GmtTimeZone(z10, i9, i10);
    }
}
