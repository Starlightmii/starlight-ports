package androidx.window.core;

import com.heytap.mcssdk.constant.b;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.a;
import sa.m;
import w9.i;
import x1.j;

/* JADX INFO: loaded from: classes.dex */
public final class Version implements Comparable<Version> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f2336f = new Companion(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Version f2337g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2340c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f2341e = j.l(new Version$bigInteger$2(this));

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        public static Version a(String str) {
            String strGroup;
            if (str == null || m.E(str)) {
                return null;
            }
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
                return null;
            }
            int i7 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                return null;
            }
            int i10 = Integer.parseInt(strGroup2);
            String strGroup3 = matcher.group(3);
            if (strGroup3 == null) {
                return null;
            }
            int i11 = Integer.parseInt(strGroup3);
            String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
            ka.i.d(strGroup4, b.f5040i);
            return new Version(i7, i10, i11, strGroup4);
        }

        private Companion() {
        }
    }

    static {
        new Version(0, 0, 0, "");
        f2337g = new Version(0, 1, 0, "");
        new Version(1, 0, 0, "");
    }

    public Version(int i7, int i10, int i11, String str) {
        this.f2338a = i7;
        this.f2339b = i10;
        this.f2340c = i11;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Version version) {
        Version version2 = version;
        ka.i.e(version2, "other");
        Object value = this.f2341e.getValue();
        ka.i.d(value, "<get-bigInteger>(...)");
        Object value2 = version2.f2341e.getValue();
        ka.i.d(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f2338a == version.f2338a && this.f2339b == version.f2339b && this.f2340c == version.f2340c;
    }

    public final int hashCode() {
        return ((((527 + this.f2338a) * 31) + this.f2339b) * 31) + this.f2340c;
    }

    public final String toString() {
        String str = this.d;
        String strK = !m.E(str) ? a.k("-", str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2338a);
        sb.append('.');
        sb.append(this.f2339b);
        sb.append('.');
        return a.l(sb, this.f2340c, strK);
    }
}
