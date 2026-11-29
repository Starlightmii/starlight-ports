package okhttp3;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final char[] f12251k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12253b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f12256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f12259j;

    public x(String scheme, String username, String password, String host, int i9, ArrayList arrayList, ArrayList arrayList2, String str, String str2) {
        kotlin.jvm.internal.j.g(scheme, "scheme");
        kotlin.jvm.internal.j.g(username, "username");
        kotlin.jvm.internal.j.g(password, "password");
        kotlin.jvm.internal.j.g(host, "host");
        this.f12252a = scheme;
        this.f12253b = username;
        this.c = password;
        this.d = host;
        this.f12254e = i9;
        this.f12255f = arrayList;
        this.f12256g = arrayList2;
        this.f12257h = str;
        this.f12258i = str2;
        this.f12259j = scheme.equals("https");
    }

    public static final x h(String str) {
        kotlin.jvm.internal.j.g(str, "<this>");
        try {
            w wVar = new w();
            wVar.e(null, str);
            return wVar.a();
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.f12252a.length() + 3;
        String str = this.f12258i;
        String strSubstring = str.substring(kotlin.text.o.e0(str, ':', length, false, 4) + 1, kotlin.text.o.e0(str, '@', 0, false, 6));
        kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String b() {
        int length = this.f12252a.length() + 3;
        String str = this.f12258i;
        int iE0 = kotlin.text.o.e0(str, '/', length, false, 4);
        String strSubstring = str.substring(iE0, cg.b.f(iE0, str, str.length(), "?#"));
        kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final ArrayList c() {
        int length = this.f12252a.length() + 3;
        String str = this.f12258i;
        int iE0 = kotlin.text.o.e0(str, '/', length, false, 4);
        int iF = cg.b.f(iE0, str, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iE0 < iF) {
            int i9 = iE0 + 1;
            int iG = cg.b.g(str, '/', i9, iF);
            String strSubstring = str.substring(i9, iG);
            kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iE0 = iG;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f12256g == null) {
            return null;
        }
        String str = this.f12258i;
        int iE0 = kotlin.text.o.e0(str, '?', 0, false, 6) + 1;
        String strSubstring = str.substring(iE0, cg.b.g(str, '#', iE0, str.length()));
        kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final String e() {
        if (this.f12253b.length() == 0) {
            return "";
        }
        int length = this.f12252a.length() + 3;
        String str = this.f12258i;
        String strSubstring = str.substring(length, cg.b.f(length, str, str.length(), ":@"));
        kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof x) && kotlin.jvm.internal.j.b(((x) obj).f12258i, this.f12258i);
    }

    public final w f() {
        int i9;
        String strSubstring;
        w wVar = new w();
        String scheme = this.f12252a;
        wVar.f12245a = scheme;
        wVar.f12246b = e();
        wVar.c = a();
        wVar.d = this.d;
        kotlin.jvm.internal.j.g(scheme, "scheme");
        if (scheme.equals("http")) {
            i9 = 80;
        } else {
            i9 = scheme.equals("https") ? 443 : -1;
        }
        int i10 = this.f12254e;
        wVar.f12247e = i10 != i9 ? i10 : -1;
        ArrayList arrayList = wVar.f12248f;
        arrayList.clear();
        arrayList.addAll(c());
        wVar.c(d());
        if (this.f12257h == null) {
            strSubstring = null;
        } else {
            String str = this.f12258i;
            strSubstring = str.substring(kotlin.text.o.e0(str, '#', 0, false, 6) + 1);
            kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        }
        wVar.f12250h = strSubstring;
        return wVar;
    }

    public final w g(String link) {
        kotlin.jvm.internal.j.g(link, "link");
        try {
            w wVar = new w();
            wVar.e(this, link);
            return wVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int hashCode() {
        return this.f12258i.hashCode();
    }

    public final String i() {
        w wVarG = g("/...");
        kotlin.jvm.internal.j.d(wVarG);
        wVarG.f12246b = k9.a.g("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        wVarG.c = k9.a.g("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, 251);
        return wVarG.a().f12258i;
    }

    public final URI j() {
        w wVarF = f();
        String str = wVarF.d;
        wVarF.d = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
        ArrayList arrayList = wVarF.f12248f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.set(i9, k9.a.g((String) arrayList.get(i9), 0, 0, "[]", true, true, false, false, 227));
        }
        ArrayList arrayList2 = wVarF.f12249g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i10 = 0; i10 < size2; i10++) {
                String str2 = (String) arrayList2.get(i10);
                arrayList2.set(i10, str2 != null ? k9.a.g(str2, 0, 0, "\\^`{|}", true, true, true, false, 195) : null);
            }
        }
        String str3 = wVarF.f12250h;
        wVarF.f12250h = str3 != null ? k9.a.g(str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, 163) : null;
        String string = wVarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e3) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                kotlin.jvm.internal.j.f(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    public final String toString() {
        return this.f12258i;
    }
}
