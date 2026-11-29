package cg;

import com.allawn.cryptography.util.cbor.CborTagType;
import eg.g;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.collections.n;
import kotlin.i;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.c;
import kotlin.text.o;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.k0;
import okhttp3.t;
import okhttp3.v;
import okhttp3.x;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f2947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v f2948b = t.e(new String[0]);
    public static final g c;
    public static final Options d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f2949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Regex f2950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f2951g;

    static {
        byte[] bArr = new byte[0];
        f2947a = bArr;
        Buffer bufferWrite = new Buffer().write(bArr);
        long j2 = 0;
        j.g(bufferWrite, "<this>");
        c = new g((MediaType) null, j2, bufferWrite);
        c(j2, j2, j2);
        Options.Companion companion = Options.INSTANCE;
        ByteString.Companion companion2 = ByteString.INSTANCE;
        d = companion.of(companion2.decodeHex("efbbbf"), companion2.decodeHex("feff"), companion2.decodeHex("fffe"), companion2.decodeHex("0000ffff"), companion2.decodeHex("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        j.d(timeZone);
        f2949e = timeZone;
        f2950f = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String strN0 = o.n0(OkHttpClient.class.getName(), "okhttp3.");
        if (kotlin.text.v.N(strN0, "Client", false)) {
            strN0 = strN0.substring(0, strN0.length() - 6);
            j.f(strN0, "substring(...)");
        }
        f2951g = strN0;
    }

    public static final int A(int i9, String str) {
        if (str == null) {
            return i9;
        }
        try {
            long j2 = Long.parseLong(str);
            if (j2 > 2147483647L) {
                return CborTagType.MAX_VALUE;
            }
            if (j2 < 0) {
                return 0;
            }
            return (int) j2;
        } catch (NumberFormatException unused) {
            return i9;
        }
    }

    public static final String B(int i9, int i10, String str) {
        int iO = o(i9, i10, str);
        String strSubstring = str.substring(iO, p(iO, i10, str));
        j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final boolean a(x xVar, x other) {
        j.g(xVar, "<this>");
        j.g(other, "other");
        return j.b(xVar.d, other.d) && xVar.f12254e == other.f12254e && j.b(xVar.f12252a, other.f12252a);
    }

    public static final int b(String str, long j2, TimeUnit timeUnit) {
        if (j2 < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j2);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j2 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void c(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        j.g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        j.g(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e3) {
            throw e3;
        } catch (RuntimeException e10) {
            if (!j.b(e10.getMessage(), "bio == null")) {
                throw e10;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i9, String str, int i10, String str2) {
        j.g(str, "<this>");
        while (i9 < i10) {
            if (o.Z(str2, str.charAt(i9))) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static final int g(String str, char c4, int i9, int i10) {
        j.g(str, "<this>");
        while (i9 < i10) {
            if (str.charAt(i9) == c4) {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static /* synthetic */ int h(String str, char c4, int i9, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = str.length();
        }
        return g(str, c4, i9, i10);
    }

    public static final boolean i(Source source, TimeUnit timeUnit) {
        j.g(timeUnit, "timeUnit");
        try {
            return w(source, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String j(String format, Object... objArr) {
        j.g(format, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean k(String[] strArr, String[] strArr2, Comparator comparator) {
        j.g(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                i iVarK = j.k(strArr2);
                while (iVarK.hasNext()) {
                    if (comparator.compare(str, (String) iVarK.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long l(k0 k0Var) {
        String strA = k0Var.f12210f.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List m(Object... elements) {
        j.g(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.o.s0(Arrays.copyOf(objArr, objArr.length)));
        j.f(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int n(String str) {
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (j.i(cCharAt, 31) <= 0 || j.i(cCharAt, 127) >= 0) {
                return i9;
            }
        }
        return -1;
    }

    public static final int o(int i9, int i10, String str) {
        j.g(str, "<this>");
        while (i9 < i10) {
            char cCharAt = str.charAt(i9);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i9;
            }
            i9++;
        }
        return i10;
    }

    public static final int p(int i9, int i10, String str) {
        j.g(str, "<this>");
        int i11 = i10 - 1;
        if (i9 <= i11) {
            while (true) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i11 + 1;
                }
                if (i11 != i9) {
                    i11--;
                }
            }
        }
        return i9;
    }

    public static final String[] q(String[] strArr, String[] other, Comparator comparator) {
        j.g(other, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean r(String name) {
        j.g(name, "name");
        return name.equalsIgnoreCase("Authorization") || name.equalsIgnoreCase("Cookie") || name.equalsIgnoreCase("Proxy-Authorization") || name.equalsIgnoreCase("Set-Cookie");
    }

    public static final int s(char c4) {
        if ('0' <= c4 && c4 < ':') {
            return c4 - '0';
        }
        if ('a' <= c4 && c4 < 'g') {
            return c4 - 'W';
        }
        if ('A' > c4 || c4 >= 'G') {
            return -1;
        }
        return c4 - '7';
    }

    public static final Charset t(BufferedSource bufferedSource, Charset charset) throws IOException {
        Charset charsetForName;
        j.g(bufferedSource, "<this>");
        j.g(charset, "default");
        int iSelect = bufferedSource.select(d);
        if (iSelect == -1) {
            return charset;
        }
        if (iSelect == 0) {
            Charset UTF_8 = StandardCharsets.UTF_8;
            j.f(UTF_8, "UTF_8");
            return UTF_8;
        }
        if (iSelect == 1) {
            Charset UTF_16BE = StandardCharsets.UTF_16BE;
            j.f(UTF_16BE, "UTF_16BE");
            return UTF_16BE;
        }
        if (iSelect == 2) {
            Charset UTF_16LE = StandardCharsets.UTF_16LE;
            j.f(UTF_16LE, "UTF_16LE");
            return UTF_16LE;
        }
        if (iSelect == 3) {
            Charset charset2 = c.f10965a;
            charsetForName = c.c;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32BE");
                j.f(charsetForName, "forName(...)");
                c.c = charsetForName;
            }
        } else {
            if (iSelect != 4) {
                throw new AssertionError();
            }
            Charset charset3 = c.f10965a;
            charsetForName = c.f10966b;
            if (charsetForName == null) {
                charsetForName = Charset.forName("UTF-32LE");
                j.f(charsetForName, "forName(...)");
                c.f10966b = charsetForName;
            }
        }
        return charsetForName;
    }

    public static final Object u(Class fieldType, String str, Object instance) throws IllegalAccessException {
        Object objU;
        j.g(instance, "instance");
        j.g(fieldType, "fieldType");
        Class<?> superclass = instance.getClass();
        while (true) {
            Object objCast = null;
            if (superclass.equals(Object.class)) {
                if (str.equals("delegate") || (objU = u(Object.class, "delegate", instance)) == null) {
                    return null;
                }
                return u(fieldType, str, objU);
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(instance);
                if (fieldType.isInstance(obj)) {
                    objCast = fieldType.cast(obj);
                }
                return objCast;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                j.f(superclass, "c.superclass");
            }
        }
    }

    public static final int v(BufferedSource bufferedSource) {
        j.g(bufferedSource, "<this>");
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    public static final boolean w(Source source, int i9, TimeUnit timeUnit) {
        j.g(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = source.timeout().getHasDeadline() ? source.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        source.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i9)) + jNanoTime);
        try {
            Buffer buffer = new Buffer();
            while (source.read(buffer, 8192L) != -1) {
                buffer.clear();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            return false;
        } catch (Throwable th) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th;
        }
    }

    public static final v x(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gg.b bVar = (gg.b) it.next();
            String name = bVar.f9242a.utf8();
            String value = bVar.f9243b.utf8();
            j.g(name, "name");
            j.g(value, "value");
            arrayList.add(name);
            arrayList.add(o.w0(value).toString());
        }
        return new v((String[]) arrayList.toArray(new String[0]));
    }

    public static final String y(x xVar, boolean z10) {
        int i9;
        j.g(xVar, "<this>");
        String str = xVar.d;
        if (o.a0(str, ":")) {
            str = "[" + str + ']';
        }
        int i10 = xVar.f12254e;
        if (!z10) {
            String scheme = xVar.f12252a;
            j.g(scheme, "scheme");
            if (scheme.equals("http")) {
                i9 = 80;
            } else {
                i9 = scheme.equals("https") ? 443 : -1;
            }
            if (i10 == i9) {
                return str;
            }
        }
        return str + ':' + i10;
    }

    public static final List z(List list) {
        j.g(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(n.L0(list));
        j.f(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }
}
