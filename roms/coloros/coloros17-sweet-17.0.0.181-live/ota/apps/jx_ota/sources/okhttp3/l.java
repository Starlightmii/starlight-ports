package okhttp3;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f12218j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f12219k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f12220l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f12221m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12223b;
    public final long c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f12227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f12228i;

    public l(String str, String str2, long j2, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f12222a = str;
        this.f12223b = str2;
        this.c = j2;
        this.d = str3;
        this.f12224e = str4;
        this.f12225f = z10;
        this.f12226g = z11;
        this.f12227h = z12;
        this.f12228i = z13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (kotlin.jvm.internal.j.b(lVar.f12222a, this.f12222a) && kotlin.jvm.internal.j.b(lVar.f12223b, this.f12223b) && lVar.c == this.c && kotlin.jvm.internal.j.b(lVar.d, this.d) && kotlin.jvm.internal.j.b(lVar.f12224e, this.f12224e) && lVar.f12225f == this.f12225f && lVar.f12226g == this.f12226g && lVar.f12227h == this.f12227h && lVar.f12228i == this.f12228i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12228i) + ((Boolean.hashCode(this.f12227h) + ((Boolean.hashCode(this.f12226g) + ((Boolean.hashCode(this.f12225f) + dc.a.b(dc.a.b((Long.hashCode(this.c) + dc.a.b(dc.a.b(527, 31, this.f12222a), 31, this.f12223b)) * 31, 31, this.d), 31, this.f12224e)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f12222a);
        sb2.append('=');
        sb2.append(this.f12223b);
        if (this.f12227h) {
            long j2 = this.c;
            if (j2 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String str = ((DateFormat) eg.c.f8757a.get()).format(new Date(j2));
                kotlin.jvm.internal.j.f(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f12228i) {
            sb2.append("; domain=");
            sb2.append(this.d);
        }
        sb2.append("; path=");
        sb2.append(this.f12224e);
        if (this.f12225f) {
            sb2.append("; secure");
        }
        if (this.f12226g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "toString()");
        return string;
    }
}
