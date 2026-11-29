package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f12376b = new s(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12377a;

    public s(boolean z10) {
        this.f12377a = z10;
    }

    public final int a(String str, CharSequence charSequence, int i9) {
        if (charSequence == null || str == null) {
            return -1;
        }
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(str.toString(), i9);
        }
        if (charSequence instanceof StringBuilder) {
            return ((StringBuilder) charSequence).indexOf(str.toString(), i9);
        }
        return charSequence instanceof StringBuffer ? ((StringBuffer) charSequence).indexOf(str.toString(), i9) : charSequence.toString().indexOf(str.toString(), i9);
    }

    public final String b(String str, String str2, String str3) {
        if (r.a(str) || r.a(str2) || str3 == null) {
            return str;
        }
        if (this.f12377a) {
            str2 = str2.toLowerCase();
        }
        int i9 = 0;
        int iA = a(str2, str, 0);
        if (iA == -1) {
            return str;
        }
        int length = str2.length();
        StringBuilder sb2 = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 16));
        int i10 = -1;
        while (iA != -1) {
            sb2.append((CharSequence) str, i9, iA);
            sb2.append(str3);
            i9 = iA + length;
            i10--;
            if (i10 == 0) {
                break;
            }
            iA = a(str2, str, i9);
        }
        sb2.append((CharSequence) str, i9, str.length());
        return sb2.toString();
    }
}
