package org.apache.commons.lang3;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends ah.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f12373b = String.valueOf('\"');
    public static final char[] c = {',', '\"', '\r', '\n'};

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) throws IOException {
        if (i9 != 0) {
            throw new IllegalStateException("CsvUnescaper should never reach the [1] index");
        }
        if (str.charAt(0) != '\"' || str.charAt(str.length() - 1) != '\"') {
            stringWriter.write(str.toString());
            return Character.codePointCount(str, 0, str.length());
        }
        String string = str.subSequence(1, str.length() - 1).toString();
        if (r.a(string)) {
            stringWriter.write(str.toString());
        } else {
            char[] cArr = c;
            if (e.c(cArr)) {
                stringWriter.write(str.toString());
            } else {
                int length = string.length();
                int length2 = cArr.length;
                int i10 = length - 1;
                int i11 = length2 - 1;
                for (int i12 = 0; i12 < length; i12++) {
                    char cCharAt = string.charAt(i12);
                    for (int i13 = 0; i13 < length2; i13++) {
                        if (cArr[i13] == cCharAt && (!Character.isHighSurrogate(cCharAt) || i13 == i11 || (i12 < i10 && cArr[i13 + 1] == string.charAt(i12 + 1)))) {
                            s sVar = s.f12376b;
                            StringBuilder sb2 = new StringBuilder();
                            String str2 = f12373b;
                            stringWriter.write(sVar.b(string, androidx.view.e.p(sb2, str2, str2), str2));
                        }
                    }
                }
                stringWriter.write(str.toString());
            }
        }
        return Character.codePointCount(str, 0, str.length());
    }
}
