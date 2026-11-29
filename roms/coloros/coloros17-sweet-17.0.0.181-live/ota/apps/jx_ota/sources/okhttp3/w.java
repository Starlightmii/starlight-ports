package okhttp3;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12245a;
    public String d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f12248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f12249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12250h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12246b = "";
    public String c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12247e = -1;

    public w() {
        ArrayList arrayList = new ArrayList();
        this.f12248f = arrayList;
        arrayList.add("");
    }

    public final x a() {
        ArrayList arrayList;
        String str = this.f12245a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strO = k9.a.o(this.f12246b, 0, 0, false, 7);
        String strO2 = k9.a.o(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iB = b();
        ArrayList arrayList2 = this.f12248f;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.p.u0(arrayList2));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(k9.a.o((String) it.next(), 0, 0, false, 7));
        }
        ArrayList<String> arrayList4 = this.f12249g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(kotlin.collections.p.u0(arrayList4));
            for (String str3 : arrayList4) {
                arrayList.add(str3 != null ? k9.a.o(str3, 0, 0, true, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.f12250h;
        return new x(str, strO, strO2, str2, iB, arrayList3, arrayList, str4 != null ? k9.a.o(str4, 0, 0, false, 7) : null, toString());
    }

    public final int b() {
        int i9;
        int i10 = this.f12247e;
        if (i10 != -1) {
            return i10;
        }
        String str = this.f12245a;
        kotlin.jvm.internal.j.d(str);
        if (str.equals("http")) {
            i9 = 80;
        } else {
            if (!str.equals("https")) {
                return -1;
            }
            i9 = 443;
        }
        return i9;
    }

    public final void c(String str) {
        String strG;
        this.f12249g = (str == null || (strG = k9.a.g(str, 0, 0, " \"'<>#", true, false, true, false, 211)) == null) ? null : k9.a.u(strG);
    }

    public final void d(String host) {
        kotlin.jvm.internal.j.g(host, "host");
        String strE0 = e9.a.e0(k9.a.o(host, 0, 0, false, 7));
        if (strE0 == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(host));
        }
        this.d = strE0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0228  */
    /* JADX WARN: Code duplicated, block: B:119:0x0259  */
    /* JADX WARN: Code duplicated, block: B:122:0x025f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0265  */
    /* JADX WARN: Code duplicated, block: B:125:0x0289  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02af  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:191:0x03db  */
    /* JADX WARN: Code duplicated, block: B:221:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0216 A[EDGE_INSN: B:223:0x0216->B:102:0x0216 BREAK  A[LOOP:4: B:98:0x020a->B:225:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x002a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x0202  */
    /* JADX WARN: Code duplicated, block: B:98:0x020a A[LOOP:4: B:98:0x020a->B:225:?, LOOP_START, PHI: r4
      0x020a: PHI (r4v19 int) = (r4v12 int), (r4v20 int) binds: [B:97:0x0208, B:225:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e(x xVar, String input) {
        int i9;
        byte b4;
        byte b6;
        int i10;
        int iF;
        byte bCharAt;
        String str;
        String str2;
        String str3;
        ArrayList arrayList;
        int i11;
        int i12;
        int i13;
        boolean z10;
        String str4;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        ArrayList arrayList2;
        char cCharAt2;
        kotlin.jvm.internal.j.g(input, "input");
        byte[] bArr = cg.b.f2947a;
        int iO = cg.b.o(0, input.length(), input);
        int iP = cg.b.p(iO, input.length(), input);
        byte b10 = -1;
        if (iP - iO >= 2) {
            char cCharAt3 = input.charAt(iO);
            char c = 'a';
            if ((kotlin.jvm.internal.j.i(cCharAt3, 97) >= 0 && kotlin.jvm.internal.j.i(cCharAt3, 122) <= 0) || (kotlin.jvm.internal.j.i(cCharAt3, 65) >= 0 && kotlin.jvm.internal.j.i(cCharAt3, 90) <= 0)) {
                i9 = iO + 1;
                while (true) {
                    if (i9 < iP) {
                        char cCharAt4 = input.charAt(i9);
                        if ((c > cCharAt4 || cCharAt4 >= '{') && (('A' > cCharAt4 || cCharAt4 >= '[') && !(('0' <= cCharAt4 && cCharAt4 < ':') || cCharAt4 == '+' || cCharAt4 == '-' || cCharAt4 == '.'))) {
                            if (cCharAt4 == ':') {
                                break;
                            } else {
                                break;
                            }
                        } else {
                            i9++;
                            c = 'a';
                        }
                    }
                    i9 = -1;
                    break;
                }
            } else {
                i9 = -1;
                break;
            }
        } else {
            i9 = -1;
            break;
        }
        String str5 = "http";
        String str6 = "https";
        String str7 = "this as java.lang.String…ing(startIndex, endIndex)";
        if (i9 != -1) {
            if (kotlin.text.v.T(iO, input, "https:", true)) {
                this.f12245a = "https";
                iO += 6;
            } else {
                if (!kotlin.text.v.T(iO, input, "http:", true)) {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String strSubstring = input.substring(0, i9);
                    kotlin.jvm.internal.j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
                this.f12245a = "http";
                iO += 5;
            }
        } else {
            if (xVar == null) {
                throw new IllegalArgumentException(androidx.view.e.D("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? kotlin.text.o.v0(6, input).concat("...") : input));
            }
            this.f12245a = xVar.f12252a;
        }
        int i18 = iO;
        int i19 = 0;
        while (true) {
            b4 = 47;
            b6 = 92;
            if (i18 >= iP || !((cCharAt2 = input.charAt(i18)) == '\\' || cCharAt2 == '/')) {
                break;
            }
            i19++;
            i18++;
        }
        ArrayList arrayList3 = this.f12248f;
        byte b11 = 35;
        if (i19 >= 2 || xVar == null) {
            i10 = iO + i19;
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                iF = cg.b.f(i10, input, iP, "@/\\?#");
                if (iF != iP) {
                    bCharAt = input.charAt(iF);
                } else {
                    bCharAt = b10;
                }
                if (bCharAt == b10 || bCharAt == b11 || bCharAt == b4 || bCharAt == b6 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z11) {
                        i17 = iF;
                        this.c += "%40" + k9.a.g(input, i10, i17, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                    } else {
                        int iG = cg.b.g(input, ':', i10, iF);
                        i17 = iF;
                        String strG = k9.a.g(input, i10, iG, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        if (z12) {
                            strG = androidx.view.e.q(new StringBuilder(), this.f12246b, "%40", strG);
                        }
                        this.f12246b = strG;
                        if (iG != i17) {
                            this.c = k9.a.g(input, iG + 1, i17, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                            z11 = true;
                        }
                        z12 = true;
                    }
                    i10 = i17 + 1;
                    arrayList3 = arrayList3;
                    str7 = str7;
                    str6 = str6;
                    str5 = str5;
                    b11 = 35;
                    b6 = 92;
                    b10 = -1;
                    b4 = 47;
                }
            }
            str = str7;
            str2 = str6;
            str3 = str5;
            arrayList = arrayList3;
            i11 = i10;
            while (true) {
                if (i11 >= iF) {
                    i12 = iF;
                    break;
                }
                cCharAt = input.charAt(i11);
                if (cCharAt == '[') {
                    if (cCharAt == ':') {
                        i12 = i11;
                        break;
                    }
                } else {
                    do {
                        i11++;
                        if (i11 < iF) {
                            break;
                        }
                    } while (input.charAt(i11) != ']');
                }
                i11++;
            }
            i13 = i12 + 1;
            if (i13 < iF) {
                this.d = e9.a.e0(k9.a.o(input, i10, i12, false, 4));
                i15 = i10;
                try {
                    i16 = Integer.parseInt(k9.a.g(input, i13, iF, "", false, false, false, false, 248));
                    if (1 <= i16 || i16 >= 65536) {
                        i16 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f12247e = i16;
                if (i16 != -1) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = input.substring(i13, iF);
                    kotlin.jvm.internal.j.f(strSubstring2, str);
                    sb3.append(strSubstring2);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
                i10 = i15;
                z10 = false;
            } else {
                z10 = false;
                this.d = e9.a.e0(k9.a.o(input, i10, i12, false, 4));
                str4 = this.f12245a;
                kotlin.jvm.internal.j.d(str4);
                if (str4.equals(str3)) {
                    i14 = 80;
                } else if (str4.equals(str2)) {
                    i14 = 443;
                } else {
                    i14 = -1;
                }
                this.f12247e = i14;
            }
            if (this.d != null) {
                StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = input.substring(i10, i12);
                kotlin.jvm.internal.j.f(strSubstring3, str);
                sb4.append(strSubstring3);
                sb4.append('\"');
                throw new IllegalArgumentException(sb4.toString().toString());
            }
            iO = iF;
        } else if (kotlin.jvm.internal.j.b(xVar.f12252a, this.f12245a)) {
            this.f12246b = xVar.e();
            this.c = xVar.a();
            this.d = xVar.d;
            this.f12247e = xVar.f12254e;
            arrayList3.clear();
            arrayList3.addAll(xVar.c());
            if (iO == iP || input.charAt(iO) == '#') {
                c(xVar.d());
            }
            arrayList = arrayList3;
            z10 = false;
        } else {
            i10 = iO + i19;
            boolean z13 = false;
            boolean z14 = false;
            while (true) {
                iF = cg.b.f(i10, input, iP, "@/\\?#");
                if (iF != iP) {
                    bCharAt = input.charAt(iF);
                } else {
                    bCharAt = b10;
                }
                if (bCharAt == b10) {
                    break;
                } else {
                    break;
                }
            }
            str = str7;
            str2 = str6;
            str3 = str5;
            arrayList = arrayList3;
            i11 = i10;
            while (true) {
                if (i11 >= iF) {
                    i12 = iF;
                    break;
                }
                cCharAt = input.charAt(i11);
                if (cCharAt == '[') {
                    if (cCharAt == ':') {
                        i12 = i11;
                        break;
                    }
                } else {
                    do {
                        i11++;
                        if (i11 < iF) {
                            break;
                            break;
                        }
                    } while (input.charAt(i11) != ']');
                }
                i11++;
            }
            i13 = i12 + 1;
            if (i13 < iF) {
                this.d = e9.a.e0(k9.a.o(input, i10, i12, false, 4));
                i15 = i10;
                i16 = Integer.parseInt(k9.a.g(input, i13, iF, "", false, false, false, false, 248));
                if (1 <= i16) {
                    i16 = -1;
                } else {
                    i16 = -1;
                }
                this.f12247e = i16;
                if (i16 != -1) {
                    StringBuilder sb5 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring4 = input.substring(i13, iF);
                    kotlin.jvm.internal.j.f(strSubstring4, str);
                    sb5.append(strSubstring4);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                i10 = i15;
                z10 = false;
            } else {
                z10 = false;
                this.d = e9.a.e0(k9.a.o(input, i10, i12, false, 4));
                str4 = this.f12245a;
                kotlin.jvm.internal.j.d(str4);
                if (str4.equals(str3)) {
                    i14 = 80;
                } else if (str4.equals(str2)) {
                    i14 = 443;
                } else {
                    i14 = -1;
                }
                this.f12247e = i14;
            }
            if (this.d != null) {
                StringBuilder sb6 = new StringBuilder("Invalid URL host: \"");
                String strSubstring5 = input.substring(i10, i12);
                kotlin.jvm.internal.j.f(strSubstring5, str);
                sb6.append(strSubstring5);
                sb6.append('\"');
                throw new IllegalArgumentException(sb6.toString().toString());
            }
            iO = iF;
        }
        int iF2 = cg.b.f(iO, input, iP, "?#");
        if (iO != iF2) {
            char cCharAt5 = input.charAt(iO);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList2 = arrayList;
                arrayList2.clear();
                arrayList2.add("");
                iO++;
            } else {
                arrayList2 = arrayList;
                arrayList2.set(arrayList.size() - 1, "");
            }
            int i20 = iO;
            while (i20 < iF2) {
                int iF3 = cg.b.f(i20, input, iF2, "/\\");
                boolean z15 = iF3 < iF2 ? true : z10;
                String strG2 = k9.a.g(input, i20, iF3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                if (!kotlin.jvm.internal.j.b(strG2, ".") && !kotlin.text.v.O(strG2, "%2e")) {
                    if (!kotlin.jvm.internal.j.b(strG2, "..") && !kotlin.text.v.O(strG2, "%2e.") && !kotlin.text.v.O(strG2, ".%2e") && !kotlin.text.v.O(strG2, "%2e%2e")) {
                        if (((CharSequence) arrayList2.get(arrayList2.size() - 1)).length() == 0) {
                            arrayList2.set(arrayList2.size() - 1, strG2);
                        } else {
                            arrayList2.add(strG2);
                        }
                        if (z15) {
                            arrayList2.add("");
                        }
                    } else if (((String) arrayList2.remove(arrayList2.size() - 1)).length() != 0 || arrayList2.isEmpty()) {
                        arrayList2.add("");
                    } else {
                        arrayList2.set(arrayList2.size() - 1, "");
                    }
                }
                i20 = z15 ? iF3 + 1 : iF3;
            }
        }
        if (iF2 < iP && input.charAt(iF2) == '?') {
            int iG2 = cg.b.g(input, '#', iF2, iP);
            this.f12249g = k9.a.u(k9.a.g(input, iF2 + 1, iG2, " \"'<>#", true, false, true, false, 208));
            iF2 = iG2;
        }
        if (iF2 >= iP || input.charAt(iF2) != '#') {
            return;
        }
        this.f12250h = k9.a.g(input, iF2 + 1, iP, "", true, false, false, true, 176);
    }

    public final void f(int i9) {
        if (1 > i9 || i9 >= 65536) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "unexpected port: ").toString());
        }
        this.f12247e = i9;
    }

    public final void g(String scheme) {
        kotlin.jvm.internal.j.g(scheme, "scheme");
        if (scheme.equalsIgnoreCase("http")) {
            this.f12245a = "http";
        } else {
            if (!scheme.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(scheme));
            }
            this.f12245a = "https";
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f12245a;
        if (str != null) {
            sb2.append(str);
            sb2.append("://");
        } else {
            sb2.append("//");
        }
        if (this.f12246b.length() > 0 || this.c.length() > 0) {
            sb2.append(this.f12246b);
            if (this.c.length() > 0) {
                sb2.append(':');
                sb2.append(this.c);
            }
            sb2.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (kotlin.text.o.Z(str2, ':')) {
                sb2.append('[');
                sb2.append(this.d);
                sb2.append(']');
            } else {
                sb2.append(this.d);
            }
        }
        int i9 = -1;
        if (this.f12247e != -1 || this.f12245a != null) {
            int iB = b();
            String str3 = this.f12245a;
            if (str3 == null) {
                sb2.append(':');
                sb2.append(iB);
            } else {
                if (str3.equals("http")) {
                    i9 = 80;
                } else if (str3.equals("https")) {
                    i9 = 443;
                }
                if (iB != i9) {
                    sb2.append(':');
                    sb2.append(iB);
                }
            }
        }
        ArrayList arrayList = this.f12248f;
        kotlin.jvm.internal.j.g(arrayList, "<this>");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append('/');
            sb2.append((String) arrayList.get(i10));
        }
        if (this.f12249g != null) {
            sb2.append('?');
            ArrayList arrayList2 = this.f12249g;
            kotlin.jvm.internal.j.d(arrayList2);
            vf.a aVarU = hg.c.U(hg.c.W(0, arrayList2.size()), 2);
            int i11 = aVarU.f13464a;
            int i12 = aVarU.f13465b;
            int i13 = aVarU.c;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    String str4 = (String) arrayList2.get(i11);
                    String str5 = (String) arrayList2.get(i11 + 1);
                    if (i11 > 0) {
                        sb2.append('&');
                    }
                    sb2.append(str4);
                    if (str5 != null) {
                        sb2.append('=');
                        sb2.append(str5);
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11 += i13;
                }
            }
        }
        if (this.f12250h != null) {
            sb2.append('#');
            sb2.append(this.f12250h);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
