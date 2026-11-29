package ah;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f306b;

    @Override // ah.c
    public final boolean b(int i9, StringWriter stringWriter) throws IOException {
        switch (this.f306b) {
            case 0:
                if (i9 >= 32 && i9 <= 127) {
                    return false;
                }
                if (i9 > 65535) {
                    char[] chars = Character.toChars(i9);
                    StringBuilder sb2 = new StringBuilder("\\u");
                    String hexString = Integer.toHexString(chars[0]);
                    Locale locale = Locale.ENGLISH;
                    sb2.append(hexString.toUpperCase(locale));
                    sb2.append("\\u");
                    sb2.append(Integer.toHexString(chars[1]).toUpperCase(locale));
                    stringWriter.write(sb2.toString());
                } else {
                    stringWriter.write("\\u");
                    char[] cArr = b.f297a;
                    stringWriter.write(cArr[(i9 >> 12) & 15]);
                    stringWriter.write(cArr[(i9 >> 8) & 15]);
                    stringWriter.write(cArr[(i9 >> 4) & 15]);
                    stringWriter.write(cArr[i9 & 15]);
                }
                return true;
            default:
                return i9 >= 55296 && i9 <= 57343;
        }
    }
}
