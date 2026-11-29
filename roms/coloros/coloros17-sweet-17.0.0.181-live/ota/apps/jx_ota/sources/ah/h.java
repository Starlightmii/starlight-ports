package ah;

import java.io.IOException;
import java.io.StringWriter;
import org.apache.commons.lang3.j;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f310b;

    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) throws IOException {
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int i10;
        int i11;
        int i12 = 2;
        switch (this.f310b) {
            case 0:
                int length = (str.length() - i9) - 1;
                StringBuilder sb2 = new StringBuilder();
                if (str.charAt(i9) != '\\' || length <= 0) {
                    return 0;
                }
                int i13 = i9 + 1;
                char cCharAt4 = str.charAt(i13);
                int i14 = j.f12366a;
                if (cCharAt4 < '0' || cCharAt4 > '7') {
                    return 0;
                }
                int i15 = i9 + 2;
                int i16 = i9 + 3;
                sb2.append(str.charAt(i13));
                if (length > 1 && (cCharAt = str.charAt(i15)) >= '0' && cCharAt <= '7') {
                    sb2.append(str.charAt(i15));
                    if (length > 2 && (cCharAt2 = str.charAt(i13)) >= '0' && cCharAt2 <= '3' && (cCharAt3 = str.charAt(i16)) >= '0' && cCharAt3 <= '7') {
                        sb2.append(str.charAt(i16));
                    }
                }
                stringWriter.write(Integer.parseInt(sb2.toString(), 8));
                return sb2.length() + 1;
            default:
                if (str.charAt(i9) != '\\' || (i10 = i9 + 1) >= str.length() || str.charAt(i10) != 'u') {
                    return 0;
                }
                while (true) {
                    i11 = i9 + i12;
                    if (i11 < str.length() && str.charAt(i11) == 'u') {
                        i12++;
                    }
                }
                if (i11 < str.length() && str.charAt(i11) == '+') {
                    i12++;
                }
                int i17 = i9 + i12;
                int i18 = i17 + 4;
                if (i18 > str.length()) {
                    throw new IllegalArgumentException("Less than 4 hex digits in unicode value: '" + ((Object) str.subSequence(i9, str.length())) + "' due to end of CharSequence");
                }
                CharSequence charSequenceSubSequence = str.subSequence(i17, i18);
                try {
                    stringWriter.write((char) Integer.parseInt(charSequenceSubSequence.toString(), 16));
                    return i12 + 4;
                } catch (NumberFormatException e3) {
                    throw new IllegalArgumentException("Unable to parse unicode value: " + ((Object) charSequenceSubSequence), e3);
                }
        }
    }
}
