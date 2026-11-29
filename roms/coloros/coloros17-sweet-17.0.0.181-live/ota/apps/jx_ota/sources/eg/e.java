package eg;

import com.heytap.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.o;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okhttp3.k0;
import okhttp3.l;
import okhttp3.m;
import okhttp3.t;
import okhttp3.v;
import okhttp3.x;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        companion.encodeUtf8("\"\\");
        companion.encodeUtf8("\t ,=");
    }

    public static final boolean a(k0 k0Var) {
        if (j.b(k0Var.f12207a.f12103b, "HEAD")) {
            return false;
        }
        int iB = k0Var.b();
        return (((iB >= 100 && iB < 200) || iB == 204 || iB == 304) && cg.b.l(k0Var) == -1 && !"chunked".equalsIgnoreCase(k0.c("Transfer-Encoding", k0Var))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r26v2 */
    public static final void b(m mVar, x url, v headers) {
        int i9;
        List listUnmodifiableList;
        List listUnmodifiableList2;
        long j2;
        int i10;
        String str;
        l lVar;
        int i11 = 1;
        j.g(mVar, "<this>");
        j.g(url, "url");
        j.g(headers, "headers");
        if (mVar == m.f12232n) {
            return;
        }
        Pattern pattern = l.f12218j;
        int size = headers.size();
        int i12 = 0;
        int i13 = 0;
        ArrayList arrayList = null;
        while (true) {
            i9 = 2;
            if (i13 >= size) {
                break;
            }
            if ("Set-Cookie".equalsIgnoreCase(headers.b(i13))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(headers.j(i13));
            }
            i13++;
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            j.f(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        } else {
            listUnmodifiableList = EmptyList.INSTANCE;
        }
        List list = listUnmodifiableList;
        int size2 = list.size();
        int i14 = 0;
        ArrayList arrayList2 = null;
        while (i14 < size2) {
            String setCookie = (String) list.get(i14);
            j.g(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iH = cg.b.h(setCookie, ';', i12, i12, 6);
            char c4 = '=';
            int iH2 = cg.b.h(setCookie, '=', i12, iH, i9);
            if (iH2 != iH) {
                String strB = cg.b.B(i12, iH2, setCookie);
                if (strB.length() == 0 || cg.b.n(strB) != -1) {
                    i10 = i12;
                    lVar = null;
                    break;
                }
                String strB2 = cg.b.B(iH2 + i11, iH, setCookie);
                if (cg.b.n(strB2) == -1) {
                    int i15 = iH + i11;
                    int length = setCookie.length();
                    boolean z10 = i11;
                    int i16 = i12;
                    boolean z11 = i16 == true ? 1 : 0;
                    boolean z12 = z11 ? 1 : 0;
                    long j3 = -1;
                    long jF = 253402300799999L;
                    String str2 = null;
                    String str3 = null;
                    boolean z13 = i16;
                    while (true) {
                        if (i15 >= length) {
                            if (j3 == Long.MIN_VALUE) {
                                j2 = Long.MIN_VALUE;
                            } else if (j3 != -1) {
                                long j4 = jCurrentTimeMillis + (j3 <= 9223372036854775L ? j3 * ((long) 1000) : Long.MAX_VALUE);
                                j2 = (j4 < jCurrentTimeMillis || j4 > 253402300799999L) ? 253402300799999L : j4;
                            } else {
                                j2 = jF;
                            }
                            String str4 = url.d;
                            if (str2 == null) {
                                str2 = str4;
                            } else if (!j.b(str4, str2) && (!kotlin.text.v.N(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || cg.b.f2950f.matches(str4))) {
                                i10 = 0;
                            }
                            if (str4.length() != str2.length() && PublicSuffixDatabase.f12188g.a(str2) == null) {
                                lVar = null;
                                i10 = 0;
                                break;
                            }
                            String strSubstring = "/";
                            i10 = 0;
                            if (str3 == null || !kotlin.text.v.U(str3, "/", false)) {
                                String strB3 = url.b();
                                int iJ0 = o.j0(strB3, '/', 0, 6);
                                if (iJ0 != 0) {
                                    strSubstring = strB3.substring(0, iJ0);
                                    j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                }
                                str = strSubstring;
                            } else {
                                str = str3;
                            }
                            lVar = new l(strB, strB2, j2, str2, str, z13, z11, z12, z10);
                            break;
                        }
                        int iG = cg.b.g(setCookie, c, i15, length);
                        int iG2 = cg.b.g(setCookie, c4, i15, iG);
                        String strB4 = cg.b.B(i15, iG2, setCookie);
                        String strB5 = iG2 < iG ? cg.b.B(iG2 + i11, iG, setCookie) : "";
                        if (strB4.equalsIgnoreCase("expires")) {
                            try {
                                jF = t.f(strB5.length(), strB5);
                                z12 = i11;
                            } catch (NumberFormatException | IllegalArgumentException unused) {
                                i11 = 1;
                            }
                        } else if (strB4.equalsIgnoreCase("max-age")) {
                            try {
                                long j10 = Long.parseLong(strB5);
                                j3 = j10 > 0 ? j10 : Long.MIN_VALUE;
                            } catch (NumberFormatException e3) {
                                if (!new Regex("-?\\d+").matches(strB5)) {
                                    throw e3;
                                }
                                j3 = kotlin.text.v.U(strB5, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                            }
                            i11 = 1;
                            z12 = 1;
                        } else if (!strB4.equalsIgnoreCase("domain")) {
                            if (strB4.equalsIgnoreCase(Constants.MessagerConstants.PATH_KEY)) {
                                str3 = strB5;
                            } else if (strB4.equalsIgnoreCase("secure")) {
                                i11 = 1;
                                z13 = 1;
                            } else if (strB4.equalsIgnoreCase("httponly")) {
                                i11 = 1;
                                z11 = true;
                            }
                            i11 = 1;
                        } else {
                            if (kotlin.text.v.N(strB5, ".", false)) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            String strE0 = e9.a.e0(o.n0(strB5, "."));
                            if (strE0 == null) {
                                throw new IllegalArgumentException();
                            }
                            str2 = strE0;
                            i11 = 1;
                            z10 = 0;
                        }
                        i15 = iG + 1;
                        c = ';';
                        c4 = '=';
                        z13 = z13;
                        z12 = z12;
                        z10 = z10;
                    }
                } else {
                    i10 = i12;
                }
                lVar = null;
                break;
            } else {
                i10 = i12;
                lVar = null;
                break;
            }
            if (lVar != null) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(lVar);
            }
            i14++;
            i9 = 2;
            i12 = i10;
            i11 = 1;
        }
        if (arrayList2 != null) {
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            j.f(listUnmodifiableList2, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            listUnmodifiableList2 = EmptyList.INSTANCE;
        }
        listUnmodifiableList2.isEmpty();
    }
}
