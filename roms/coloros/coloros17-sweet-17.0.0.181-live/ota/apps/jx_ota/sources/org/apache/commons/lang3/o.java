package org.apache.commons.lang3;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends ah.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f12372b = String.valueOf('\"');
    public static final char[] c = {',', '\"', '\r', '\n'};

    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) throws IOException {
        char[] cArr;
        if (i9 != 0) {
            throw new IllegalStateException("CsvEscaper should never reach the [1] index");
        }
        String string = str.toString();
        int i10 = r.f12375a;
        if (string == null || (cArr = c) == null) {
            stringWriter.write(str.toString());
        } else {
            int length = string.length();
            int i11 = length - 1;
            int length2 = cArr.length;
            int i12 = length2 - 1;
            for (int i13 = 0; i13 < length; i13++) {
                char cCharAt = string.charAt(i13);
                for (int i14 = 0; i14 < length2; i14++) {
                    if (cArr[i14] == cCharAt && (!Character.isHighSurrogate(cCharAt) || i14 == i12 || (i13 < i11 && cArr[i14 + 1] == string.charAt(i13 + 1)))) {
                        stringWriter.write(34);
                        s sVar = s.f12376b;
                        String string2 = str.toString();
                        StringBuilder sb2 = new StringBuilder();
                        String str2 = f12372b;
                        stringWriter.write(sVar.b(string2, str2, androidx.view.e.p(sb2, str2, str2)));
                        stringWriter.write(34);
                    }
                }
            }
            stringWriter.write(str.toString());
        }
        return Character.codePointCount(str, 0, str.length());
    }
}
