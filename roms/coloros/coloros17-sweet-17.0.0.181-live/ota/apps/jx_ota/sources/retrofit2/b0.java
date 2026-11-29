package retrofit2;

import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f12820b;
    public final int c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f12821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12822f;

    public b0(Method method, int i9, String str, j jVar, boolean z10) {
        this.f12820b = method;
        this.c = i9;
        Objects.requireNonNull(str, "name == null");
        this.d = str;
        this.f12821e = jVar;
        this.f12822f = z10;
    }

    @Override // retrofit2.o
    public final void a(h0 h0Var, Object obj) throws EOFException {
        String utf8;
        String str = this.d;
        if (obj == null) {
            throw o.k(this.f12820b, this.c, dc.a.u("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String str2 = (String) this.f12821e.convert(obj);
        if (h0Var.c == null) {
            throw new AssertionError();
        }
        int length = str2.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                utf8 = str2;
                break;
            }
            int iCodePointAt = str2.codePointAt(iCharCount);
            boolean z10 = this.f12822f;
            int i9 = 47;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z10 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str2, 0, iCharCount);
                Buffer buffer2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str2.codePointAt(iCharCount);
                    if (!z10 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != -1 || (!z10 && (iCodePointAt2 == i9 || iCodePointAt2 == 37))) {
                            if (buffer2 == null) {
                                buffer2 = new Buffer();
                            }
                            buffer2.writeUtf8CodePoint(iCodePointAt2);
                            while (!buffer2.exhausted()) {
                                byte b4 = buffer2.readByte();
                                buffer.writeByte(37);
                                char[] cArr = h0.f12830l;
                                buffer.writeByte((int) cArr[((b4 & 255) >> 4) & 15]);
                                buffer.writeByte((int) cArr[b4 & 15]);
                            }
                        } else {
                            buffer.writeUtf8CodePoint(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i9 = 47;
                }
                utf8 = buffer.readUtf8();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = h0Var.c.replace("{" + str + "}", utf8);
        if (h0.f12831m.matcher(strReplace).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(str2));
        }
        h0Var.c = strReplace;
    }
}
