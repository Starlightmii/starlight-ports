package com.oplus.systemui.plugins.r8;

import java.util.Locale;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0243hn {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final int e;
    public final String f;
    public final int g;

    public C0243hn(String str, int i, int i2, String str2, boolean z, String str3) {
        this.a = str;
        this.b = str2;
        this.d = z;
        this.e = i;
        int i3 = 5;
        if (str2 != null) {
            String upperCase = str2.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                i3 = 3;
            } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                i3 = 2;
            } else if (!upperCase.contains("BLOB")) {
                i3 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
            }
        }
        this.c = i3;
        this.f = str3;
        this.g = i2;
    }

    public static boolean a(String str, String str2) {
        if (str2 == null) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (i2 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i++;
                    } else if (cCharAt != ')' || (i = i - 1) != 0 || i2 == str.length() - 1) {
                    }
                }
            }
            if (i == 0) {
                return str.substring(1, str.length() - 1).trim().equals(str2);
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C0243hn)) {
                return false;
            }
            C0243hn c0243hn = (C0243hn) obj;
            if (this.e != c0243hn.e) {
                return false;
            }
            if (!this.a.equals(c0243hn.a) || this.d != c0243hn.d) {
                return false;
            }
            String str = this.f;
            int i = this.g;
            int i2 = c0243hn.g;
            String str2 = c0243hn.f;
            if (i == 1 && i2 == 2 && str != null && !a(str, str2)) {
                return false;
            }
            if (i == 2 && i2 == 1 && str2 != null && !a(str2, str)) {
                return false;
            }
            if (i != 0 && i == i2) {
                if (str != null) {
                    if (!a(str, str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            if (this.c != c0243hn.c) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.a);
        sb.append("', type='");
        sb.append(this.b);
        sb.append("', affinity='");
        sb.append(this.c);
        sb.append("', notNull=");
        sb.append(this.d);
        sb.append(", primaryKeyPosition=");
        sb.append(this.e);
        sb.append(", defaultValue='");
        return com.heytap.log.a.j(sb, this.f, "'}");
    }
}
