package okhttp3.internal.http2;

import a0.c;
import ka.i;
import okhttp3.internal.Util;
import okio.ByteString;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import sa.m;

/* JADX INFO: loaded from: classes.dex */
public final class Http2 {
    private static final String[] BINARY;
    public static final int FLAG_ACK = 1;
    public static final int FLAG_COMPRESSED = 32;
    public static final int FLAG_END_HEADERS = 4;
    public static final int FLAG_END_PUSH_PROMISE = 4;
    public static final int FLAG_END_STREAM = 1;
    public static final int FLAG_NONE = 0;
    public static final int FLAG_PADDED = 8;
    public static final int FLAG_PRIORITY = 32;
    public static final int INITIAL_MAX_FRAME_SIZE = 16384;
    public static final int TYPE_CONTINUATION = 9;
    public static final int TYPE_DATA = 0;
    public static final int TYPE_GOAWAY = 7;
    public static final int TYPE_HEADERS = 1;
    public static final int TYPE_PING = 6;
    public static final int TYPE_PRIORITY = 2;
    public static final int TYPE_PUSH_PROMISE = 5;
    public static final int TYPE_RST_STREAM = 3;
    public static final int TYPE_SETTINGS = 4;
    public static final int TYPE_WINDOW_UPDATE = 8;
    public static final Http2 INSTANCE = new Http2();
    public static final ByteString CONNECTION_PREFACE = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] FRAME_NAMES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static final String[] FLAGS = new String[64];

    static {
        String[] strArr = new String[CpioConstants.C_IRUSR];
        for (int i7 = 0; i7 < 256; i7++) {
            String binaryString = Integer.toBinaryString(i7);
            i.d(binaryString, "toBinaryString(it)");
            strArr[i7] = m.G(Util.format("%8s", binaryString), ' ', '0');
        }
        BINARY = strArr;
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i10 = iArr[0];
        strArr2[i10 | 8] = c.q(new StringBuilder(), strArr2[i10], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr2[i11];
            int i13 = iArr[0];
            String[] strArr3 = FLAGS;
            int i14 = i13 | i12;
            strArr3[i14] = strArr3[i13] + '|' + strArr3[i12];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i13]);
            sb.append('|');
            strArr3[i14 | 8] = c.q(sb, strArr3[i12], "|PADDED");
        }
        int length = FLAGS.length;
        for (int i15 = 0; i15 < length; i15++) {
            String[] strArr4 = FLAGS;
            if (strArr4[i15] == null) {
                strArr4[i15] = BINARY[i15];
            }
        }
    }

    private Http2() {
    }

    public final String formatFlags(int i7, int i10) {
        String str;
        if (i10 == 0) {
            return "";
        }
        if (i7 != 2 && i7 != 3) {
            if (i7 == 4 || i7 == 6) {
                return i10 == 1 ? "ACK" : BINARY[i10];
            }
            if (i7 != 7 && i7 != 8) {
                String[] strArr = FLAGS;
                if (i10 < strArr.length) {
                    str = strArr[i10];
                    i.b(str);
                } else {
                    str = BINARY[i10];
                }
                if (i7 != 5 || (i10 & 4) == 0) {
                    return (i7 != 0 || (i10 & 32) == 0) ? str : m.H(str, "PRIORITY", "COMPRESSED");
                }
                return m.H(str, "HEADERS", "PUSH_PROMISE");
            }
        }
        return BINARY[i10];
    }

    public final String formattedType$okhttp(int i7) {
        String[] strArr = FRAME_NAMES;
        return i7 < strArr.length ? strArr[i7] : Util.format("0x%02x", Integer.valueOf(i7));
    }

    public final String frameLog(boolean z10, int i7, int i10, int i11, int i12) {
        return Util.format("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i7), Integer.valueOf(i10), formattedType$okhttp(i11), formatFlags(i11, i12));
    }
}
