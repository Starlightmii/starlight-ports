package okhttp3.internal.ws;

import ka.f;
import ka.i;
import okhttp3.Headers;
import okhttp3.internal.Util;
import sa.e;
import sa.l;
import sa.m;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocketExtensions {
    public static final Companion Companion = new Companion(null);
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";
    public final Integer clientMaxWindowBits;
    public final boolean clientNoContextTakeover;
    public final boolean perMessageDeflate;
    public final Integer serverMaxWindowBits;
    public final boolean serverNoContextTakeover;
    public final boolean unknownValues;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00bd A[PHI: r7 r9 r11
          0x00bd: PHI (r7v5 java.lang.Integer) = (r7v4 java.lang.Integer), (r7v9 java.lang.Integer) binds: [B:52:0x00e8, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00bd: PHI (r9v8 java.lang.Integer) = (r9v6 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:52:0x00e8, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE]
          0x00bd: PHI (r11v16 boolean) = (r11v10 boolean), (r11v19 boolean) binds: [B:52:0x00e8, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
        public final WebSocketExtensions parse(Headers headers) {
            boolean z10;
            String strTrimSubstring;
            i.e(headers, "responseHeaders");
            int size = headers.size();
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            Integer numA = null;
            Integer numA2 = null;
            for (int i7 = 0; i7 < size; i7++) {
                if (m.D(headers.name(i7), WebSocketExtensions.HEADER_WEB_SOCKET_EXTENSION)) {
                    String strValue = headers.value(i7);
                    int i10 = 0;
                    while (i10 < strValue.length()) {
                        int iDelimiterOffset$default = Util.delimiterOffset$default(strValue, ',', i10, 0, 4, (Object) null);
                        char c5 = ';';
                        int iDelimiterOffset = Util.delimiterOffset(strValue, ';', i10, iDelimiterOffset$default);
                        String strTrimSubstring2 = Util.trimSubstring(strValue, i10, iDelimiterOffset);
                        int i11 = iDelimiterOffset + 1;
                        boolean z15 = true;
                        if (m.D(strTrimSubstring2, "permessage-deflate")) {
                            if (z11) {
                                z14 = true;
                            }
                            i10 = i11;
                            while (i10 < iDelimiterOffset$default) {
                                int iDelimiterOffset2 = Util.delimiterOffset(strValue, c5, i10, iDelimiterOffset$default);
                                int iDelimiterOffset3 = Util.delimiterOffset(strValue, '=', i10, iDelimiterOffset2);
                                String strTrimSubstring3 = Util.trimSubstring(strValue, i10, iDelimiterOffset3);
                                if (iDelimiterOffset3 < iDelimiterOffset2) {
                                    strTrimSubstring = Util.trimSubstring(strValue, iDelimiterOffset3 + 1, iDelimiterOffset2);
                                    i.e(strTrimSubstring, "<this>");
                                    if (strTrimSubstring.length() >= 2 && e.Z(strTrimSubstring, "\"") && m.C(strTrimSubstring, "\"", false)) {
                                        z10 = z15;
                                        strTrimSubstring = strTrimSubstring.substring(z10 ? 1 : 0, strTrimSubstring.length() - 1);
                                        i.d(strTrimSubstring, "substring(...)");
                                    } else {
                                        z10 = z15;
                                    }
                                } else {
                                    z10 = z15;
                                    strTrimSubstring = null;
                                }
                                i10 = iDelimiterOffset2 + 1;
                                if (m.D(strTrimSubstring3, "client_max_window_bits")) {
                                    if (numA != null) {
                                        z14 = z10;
                                    }
                                    numA = strTrimSubstring != null ? l.A(strTrimSubstring) : null;
                                    if (numA == null) {
                                        z14 = z10;
                                        z15 = z14 ? 1 : 0;
                                    } else {
                                        z15 = z10;
                                    }
                                } else if (m.D(strTrimSubstring3, "client_no_context_takeover")) {
                                    if (z12) {
                                        z14 = z10;
                                    }
                                    if (strTrimSubstring != null) {
                                        z14 = z10;
                                    }
                                    z12 = z10;
                                    z15 = z12 ? 1 : 0;
                                } else {
                                    if (m.D(strTrimSubstring3, "server_max_window_bits")) {
                                        if (numA2 != null) {
                                            z14 = z10;
                                        }
                                        numA2 = strTrimSubstring != null ? l.A(strTrimSubstring) : null;
                                        if (numA2 != null) {
                                            z15 = z10;
                                        }
                                    } else if (m.D(strTrimSubstring3, "server_no_context_takeover")) {
                                        if (z13) {
                                            z14 = z10;
                                        }
                                        if (strTrimSubstring != null) {
                                            z14 = z10;
                                        }
                                        z13 = z10;
                                        z15 = z13 ? 1 : 0;
                                    }
                                    z14 = z10;
                                    z15 = z14 ? 1 : 0;
                                }
                                c5 = ';';
                            }
                            z11 = z15 ? 1 : 0;
                        } else {
                            i10 = i11;
                            z14 = true;
                        }
                    }
                }
            }
            return new WebSocketExtensions(z11, numA, z12, numA2, z13, z14);
        }

        private Companion() {
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions webSocketExtensions, boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z10 = webSocketExtensions.perMessageDeflate;
        }
        if ((i7 & 2) != 0) {
            num = webSocketExtensions.clientMaxWindowBits;
        }
        if ((i7 & 4) != 0) {
            z11 = webSocketExtensions.clientNoContextTakeover;
        }
        if ((i7 & 8) != 0) {
            num2 = webSocketExtensions.serverMaxWindowBits;
        }
        if ((i7 & 16) != 0) {
            z12 = webSocketExtensions.serverNoContextTakeover;
        }
        if ((i7 & 32) != 0) {
            z13 = webSocketExtensions.unknownValues;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        return webSocketExtensions.copy(z10, num, z11, num2, z14, z15);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    public final WebSocketExtensions copy(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        return new WebSocketExtensions(z10, num, z11, num2, z12, z13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        return this.perMessageDeflate == webSocketExtensions.perMessageDeflate && i.a(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && i.a(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z10 = this.perMessageDeflate;
        ?? r5 = z10;
        if (z10) {
            r5 = 1;
        }
        int i7 = r5 * 31;
        Integer num = this.clientMaxWindowBits;
        int iHashCode = (i7 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z11 = this.clientNoContextTakeover;
        ?? r10 = z11;
        if (z11) {
            r10 = 1;
        }
        int i10 = (iHashCode + r10) * 31;
        Integer num2 = this.serverMaxWindowBits;
        int iHashCode2 = (i10 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z12 = this.serverNoContextTakeover;
        ?? r11 = z12;
        if (z12) {
            r11 = 1;
        }
        int i11 = (iHashCode2 + r11) * 31;
        boolean z13 = this.unknownValues;
        return i11 + (z13 ? 1 : z13);
    }

    public final boolean noContextTakeover(boolean z10) {
        return z10 ? this.clientNoContextTakeover : this.serverNoContextTakeover;
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }

    public WebSocketExtensions(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        this.perMessageDeflate = z10;
        this.clientMaxWindowBits = num;
        this.clientNoContextTakeover = z11;
        this.serverMaxWindowBits = num2;
        this.serverNoContextTakeover = z12;
        this.unknownValues = z13;
    }

    public /* synthetic */ WebSocketExtensions(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13, int i7, f fVar) {
        this((i7 & 1) != 0 ? false : z10, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? false : z11, (i7 & 8) != 0 ? null : num2, (i7 & 16) != 0 ? false : z12, (i7 & 32) != 0 ? false : z13);
    }
}
