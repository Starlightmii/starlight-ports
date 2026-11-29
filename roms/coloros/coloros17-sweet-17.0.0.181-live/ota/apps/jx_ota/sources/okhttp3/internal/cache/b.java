package okhttp3.internal.cache;

import com.allawn.cryptography.util.cbor.CborTagType;
import com.heytap.msp.okipc.Constants;
import eg.f;
import java.util.ArrayList;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.internal.connection.i;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.r;
import okhttp3.v;
import okhttp3.y;
import okhttp3.z;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements z {
    /* JADX WARN: Code duplicated, block: B:170:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:180:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:201:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0083 A[EDGE_INSN: B:202:0x0083->B:24:0x0083 BREAK  A[LOOP:2: B:18:0x0067->B:22:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 A[LOOP:2: B:18:0x0067->B:22:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    @Override // okhttp3.z
    public final k0 intercept(y yVar) {
        com.oplus.drs.core.rt.c cVar;
        com.oplus.drs.core.rt.c cVar2;
        String str;
        String str2;
        int i9;
        int length;
        int length2;
        com.oplus.drs.core.rt.c cVar3;
        String string;
        v vVar;
        int length3;
        String string2;
        boolean zEqualsIgnoreCase;
        int i10;
        f fVar = (f) yVar;
        System.currentTimeMillis();
        f0 request = fVar.f8760e;
        j.g(request, "request");
        com.oplus.drs.core.rt.c cVar4 = new com.oplus.drs.core.rt.c(13, request, (Object) null);
        okhttp3.d dVar = request.f12105f;
        if (dVar == null) {
            int i11 = okhttp3.d.f12083n;
            v vVar2 = request.c;
            int size = vVar2.size();
            String str3 = null;
            int i12 = 0;
            boolean z10 = true;
            boolean z11 = false;
            boolean z12 = false;
            int iA = -1;
            int iA2 = -1;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            int iA3 = -1;
            int iA4 = -1;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            while (i12 < size) {
                String strB = vVar2.b(i12);
                String strJ = vVar2.j(i12);
                if (kotlin.text.v.O(strB, "Cache-Control")) {
                    if (str3 == null) {
                        str3 = strJ;
                    }
                    i9 = 0;
                    while (i9 < strJ.length()) {
                        length = strJ.length();
                        length2 = i9;
                        while (true) {
                            if (length2 < length) {
                                cVar3 = cVar4;
                                length2 = strJ.length();
                                break;
                            }
                            cVar3 = cVar4;
                            if (o.Z("=,;", strJ.charAt(length2))) {
                                break;
                            }
                            length2++;
                            cVar4 = cVar3;
                        }
                        String strSubstring = strJ.substring(i9, length2);
                        j.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = o.w0(strSubstring).toString();
                        if (length2 != strJ.length() || strJ.charAt(length2) == ',' || strJ.charAt(length2) == ';') {
                            vVar = vVar2;
                            length3 = length2 + 1;
                            string2 = null;
                        } else {
                            int length4 = length2 + 1;
                            byte[] bArr = cg.b.f2947a;
                            int length5 = strJ.length();
                            while (true) {
                                if (length4 >= length5) {
                                    i10 = 1;
                                    length4 = strJ.length();
                                    break;
                                }
                                char cCharAt = strJ.charAt(length4);
                                int i13 = length5;
                                if (cCharAt != ' ' && cCharAt != '\t') {
                                    i10 = 1;
                                    break;
                                }
                                length4++;
                                length5 = i13;
                            }
                            if (length4 < strJ.length()) {
                                vVar = vVar2;
                                if (strJ.charAt(length4) == '\"') {
                                    int i14 = length4 + i10;
                                    int iE0 = o.e0(strJ, '\"', i14, false, 4);
                                    string2 = strJ.substring(i14, iE0);
                                    j.f(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    length3 = iE0 + 1;
                                }
                            } else {
                                vVar = vVar2;
                            }
                            int length6 = strJ.length();
                            length3 = length4;
                            while (true) {
                                if (length3 >= length6) {
                                    length3 = strJ.length();
                                    break;
                                }
                                int i15 = length6;
                                if (o.Z(",;", strJ.charAt(length3))) {
                                    break;
                                }
                                length3++;
                                length6 = i15;
                            }
                            String strSubstring2 = strJ.substring(length4, length3);
                            j.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            string2 = o.w0(strSubstring2).toString();
                        }
                        if ("no-cache".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z11 = true;
                        } else if ("no-store".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z12 = true;
                        } else {
                            if ("max-age".equalsIgnoreCase(string)) {
                                iA = cg.b.A(-1, string2);
                            } else if ("s-maxage".equalsIgnoreCase(string)) {
                                iA2 = cg.b.A(-1, string2);
                            } else if ("private".equalsIgnoreCase(string)) {
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                z13 = true;
                            } else if ("public".equalsIgnoreCase(string)) {
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                z14 = true;
                            } else if ("must-revalidate".equalsIgnoreCase(string)) {
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                z15 = true;
                            } else if ("max-stale".equalsIgnoreCase(string)) {
                                iA3 = cg.b.A(CborTagType.MAX_VALUE, string2);
                            } else if ("min-fresh".equalsIgnoreCase(string)) {
                                iA4 = cg.b.A(-1, string2);
                            } else if ("only-if-cached".equalsIgnoreCase(string)) {
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                z16 = true;
                            } else if ("no-transform".equalsIgnoreCase(string)) {
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                z17 = true;
                            } else {
                                zEqualsIgnoreCase = "immutable".equalsIgnoreCase(string);
                                i9 = length3;
                                vVar2 = vVar;
                                cVar4 = cVar3;
                                if (zEqualsIgnoreCase) {
                                    z18 = true;
                                }
                            }
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                        }
                    }
                    i12++;
                    vVar2 = vVar2;
                    cVar4 = cVar4;
                } else {
                    if (kotlin.text.v.O(strB, "Pragma")) {
                    }
                    i12++;
                    vVar2 = vVar2;
                    cVar4 = cVar4;
                }
                z10 = false;
                i9 = 0;
                while (i9 < strJ.length()) {
                    length = strJ.length();
                    length2 = i9;
                    while (true) {
                        if (length2 < length) {
                            cVar3 = cVar4;
                            length2 = strJ.length();
                            break;
                        }
                        cVar3 = cVar4;
                        if (o.Z("=,;", strJ.charAt(length2))) {
                            break;
                            break;
                        }
                        length2++;
                        cVar4 = cVar3;
                    }
                    String strSubstring3 = strJ.substring(i9, length2);
                    j.f(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = o.w0(strSubstring3).toString();
                    if (length2 != strJ.length()) {
                        vVar = vVar2;
                        length3 = length2 + 1;
                        string2 = null;
                    } else {
                        vVar = vVar2;
                        length3 = length2 + 1;
                        string2 = null;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        i9 = length3;
                        vVar2 = vVar;
                        cVar4 = cVar3;
                        z11 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        i9 = length3;
                        vVar2 = vVar;
                        cVar4 = cVar3;
                        z12 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(string)) {
                            iA = cg.b.A(-1, string2);
                        } else if ("s-maxage".equalsIgnoreCase(string)) {
                            iA2 = cg.b.A(-1, string2);
                        } else if ("private".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z13 = true;
                        } else if ("public".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z14 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z15 = true;
                        } else if ("max-stale".equalsIgnoreCase(string)) {
                            iA3 = cg.b.A(CborTagType.MAX_VALUE, string2);
                        } else if ("min-fresh".equalsIgnoreCase(string)) {
                            iA4 = cg.b.A(-1, string2);
                        } else if ("only-if-cached".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z16 = true;
                        } else if ("no-transform".equalsIgnoreCase(string)) {
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            z17 = true;
                        } else {
                            zEqualsIgnoreCase = "immutable".equalsIgnoreCase(string);
                            i9 = length3;
                            vVar2 = vVar;
                            cVar4 = cVar3;
                            if (zEqualsIgnoreCase) {
                                z18 = true;
                            }
                        }
                        i9 = length3;
                        vVar2 = vVar;
                        cVar4 = cVar3;
                    }
                }
                i12++;
                vVar2 = vVar2;
                cVar4 = cVar4;
            }
            cVar = cVar4;
            dVar = new okhttp3.d(z11, z12, iA, iA2, z13, z14, z15, iA3, iA4, z16, z17, z18, !z10 ? null : str3);
            request.f12105f = dVar;
        } else {
            cVar = cVar4;
        }
        if (dVar.f12091j) {
            Object obj = null;
            cVar2 = new com.oplus.drs.core.rt.c(13, obj, obj);
        } else {
            cVar2 = cVar;
        }
        i call = fVar.f8758a;
        i iVar = call != null ? call : null;
        if (iVar != null) {
            r rVar = iVar.f12155e;
        }
        f0 f0Var = (f0) cVar2.f7520b;
        k0 k0Var = (k0) cVar2.c;
        if (f0Var == null && k0Var == null) {
            sc.c cVar5 = new sc.c();
            Protocol protocol = Protocol.HTTP_1_1;
            j.g(protocol, "protocol");
            k0 k0Var2 = new k0(request, protocol, "Unsatisfiable Request (only-if-cached)", Constants.STATUS_ERROR_TIMEOUT, null, cVar5.e(), cg.b.c, null, null, null, -1L, System.currentTimeMillis(), null);
            j.g(call, "call");
            return k0Var2;
        }
        if (f0Var == null) {
            j.d(k0Var);
            j0 j0VarE = k0Var.e();
            k0 k0VarA = a.a(k0Var);
            j0.b("cacheResponse", k0VarA);
            j0VarE.f12198i = k0VarA;
            k0 k0VarA2 = j0VarE.a();
            j.g(call, "call");
            return k0VarA2;
        }
        if (k0Var != null) {
            j.g(call, "call");
        }
        k0 k0VarB = fVar.b(f0Var);
        String str4 = "networkResponse";
        if (k0Var == null) {
            str = "networkResponse";
        } else {
            if (k0VarB.b() == 304) {
                j0 j0VarE2 = k0Var.e();
                v vVar3 = k0VarB.f12210f;
                ArrayList arrayList = new ArrayList(20);
                v vVar4 = k0Var.f12210f;
                int size2 = vVar4.size();
                int i16 = 0;
                while (i16 < size2) {
                    String name = vVar4.b(i16);
                    int i17 = size2;
                    String value = vVar4.j(i16);
                    v vVar5 = vVar4;
                    if ("Warning".equalsIgnoreCase(name)) {
                        str2 = str4;
                        if (!kotlin.text.v.U(value, "1", false)) {
                        }
                        i16++;
                        size2 = i17;
                        str4 = str2;
                        vVar4 = vVar5;
                    } else {
                        str2 = str4;
                    }
                    if ("Content-Length".equalsIgnoreCase(name) || "Content-Encoding".equalsIgnoreCase(name) || "Content-Type".equalsIgnoreCase(name) || !a.b(name) || vVar3.a(name) == null) {
                        j.g(name, "name");
                        j.g(value, "value");
                        arrayList.add(name);
                        arrayList.add(o.w0(value).toString());
                    }
                    i16++;
                    size2 = i17;
                    str4 = str2;
                    vVar4 = vVar5;
                }
                String str5 = str4;
                int size3 = vVar3.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    String name2 = vVar3.b(i18);
                    if (!"Content-Length".equalsIgnoreCase(name2) && !"Content-Encoding".equalsIgnoreCase(name2) && !"Content-Type".equalsIgnoreCase(name2) && a.b(name2)) {
                        String value2 = vVar3.j(i18);
                        j.g(name2, "name");
                        j.g(value2, "value");
                        arrayList.add(name2);
                        arrayList.add(o.w0(value2).toString());
                    }
                }
                j0VarE2.f12195f = new v((String[]) arrayList.toArray(new String[0])).i();
                j0VarE2.f12200k = k0VarB.f12215p;
                j0VarE2.f12201l = k0VarB.f12216r;
                k0 k0VarA3 = a.a(k0Var);
                j0.b("cacheResponse", k0VarA3);
                j0VarE2.f12198i = k0VarA3;
                k0 k0VarA4 = a.a(k0VarB);
                j0.b(str5, k0VarA4);
                j0VarE2.f12197h = k0VarA4;
                j0VarE2.a();
                m0 m0Var = k0VarB.f12211g;
                j.d(m0Var);
                m0Var.close();
                j.d(null);
                throw null;
            }
            str = "networkResponse";
            m0 m0Var2 = k0Var.f12211g;
            if (m0Var2 != null) {
                cg.b.d(m0Var2);
            }
        }
        j0 j0VarE3 = k0VarB.e();
        k0 k0VarA5 = a.a(k0Var);
        j0.b("cacheResponse", k0VarA5);
        j0VarE3.f12198i = k0VarA5;
        k0 k0VarA6 = a.a(k0VarB);
        j0.b(str, k0VarA6);
        j0VarE3.f12197h = k0VarA6;
        return j0VarE3.a();
    }
}
