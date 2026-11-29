package org.apache.commons.lang3;

import java.io.IOException;
import java.io.StringWriter;
import java.io.UncheckedIOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah.a f12374a;

    static {
        ah.f fVar = new ah.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"});
        String[][] strArr = ah.d.f304i;
        ah.b[] bVarArr = {new ah.f((String[][]) strArr.clone())};
        ah.b[] bVarArr2 = new ah.b[2];
        bVarArr2[0] = fVar;
        System.arraycopy(bVarArr, 0, bVarArr2, 1, 1);
        ah.a aVar = new ah.a(bVarArr2);
        ah.b[] bVarArr3 = {new ah.e(0)};
        ah.b[] bVarArr4 = new ah.b[2];
        bVarArr4[0] = aVar;
        System.arraycopy(bVarArr3, 0, bVarArr4, 1, 1);
        f12374a = new ah.a(new ah.b[]{new ah.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{"/", "\\/"}), new ah.f((String[][]) strArr.clone()), new ah.e(0)});
        String[][] strArr2 = ah.d.f300e;
        ah.f fVar2 = new ah.f((String[][]) strArr2.clone());
        String[][] strArr3 = ah.d.f302g;
        ah.f fVar3 = new ah.f((String[][]) strArr2.clone());
        String[][] strArr4 = ah.d.f298a;
        new ah.a(new ah.b[]{new ah.h(0), new ah.h(1), new ah.f((String[][]) ah.d.f305j.clone()), new ah.f(new String[]{"\\\\", "\\"}, new String[]{"\\\"", "\""}, new String[]{"\\'", "'"}, new String[]{"\\", ""})});
        String[][] strArr5 = ah.d.f301f;
        ah.f fVar4 = new ah.f((String[][]) strArr5.clone());
        String[][] strArr6 = ah.d.f299b;
    }

    public static final String a(String str) {
        ah.a aVar = f12374a;
        aVar.getClass();
        if (str == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter(str.length() * 2);
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iA = aVar.a(str, iCharCount, stringWriter);
                if (iA == 0) {
                    char cCharAt = str.charAt(iCharCount);
                    stringWriter.write(cCharAt);
                    int i9 = iCharCount + 1;
                    if (Character.isHighSurrogate(cCharAt) && i9 < length) {
                        char cCharAt2 = str.charAt(i9);
                        if (Character.isLowSurrogate(cCharAt2)) {
                            stringWriter.write(cCharAt2);
                            iCharCount += 2;
                        }
                    }
                    iCharCount = i9;
                } else {
                    for (int i10 = 0; i10 < iA; i10++) {
                        iCharCount += Character.charCount(Character.codePointAt(str, iCharCount));
                    }
                }
            }
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new UncheckedIOException(e3);
        }
    }
}
