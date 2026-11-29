package s1;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f8829e = Pattern.compile("'\\s*,\\s*'");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f8832c;
    public int d;

    public q(String str) {
        this.f8830a = str;
        e();
    }

    public static boolean c(char c5) {
        if (c5 == '-' || c5 == '+') {
            return true;
        }
        return c5 >= '0' && c5 <= '9';
    }

    public final void a(char c5) {
        if (this.f8832c == ' ') {
            e();
        }
        if (this.f8832c == c5) {
            if (d()) {
                return;
            }
            e();
        } else {
            throw new h0("expect '" + c5 + ", but '" + this.f8832c + "'");
        }
    }

    public final i b(v vVar) {
        char c5 = this.f8832c;
        boolean z10 = true;
        boolean z11 = c5 == '&';
        String str = this.f8830a;
        if ((c5 != '&' || str.charAt(this.f8831b) != '&') && (this.f8832c != '|' || str.charAt(this.f8831b) != '|')) {
            return vVar;
        }
        e();
        e();
        if (this.f8832c == '(') {
            e();
        } else {
            z10 = false;
        }
        while (this.f8832c == ' ') {
            e();
        }
        i iVar = (i) f(false);
        j jVar = new j();
        ArrayList arrayList = new ArrayList(2);
        jVar.f8800b = arrayList;
        arrayList.add(vVar);
        arrayList.add(iVar);
        jVar.f8799a = z11;
        if (z10 && this.f8832c == ')') {
            e();
        }
        return jVar;
    }

    public final boolean d() {
        return this.f8831b >= this.f8830a.length();
    }

    public final void e() {
        int i7 = this.f8831b;
        this.f8831b = i7 + 1;
        this.f8832c = this.f8830a.charAt(i7);
    }

    /* JADX WARN: Code duplicated, block: B:230:0x036f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v33, types: [s1.v] */
    /* JADX WARN: Type inference failed for: r1v34, types: [s1.i] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39, types: [s1.v] */
    /* JADX WARN: Type inference failed for: r1v40, types: [s1.i] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r30v0, types: [s1.q] */
    /* JADX WARN: Type inference failed for: r6v18, types: [s1.v] */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20, types: [s1.i] */
    /* JADX WARN: Type inference failed for: r6v23, types: [s1.v] */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v25, types: [s1.i] */
    /* JADX WARN: Type inference failed for: r6v28, types: [s1.v] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v30, types: [s1.i] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    public final Object f(boolean z10) {
        int i7;
        boolean z11;
        boolean z12;
        int i10;
        Class<?> cls;
        char c5;
        i iVarB;
        char c10;
        i iVarB2;
        char c11;
        i iVarB3;
        char c12;
        i iVarB4;
        char c13;
        char c14;
        i iVarB5;
        int i11;
        String str;
        String[] strArr;
        String str2;
        String str3;
        String[] strArr2;
        String str4;
        v rVar;
        char c15;
        i iVarB6;
        e0 e0Var;
        char c16;
        e0 e0Var2;
        e0 e0Var3;
        char c17;
        e0 e0Var4;
        t tVar;
        char c18;
        u uVar;
        int i12;
        double d;
        char c19;
        i iVarB7;
        char c20;
        char c21;
        char c22;
        char c23;
        int i13;
        Object xVar;
        Object kVar;
        Object wVar;
        String strReplaceAll;
        int i14;
        char cCharAt;
        char c24;
        if (z10) {
            a('[');
        }
        if (this.f8832c == '?') {
            e();
            a('(');
            i7 = 1;
            while (this.f8832c == '(') {
                e();
                i7++;
            }
            z11 = true;
        } else {
            i7 = 0;
            z11 = false;
        }
        l();
        String str5 = this.f8830a;
        if (!z11) {
            char c25 = this.f8832c;
            boolean[] zArr = b2.g.f2461c;
            if ((c25 >= zArr.length || !zArr[c25]) && !Character.isJavaIdentifierStart(c25) && (c22 = this.f8832c) != '\\' && c22 != '@') {
                int i15 = this.f8831b - 1;
                while (true) {
                    char c26 = this.f8832c;
                    if (c26 == ']' || c26 == '/' || d() || !((c24 = this.f8832c) != '.' || z11 || z11 || c22 == '\'')) {
                        break;
                    }
                    if (c24 == '\\') {
                        e();
                    }
                    e();
                }
                if (z10 || (c23 = this.f8832c) == '/' || c23 == '.') {
                    int i16 = this.f8831b;
                    i13 = i16 - 1;
                } else {
                    i13 = this.f8831b;
                }
                String strSubstring = str5.substring(i15, i13);
                if (strSubstring.indexOf(92) != 0) {
                    StringBuilder sb = new StringBuilder(strSubstring.length());
                    int i17 = 0;
                    while (i17 < strSubstring.length()) {
                        char cCharAt2 = strSubstring.charAt(i17);
                        if (cCharAt2 == '\\' && i17 < strSubstring.length() - 1 && ((cCharAt = strSubstring.charAt((i14 = i17 + 1))) == '@' || cCharAt2 == '\\' || cCharAt2 == '\"')) {
                            sb.append(cCharAt);
                            i17 = i14;
                        } else {
                            sb.append(cCharAt2);
                        }
                        i17++;
                    }
                    strSubstring = sb.toString();
                }
                if (strSubstring.indexOf("\\.") != -1) {
                    if (c22 == '\'' && strSubstring.length() > 2 && strSubstring.charAt(strSubstring.length() - 1) == c22) {
                        strReplaceAll = okio.a.h(strSubstring, 1, 1);
                    } else {
                        strReplaceAll = strSubstring.replaceAll("\\\\\\.", "\\.");
                        if (strReplaceAll.indexOf("\\-") != -1) {
                            strReplaceAll = strReplaceAll.replaceAll("\\\\-", "-");
                        }
                    }
                    if (z11) {
                        a(')');
                    }
                    return new w(strReplaceAll, false);
                }
                int length = strSubstring.length();
                char cCharAt3 = strSubstring.charAt(0);
                int i18 = length - 1;
                char cCharAt4 = strSubstring.charAt(i18);
                int iIndexOf = strSubstring.indexOf(44);
                if (strSubstring.length() > 2 && cCharAt3 == '\'' && cCharAt4 == '\'') {
                    String strSubstring2 = strSubstring.substring(1, i18);
                    if (iIndexOf == -1 || !f8829e.matcher(strSubstring).find()) {
                        kVar = new w(strSubstring2, false);
                        wVar = kVar;
                    } else {
                        wVar = new s(strSubstring2.split("'\\s*,\\s*'"));
                    }
                } else {
                    int iIndexOf2 = strSubstring.indexOf(58);
                    if (iIndexOf == -1 && iIndexOf2 == -1) {
                        if (b2.q.U(strSubstring)) {
                            try {
                                xVar = new g(Integer.parseInt(strSubstring));
                            } catch (NumberFormatException unused) {
                                wVar = new w(strSubstring, false);
                            }
                        } else {
                            if (strSubstring.charAt(0) == '\"' && strSubstring.charAt(strSubstring.length() - 1) == '\"') {
                                strSubstring = okio.a.h(strSubstring, 1, 1);
                            }
                            wVar = new w(strSubstring, false);
                        }
                    } else if (iIndexOf != -1) {
                        String[] strArrSplit = strSubstring.split(",");
                        int[] iArr = new int[strArrSplit.length];
                        for (int i19 = 0; i19 < strArrSplit.length; i19++) {
                            iArr[i19] = Integer.parseInt(strArrSplit[i19]);
                        }
                        kVar = new k(1, iArr);
                        wVar = kVar;
                    } else {
                        if (iIndexOf2 == -1) {
                            throw new UnsupportedOperationException();
                        }
                        String[] strArrSplit2 = strSubstring.split(":");
                        int length2 = strArrSplit2.length;
                        int[] iArr2 = new int[length2];
                        for (int i20 = 0; i20 < strArrSplit2.length; i20++) {
                            String str6 = strArrSplit2[i20];
                            if (str6.length() != 0) {
                                iArr2[i20] = Integer.parseInt(str6);
                            } else {
                                if (i20 != 0) {
                                    throw new UnsupportedOperationException();
                                }
                                iArr2[i20] = 0;
                            }
                        }
                        int i21 = iArr2[0];
                        int i22 = length2 > 1 ? iArr2[1] : -1;
                        int i23 = length2 == 3 ? iArr2[2] : 1;
                        if (i22 >= 0 && i22 < i21) {
                            throw new UnsupportedOperationException(okio.a.i("end must greater than or equals start. start ", i21, i22, ",  end "));
                        }
                        if (i23 <= 0) {
                            throw new UnsupportedOperationException(okio.a.f(i23, "step must greater than zero : "));
                        }
                        xVar = new x(i21, i22, i23);
                    }
                    wVar = xVar;
                }
                if (z10 && !d()) {
                    a(']');
                }
                return wVar;
            }
        }
        if (this.f8832c == '@') {
            e();
            a('.');
        }
        String strH = h();
        l();
        int i24 = -1;
        if (z11 && this.f8832c == ')') {
            e();
            ?? tVar2 = new t(strH, false);
            while (true) {
                c21 = this.f8832c;
                if (c21 != ' ') {
                    break;
                }
                e();
            }
            if (c21 == '&' || c21 == '|') {
                tVar2 = b(tVar2);
            }
            if (z10) {
                a(']');
            }
            return tVar2;
        }
        if (z10 && this.f8832c == ']') {
            if (d() && strH.equals("last")) {
                return new k(1, new int[]{-1});
            }
            e();
            ?? tVar3 = new t(strH, false);
            while (true) {
                c20 = this.f8832c;
                if (c20 != ' ') {
                    break;
                }
                e();
            }
            if (c20 == '&' || c20 == '|') {
                tVar3 = b(tVar3);
            }
            a(')');
            if (z11) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return tVar3;
        }
        l();
        if (this.f8832c == '(') {
            e();
            a(')');
            l();
            z12 = true;
        } else {
            z12 = false;
        }
        char c27 = this.f8832c;
        if (c27 == '=') {
            e();
            char c28 = this.f8832c;
            if (c28 == '~') {
                e();
                i10 = 17;
            } else {
                if (c28 == '=') {
                    e();
                }
                i10 = 1;
            }
        } else if (c27 == '!') {
            e();
            a('=');
            i10 = 2;
        } else if (c27 == '<') {
            e();
            if (this.f8832c == '=') {
                e();
                i10 = 6;
            } else {
                i10 = 5;
            }
        } else if (c27 == '>') {
            e();
            if (this.f8832c == '=') {
                e();
                i10 = 4;
            } else {
                i10 = 3;
            }
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            String strH2 = h();
            if ("not".equalsIgnoreCase(strH2)) {
                l();
                String strH3 = h();
                if ("like".equalsIgnoreCase(strH3)) {
                    i10 = 8;
                } else if ("rlike".equalsIgnoreCase(strH3)) {
                    i10 = 10;
                } else if ("in".equalsIgnoreCase(strH3)) {
                    i10 = 12;
                } else {
                    if (!"between".equalsIgnoreCase(strH3)) {
                        throw new UnsupportedOperationException();
                    }
                    i10 = 14;
                }
            } else if ("nin".equalsIgnoreCase(strH2)) {
                i10 = 12;
            } else if ("like".equalsIgnoreCase(strH2)) {
                i10 = 7;
            } else if ("rlike".equalsIgnoreCase(strH2)) {
                i10 = 9;
            } else if ("in".equalsIgnoreCase(strH2)) {
                i10 = 11;
            } else {
                if (!"between".equalsIgnoreCase(strH2)) {
                    throw new UnsupportedOperationException();
                }
                i10 = 13;
            }
        }
        l();
        if (i10 == 13 || i10 == 14) {
            boolean z13 = z12;
            boolean z14 = i10 == 14;
            Object objK = k();
            if (!"and".equalsIgnoreCase(h())) {
                throw new h0(str5);
            }
            Object objK2 = k();
            if (objK == null || objK2 == null) {
                throw new h0(str5);
            }
            Class<?> cls2 = objK.getClass();
            if ((cls2 == Byte.class || cls2 == Short.class || cls2 == Integer.class || cls2 == Long.class) && ((cls = objK2.getClass()) == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class)) {
                return new m(strH, z13, b2.q.Z((Number) objK), b2.q.Z((Number) objK2), z14);
            }
            throw new h0(str5);
        }
        if (i10 == 11 || i10 == 12) {
            boolean z15 = z12;
            boolean z16 = i10 == 12;
            a('(');
            b bVar = new b();
            bVar.add(k());
            while (true) {
                l();
                if (this.f8832c != ',') {
                    break;
                }
                e();
                bVar.add(k());
                z11 = z11;
            }
            List list = bVar.f8777i;
            boolean z17 = true;
            boolean z18 = true;
            boolean z19 = true;
            for (Object obj : list) {
                if (obj != null) {
                    Class<?> cls3 = obj.getClass();
                    if (z19 && cls3 != Byte.class && cls3 != Short.class && cls3 != Integer.class && cls3 != Long.class) {
                        z18 = false;
                        z19 = false;
                    }
                    boolean z20 = z11;
                    if (z17 && cls3 != String.class) {
                        z17 = false;
                    }
                    z11 = z20;
                } else if (z19) {
                    z19 = false;
                }
            }
            boolean z21 = z11;
            if (list.size() == 1 && list.get(0) == null) {
                v tVar4 = z16 ? new t(strH, z15) : new u(strH, z15);
                while (true) {
                    c14 = this.f8832c;
                    if (c14 != ' ') {
                        break;
                    }
                    e();
                }
                if (c14 == '&' || c14 == '|') {
                    iVarB5 = tVar4;
                    iVarB5 = b(tVar4);
                }
                iVarB5 = tVar4;
                a(')');
                if (z21) {
                    a(')');
                }
                if (z10) {
                    a(']');
                }
                return iVarB5;
            }
            if (z19) {
                if (list.size() == 1) {
                    p pVar = new p(strH, z15, b2.q.Z((Number) list.get(0)), z16 ? 2 : 1);
                    while (true) {
                        c13 = this.f8832c;
                        if (c13 != ' ') {
                            break;
                        }
                        e();
                    }
                    i iVarB8 = (c13 == '&' || c13 == '|') ? b(pVar) : pVar;
                    a(')');
                    if (z21) {
                        a(')');
                    }
                    if (z10) {
                        a(']');
                    }
                    return iVarB8;
                }
                int size = list.size();
                long[] jArr = new long[size];
                for (int i25 = 0; i25 < size; i25++) {
                    jArr[i25] = b2.q.Z((Number) list.get(i25));
                }
                n nVar = new n(strH, z15, jArr, z16);
                while (true) {
                    c12 = this.f8832c;
                    if (c12 != ' ') {
                        break;
                    }
                    e();
                }
                if (c12 == '&' || c12 == '|') {
                    iVarB4 = nVar;
                    iVarB4 = b(nVar);
                }
                iVarB4 = nVar;
                a(')');
                if (z21) {
                    a(')');
                }
                if (z10) {
                    a(']');
                }
                return iVarB4;
            }
            if (!z17) {
                if (!z18) {
                    throw new UnsupportedOperationException();
                }
                int size2 = list.size();
                Long[] lArr = new Long[size2];
                for (int i26 = 0; i26 < size2; i26++) {
                    Number number = (Number) list.get(i26);
                    if (number != null) {
                        lArr[i26] = Long.valueOf(b2.q.Z(number));
                    }
                }
                o oVar = new o(strH, z15, lArr, z16);
                while (true) {
                    c5 = this.f8832c;
                    if (c5 != ' ') {
                        break;
                    }
                    e();
                }
                if (c5 == '&' || c5 == '|') {
                    iVarB = oVar;
                    iVarB = b(oVar);
                }
                iVarB = oVar;
                a(')');
                if (z21) {
                    a(')');
                }
                if (z10) {
                    a(']');
                }
                return iVarB;
            }
            if (list.size() == 1) {
                d0 d0Var = new d0(strH, z16 ? 2 : 1, (String) list.get(0), z15);
                while (true) {
                    c11 = this.f8832c;
                    if (c11 != ' ') {
                        break;
                    }
                    e();
                }
                if (c11 == '&' || c11 == '|') {
                    iVarB3 = d0Var;
                    iVarB3 = b(d0Var);
                }
                iVarB3 = d0Var;
                a(')');
                if (z21) {
                    a(')');
                }
                if (z10) {
                    a(']');
                }
                return iVarB3;
            }
            String[] strArr3 = new String[list.size()];
            bVar.toArray(strArr3);
            c0 c0Var = new c0(strH, z15, strArr3, z16);
            while (true) {
                c10 = this.f8832c;
                if (c10 != ' ') {
                    break;
                }
                e();
            }
            if (c10 == '&' || c10 == '|') {
                iVarB2 = c0Var;
                iVarB2 = b(c0Var);
            }
            iVarB2 = c0Var;
            a(')');
            if (z21) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return iVarB2;
        }
        char c29 = this.f8832c;
        String str7 = null;
        ?? B = 0;
        ?? B2 = 0;
        ?? B3 = 0;
        if (c29 == '\'' || c29 == '\"') {
            int i27 = i10;
            boolean z22 = z12;
            String strJ = j();
            if (i27 == 9) {
                rVar = new a0(strH, z22, strJ, false);
            } else if (i27 == 10) {
                rVar = new a0(strH, z22, strJ, true);
            } else if (i27 == 7 || i27 == 8) {
                while (true) {
                    i11 = i24;
                    if (strJ.indexOf("%%") == i11) {
                        break;
                    }
                    strJ = strJ.replaceAll("%%", "%");
                    i24 = i11;
                }
                boolean z23 = i27 == 8;
                int iIndexOf3 = strJ.indexOf(37);
                if (iIndexOf3 == i11) {
                    rVar = new d0(strH, i27 == 7 ? 1 : 2, strJ, z22);
                } else {
                    String[] strArrSplit3 = strJ.split("%");
                    if (iIndexOf3 == 0) {
                        if (strJ.charAt(strJ.length() - 1) == '%') {
                            int length3 = strArrSplit3.length - 1;
                            String[] strArr4 = new String[length3];
                            System.arraycopy(strArrSplit3, 1, strArr4, 0, length3);
                            str2 = null;
                            str3 = null;
                            strArr2 = strArr4;
                        } else {
                            str = strArrSplit3[strArrSplit3.length - 1];
                            if (strArrSplit3.length > 2) {
                                int length4 = strArrSplit3.length - 2;
                                strArr = new String[length4];
                                System.arraycopy(strArrSplit3, 1, strArr, 0, length4);
                                str3 = str;
                                str2 = str7;
                                strArr2 = strArr;
                            } else {
                                str3 = str;
                                str2 = null;
                                strArr2 = null;
                            }
                        }
                    } else if (strJ.charAt(strJ.length() - 1) == '%') {
                        if (strArrSplit3.length == 1) {
                            str4 = strArrSplit3[0];
                            str2 = str4;
                            str3 = null;
                            strArr2 = null;
                        } else {
                            strArr2 = strArrSplit3;
                            str2 = null;
                            str3 = null;
                        }
                    } else if (strArrSplit3.length == 1) {
                        str4 = strArrSplit3[0];
                        str2 = str4;
                        str3 = null;
                        strArr2 = null;
                    } else if (strArrSplit3.length == 2) {
                        str2 = strArrSplit3[0];
                        str3 = strArrSplit3[1];
                        strArr2 = null;
                    } else {
                        str7 = strArrSplit3[0];
                        str = strArrSplit3[strArrSplit3.length - 1];
                        int length5 = strArrSplit3.length - 2;
                        strArr = new String[length5];
                        System.arraycopy(strArrSplit3, 1, strArr, 0, length5);
                        str3 = str;
                        str2 = str7;
                        strArr2 = strArr;
                    }
                    rVar = new r(strH, z22, str2, str3, strArr2, z23);
                }
            } else {
                rVar = new d0(strH, i27, strJ, z22);
            }
            while (true) {
                c15 = this.f8832c;
                if (c15 != ' ') {
                    break;
                }
                e();
            }
            if (c15 == '&' || c15 == '|') {
                iVarB6 = rVar;
                iVarB6 = b(rVar);
            }
            if (z11) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return iVarB6;
        }
        if (c(c29)) {
            long jG = g();
            if (this.f8832c == '.') {
                int i28 = this.f8831b - 1;
                e();
                while (true) {
                    char c30 = this.f8832c;
                    if (c30 < '0' || c30 > '9') {
                        break;
                    }
                    e();
                }
                d = Double.parseDouble(str5.substring(i28, this.f8831b - 1)) + jG;
            } else {
                d = 0.0d;
            }
            v pVar2 = d == 0.0d ? new p(strH, z12, jG, i10) : new h(strH, z12, d, i10);
            while (true) {
                c19 = this.f8832c;
                if (c19 != ' ') {
                    break;
                }
                e();
            }
            if (i7 > 1 && c19 == ')') {
                e();
            }
            char c31 = this.f8832c;
            if (c31 == '&' || c31 == '|') {
                iVarB7 = pVar2;
                iVarB7 = b(pVar2);
            }
            if (z11) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return iVarB7;
        }
        int i29 = i10;
        boolean z24 = z12;
        char c32 = this.f8832c;
        if (c32 == '$') {
            y yVar = new y(strH, z24, i(), i29);
            while (this.f8832c == ' ') {
                e();
            }
            if (z11) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return yVar;
        }
        if (c32 == '/') {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                e();
                char c33 = this.f8832c;
                if (c33 == '/') {
                    break;
                }
                if (c33 == '\\') {
                    e();
                    sb2.append(this.f8832c);
                } else {
                    sb2.append(c33);
                }
            }
            e();
            if (this.f8832c == 'i') {
                e();
                i12 = 2;
            } else {
                i12 = 0;
            }
            z zVar = new z(strH, z24, Pattern.compile(sb2.toString(), i12));
            if (z11) {
                a(')');
            }
            if (z10) {
                a(']');
            }
            return zVar;
        }
        if (c32 == 'n') {
            if ("null".equals(h())) {
                if (i29 == 1) {
                    uVar = new u(strH, z24);
                } else if (i29 == 2) {
                    tVar = new t(strH, z24);
                }
                if (B != 0) {
                    while (true) {
                        B = tVar;
                        B = uVar;
                        c18 = this.f8832c;
                        if (c18 != ' ') {
                            break;
                        }
                        e();
                    }
                    if (c18 == '&' || c18 == '|') {
                        B = b(B);
                    }
                }
                if (z11) {
                    a(')');
                }
                a(']');
                if (B != 0) {
                    return B;
                }
                throw new UnsupportedOperationException();
            }
        } else if (c32 == 't') {
            if ("true".equals(h())) {
                if (i29 == 1) {
                    e0Var4 = new e0(strH, z24, Boolean.TRUE, true);
                } else if (i29 == 2) {
                    e0Var3 = new e0(strH, z24, Boolean.TRUE, false);
                }
                if (B2 != 0) {
                    while (true) {
                        B2 = e0Var3;
                        B2 = e0Var4;
                        c17 = this.f8832c;
                        if (c17 != ' ') {
                            break;
                        }
                        e();
                    }
                    if (c17 == '&' || c17 == '|') {
                        B2 = b(B2);
                    }
                }
                if (z11) {
                    a(')');
                }
                a(']');
                if (B2 != 0) {
                    return B2;
                }
                throw new UnsupportedOperationException();
            }
        } else if (c32 == 'f' && "false".equals(h())) {
            if (i29 == 1) {
                e0Var2 = new e0(strH, z24, Boolean.FALSE, true);
            } else if (i29 == 2) {
                e0Var = new e0(strH, z24, Boolean.FALSE, false);
            }
            if (B3 != 0) {
                while (true) {
                    B3 = e0Var;
                    B3 = e0Var2;
                    c16 = this.f8832c;
                    if (c16 != ' ') {
                        break;
                    }
                    e();
                }
                if (c16 == '&' || c16 == '|') {
                    B3 = b(B3);
                }
            }
            if (z11) {
                a(')');
            }
            a(']');
            if (B3 != 0) {
                return B3;
            }
            throw new UnsupportedOperationException();
        }
        throw new UnsupportedOperationException();
    }

    public final long g() {
        int i7 = this.f8831b - 1;
        char c5 = this.f8832c;
        if (c5 == '+' || c5 == '-') {
            e();
        }
        while (true) {
            char c10 = this.f8832c;
            if (c10 < '0' || c10 > '9') {
                break;
            }
            e();
        }
        return Long.parseLong(this.f8830a.substring(i7, this.f8831b - 1));
    }

    public final String h() {
        l();
        char c5 = this.f8832c;
        if (c5 != '\\' && !Character.isJavaIdentifierStart(c5)) {
            throw new h0("illeal jsonpath syntax. " + this.f8830a);
        }
        StringBuilder sb = new StringBuilder();
        while (!d()) {
            char c10 = this.f8832c;
            if (c10 == '\\') {
                e();
                sb.append(this.f8832c);
                if (d()) {
                    return sb.toString();
                }
                e();
            } else {
                if (!Character.isJavaIdentifierPart(c10)) {
                    break;
                }
                sb.append(this.f8832c);
                e();
            }
        }
        if (d() && Character.isJavaIdentifierPart(this.f8832c)) {
            sb.append(this.f8832c);
        }
        return sb.toString();
    }

    public final b0 i() {
        boolean z10;
        int i7 = this.d;
        String str = this.f8830a;
        if (i7 == 0 && str.length() == 1) {
            if (c(this.f8832c)) {
                return new g(this.f8832c - '0');
            }
            char c5 = this.f8832c;
            if ((c5 >= 'a' && c5 <= 'z') || (c5 >= 'A' && c5 <= 'Z')) {
                return new w(Character.toString(c5), false);
            }
        }
        while (!d()) {
            l();
            char c10 = this.f8832c;
            if (c10 != '$') {
                if (c10 != '.' && c10 != '/') {
                    if (c10 == '[') {
                        Object objF = f(true);
                        if (objF instanceof b0) {
                            return (b0) objF;
                        }
                        return new k(0, (i) objF);
                    }
                    if (this.d == 0) {
                        return new w(h(), false);
                    }
                    if (c10 == '?') {
                        return new k(0, (i) f(false));
                    }
                    throw new h0(okio.a.k("not support jsonpath : ", str));
                }
                e();
                if (c10 == '.' && this.f8832c == '.') {
                    e();
                    int length = str.length();
                    int i10 = this.f8831b;
                    if (length > i10 + 3 && this.f8832c == '[' && str.charAt(i10) == '*' && str.charAt(this.f8831b + 1) == ']' && str.charAt(this.f8831b + 2) == '.') {
                        e();
                        e();
                        e();
                        e();
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                char c11 = this.f8832c;
                if (c11 == '*' || (z10 && c11 == '[')) {
                    boolean z11 = c11 == '[';
                    if (!d()) {
                        e();
                    }
                    if (z10) {
                        return z11 ? f0.d : f0.f8789c;
                    }
                    return f0.f8788b;
                }
                if (c(c11)) {
                    Object objF2 = f(false);
                    if (objF2 instanceof b0) {
                        return (b0) objF2;
                    }
                    return new k(0, (i) objF2);
                }
                String strH = h();
                if (this.f8832c != '(') {
                    return new w(strH, z10);
                }
                e();
                if (this.f8832c != ')') {
                    throw new h0(okio.a.k("not support jsonpath : ", str));
                }
                if (!d()) {
                    e();
                }
                if ("size".equals(strH) || "length".equals(strH)) {
                    return l.f8810f;
                }
                if ("max".equals(strH)) {
                    return l.d;
                }
                if ("min".equals(strH)) {
                    return l.f8809e;
                }
                if ("keySet".equals(strH)) {
                    return l.f8808c;
                }
                if (com.heytap.mcssdk.constant.b.f5034b.equals(strH)) {
                    return l.f8811g;
                }
                if ("floor".equals(strH)) {
                    return l.f8807b;
                }
                throw new h0(okio.a.k("not support jsonpath : ", str));
            }
            e();
            l();
            if (this.f8832c == '?') {
                return new k(0, (i) f(false));
            }
        }
        return null;
    }

    public final String j() {
        char c5 = this.f8832c;
        e();
        int i7 = this.f8831b - 1;
        while (this.f8832c != c5 && !d()) {
            e();
        }
        String strSubstring = this.f8830a.substring(i7, d() ? this.f8831b : this.f8831b - 1);
        a(c5);
        return strSubstring;
    }

    public final Object k() {
        l();
        if (c(this.f8832c)) {
            return Long.valueOf(g());
        }
        char c5 = this.f8832c;
        if (c5 == '\"' || c5 == '\'') {
            return j();
        }
        if (c5 != 'n') {
            throw new UnsupportedOperationException();
        }
        if ("null".equals(h())) {
            return null;
        }
        throw new h0(this.f8830a);
    }

    public final void l() {
        while (true) {
            char c5 = this.f8832c;
            if (c5 > ' ') {
                return;
            }
            if (c5 != ' ' && c5 != '\r' && c5 != '\n' && c5 != '\t' && c5 != '\f' && c5 != '\b') {
                return;
            } else {
                e();
            }
        }
    }
}
