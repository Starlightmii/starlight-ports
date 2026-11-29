package o3;

import com.heytap.backup.sdk.common.plugin.BRPluginConfigParser;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final String c;
    public static final Set d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f11984e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11986b;

    static {
        String strF = e.F("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = strF;
        e.F("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        e.F("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new n3.a("proto"), new n3.a(BRPluginConfigParser.JSON_ENCODE))));
        f11984e = new a(strF, null);
    }

    public a(String str, String str2) {
        this.f11985a = str;
        this.f11986b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
