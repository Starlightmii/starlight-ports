package androidx.window.core;

import androidx.view.e;
import java.math.BigInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/core/Version;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Version implements Comparable<Version> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Companion f2462f = new Companion(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Version f2463g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2465b;
    public final int c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f2466e = LazyKt.lazy(new a() { // from class: androidx.window.core.Version$bigInteger$2
        {
            super(0);
        }

        @Override // sf.a
        /* JADX INFO: renamed from: invoke */
        public final BigInteger mo43invoke() {
            return BigInteger.valueOf(this.this$0.f2464a).shiftLeft(32).or(BigInteger.valueOf(this.this$0.f2465b)).shiftLeft(32).or(BigInteger.valueOf(this.this$0.c));
        }
    });

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/core/Version$Companion;", "", "<init>", "()V", "", "VERSION_PATTERN_STRING", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        public static Version a(String str) {
            String strGroup;
            if (str != null && !o.h0(str)) {
                Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
                if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                    int i9 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    if (strGroup2 != null) {
                        int i10 = Integer.parseInt(strGroup2);
                        String strGroup3 = matcher.group(3);
                        if (strGroup3 != null) {
                            int i11 = Integer.parseInt(strGroup3);
                            String description = matcher.group(4) != null ? matcher.group(4) : "";
                            j.f(description, "description");
                            return new Version(description, i9, i10, i11);
                        }
                    }
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        new Version("", 0, 0, 0);
        f2463g = new Version("", 0, 1, 0);
        new Version("", 1, 0, 0);
    }

    public Version(String str, int i9, int i10, int i11) {
        this.f2464a = i9;
        this.f2465b = i10;
        this.c = i11;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Version version) {
        Version other = version;
        j.g(other, "other");
        Object value = this.f2466e.getValue();
        j.f(value, "<get-bigInteger>(...)");
        Object value2 = other.f2466e.getValue();
        j.f(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Version)) {
            return false;
        }
        Version version = (Version) obj;
        return this.f2464a == version.f2464a && this.f2465b == version.f2465b && this.c == version.c;
    }

    public final int hashCode() {
        return ((((527 + this.f2464a) * 31) + this.f2465b) * 31) + this.c;
    }

    public final String toString() {
        String str = this.d;
        String strD = !o.h0(str) ? e.D("-", str) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2464a);
        sb2.append('.');
        sb2.append(this.f2465b);
        sb2.append('.');
        return dc.a.h(sb2, this.c, strD);
    }
}
