package gg;

import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteString f9261a = ByteString.INSTANCE.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f9262b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] c = new String[64];
    public static final String[] d;

    static {
        String[] strArr = new String[256];
        for (int i9 = 0; i9 < 256; i9++) {
            String binaryString = Integer.toBinaryString(i9);
            kotlin.jvm.internal.j.f(binaryString, "toBinaryString(it)");
            strArr[i9] = kotlin.text.v.R(cg.b.j("%8s", binaryString), ' ', '0');
        }
        d = strArr;
        String[] strArr2 = c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i10 = iArr[0];
        strArr2[i10 | 8] = androidx.view.e.p(new StringBuilder(), strArr2[i10], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            int i13 = iArr[0];
            String[] strArr3 = c;
            int i14 = i13 | i12;
            strArr3[i14] = strArr3[i13] + '|' + strArr3[i12];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i13]);
            sb2.append('|');
            strArr3[i14 | 8] = androidx.view.e.p(sb2, strArr3[i12], "|PADDED");
        }
        int length = c.length;
        for (int i15 = 0; i15 < length; i15++) {
            String[] strArr4 = c;
            if (strArr4[i15] == null) {
                strArr4[i15] = d[i15];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    public static String a(int i9, int i10, int i11, int i12, boolean z10) {
        String strS;
        String str;
        String[] strArr = f9262b;
        String strJ = i11 < strArr.length ? strArr[i11] : cg.b.j("0x%02x", Integer.valueOf(i11));
        if (i12 == 0) {
            strS = "";
        } else {
            String[] strArr2 = d;
            if (i11 == 2 || i11 == 3) {
                strS = strArr2[i12];
            } else if (i11 == 4 || i11 == 6) {
                strS = i12 == 1 ? "ACK" : strArr2[i12];
            } else if (i11 == 7 || i11 == 8) {
                strS = strArr2[i12];
            } else {
                String[] strArr3 = c;
                if (i12 < strArr3.length) {
                    str = strArr3[i12];
                    kotlin.jvm.internal.j.d(str);
                } else {
                    str = strArr2[i12];
                }
                if (i11 != 5 || (i12 & 4) == 0) {
                    strS = (i11 != 0 || (i12 & 32) == 0) ? str : kotlin.text.v.S(str, "PRIORITY", "COMPRESSED");
                } else {
                    strS = kotlin.text.v.S(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return cg.b.j("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i9), Integer.valueOf(i10), strJ, strS);
    }
}
