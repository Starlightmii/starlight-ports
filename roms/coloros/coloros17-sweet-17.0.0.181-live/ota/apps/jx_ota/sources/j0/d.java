package j0;

import aa.g;
import androidx.view.e;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f10259j = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10261b;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f10262e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10260a = false;
    public String[] c = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10263f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10264g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10265h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10266i = null;

    public d(String str) {
        this.f10261b = str;
    }

    public static void a(StringBuilder sb2, String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        sb2.append(str);
        sb2.append(str2);
    }

    public final g b() {
        String str;
        String str2 = this.f10263f;
        if ((str2 == null || str2.length() == 0) && (str = this.f10264g) != null && str.length() != 0) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        StringBuilder sb2 = new StringBuilder(120);
        sb2.append("SELECT ");
        if (this.f10260a) {
            sb2.append("DISTINCT ");
        }
        String[] strArr = this.c;
        if (strArr == null || strArr.length == 0) {
            sb2.append(" * ");
        } else {
            int length = strArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                String str3 = strArr[i9];
                if (i9 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str3);
            }
            sb2.append(' ');
        }
        sb2.append(" FROM ");
        sb2.append(this.f10261b);
        a(sb2, " WHERE ", this.d);
        a(sb2, " GROUP BY ", this.f10263f);
        a(sb2, " HAVING ", this.f10264g);
        a(sb2, " ORDER BY ", this.f10265h);
        a(sb2, " LIMIT ", this.f10266i);
        return new g(sb2.toString(), 11, this.f10262e, false);
    }

    public final void c(String str) {
        if (str != null && str.length() != 0 && !f10259j.matcher(str).matches()) {
            throw new IllegalArgumentException(e.D("invalid LIMIT clauses:", str));
        }
        this.f10266i = str;
    }
}
