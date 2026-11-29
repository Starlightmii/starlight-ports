package org.apache.commons.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Objects;
import org.apache.commons.io.output.CloseShieldOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class HexDump {

    @Deprecated
    public static final String EOL = System.lineSeparator();
    private static final char[] HEX_CODES = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final int[] SHIFTS = {28, 24, 20, 16, 12, 8, 4, 0};

    public static void dump(byte[] bArr, Appendable appendable) throws IOException {
        dump(bArr, 0L, appendable, 0, bArr.length);
    }

    public static void dump(byte[] bArr, long j, Appendable appendable, int i7, int i10) throws IOException {
        int i11;
        Objects.requireNonNull(appendable, "appendable");
        if (i7 < 0 || i7 >= bArr.length) {
            StringBuilder sbS = a0.c.s("illegal index: ", i7, " into array of length ");
            sbS.append(bArr.length);
            throw new ArrayIndexOutOfBoundsException(sbS.toString());
        }
        long j3 = j + ((long) i7);
        StringBuilder sb = new StringBuilder(74);
        if (i10 < 0 || (i11 = i7 + i10) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException(String.format("Range [%s, %<s + %s) out of bounds for length %s", Integer.valueOf(i7), Integer.valueOf(i10), Integer.valueOf(bArr.length)));
        }
        while (i7 < i11) {
            int i12 = i11 - i7;
            if (i12 > 16) {
                i12 = 16;
            }
            dump(sb, j3).append(' ');
            for (int i13 = 0; i13 < 16; i13++) {
                if (i13 < i12) {
                    dump(sb, bArr[i13 + i7]);
                } else {
                    sb.append("  ");
                }
                sb.append(' ');
            }
            for (int i14 = 0; i14 < i12; i14++) {
                byte b10 = bArr[i14 + i7];
                if (b10 < 32 || b10 >= 127) {
                    sb.append('.');
                } else {
                    sb.append((char) b10);
                }
            }
            sb.append(System.lineSeparator());
            appendable.append(sb);
            sb.setLength(0);
            j3 += (long) i12;
            i7 += 16;
        }
    }

    public static void dump(byte[] bArr, long j, OutputStream outputStream, int i7) throws IOException {
        Objects.requireNonNull(outputStream, "stream");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(CloseShieldOutputStream.wrap(outputStream), Charset.defaultCharset());
        try {
            dump(bArr, j, outputStreamWriter, i7, bArr.length - i7);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    private static StringBuilder dump(StringBuilder sb, byte b10) {
        for (int i7 = 0; i7 < 2; i7++) {
            sb.append(HEX_CODES[(b10 >> SHIFTS[i7 + 6]) & 15]);
        }
        return sb;
    }

    private static StringBuilder dump(StringBuilder sb, long j) {
        for (int i7 = 0; i7 < 8; i7++) {
            sb.append(HEX_CODES[((int) (j >> SHIFTS[i7])) & 15]);
        }
        return sb;
    }
}
