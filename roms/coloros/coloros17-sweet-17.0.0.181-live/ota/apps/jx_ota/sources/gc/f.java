package gc;

import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f9220b;
    public static final String c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f9221a = new e();

    static {
        String strSubstring = "";
        String strReplace = ic.f.f9938f.i("realOsVersion").replace(" ", "");
        String str = "V";
        if (strReplace.length() > 7) {
            str = "V" + strReplace.substring(7);
        } else {
            l.d("CompatibilitySearch", "dbNewOS length not enough, dbNewOS = ".concat(strReplace));
        }
        dc.a.p("osVersion: ", str, "CompatibilitySearch");
        f9220b = str;
        String strReplace2 = ic.f.f9938f.i("realAndroidVersion").replace(" ", "");
        if (strReplace2.length() > 7) {
            strSubstring = strReplace2.substring(7);
        } else {
            l.d("CompatibilitySearch", "dbNewAndroid length not enough, dbNewAndroid = ".concat(strReplace2));
        }
        dc.a.p("androidVersion: ", strSubstring, "CompatibilitySearch");
        c = strSubstring;
    }
}
