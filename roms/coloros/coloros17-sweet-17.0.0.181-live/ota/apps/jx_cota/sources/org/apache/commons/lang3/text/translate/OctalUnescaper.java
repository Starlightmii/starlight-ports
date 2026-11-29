package org.apache.commons.lang3.text.translate;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OctalUnescaper extends CharSequenceTranslator {
    private boolean isOctalDigit(char c5) {
        return c5 >= '0' && c5 <= '7';
    }

    private boolean isZeroToThree(char c5) {
        return c5 >= '0' && c5 <= '3';
    }

    @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
    public int translate(CharSequence charSequence, int i7, Writer writer) throws IOException {
        int length = (charSequence.length() - i7) - 1;
        StringBuilder sb = new StringBuilder();
        if (charSequence.charAt(i7) != '\\' || length <= 0) {
            return 0;
        }
        int i10 = i7 + 1;
        if (!isOctalDigit(charSequence.charAt(i10))) {
            return 0;
        }
        int i11 = i7 + 2;
        int i12 = i7 + 3;
        sb.append(charSequence.charAt(i10));
        if (length > 1 && isOctalDigit(charSequence.charAt(i11))) {
            sb.append(charSequence.charAt(i11));
            if (length > 2 && isZeroToThree(charSequence.charAt(i10)) && isOctalDigit(charSequence.charAt(i12))) {
                sb.append(charSequence.charAt(i12));
            }
        }
        writer.write(Integer.parseInt(sb.toString(), 8));
        return sb.length() + 1;
    }
}
