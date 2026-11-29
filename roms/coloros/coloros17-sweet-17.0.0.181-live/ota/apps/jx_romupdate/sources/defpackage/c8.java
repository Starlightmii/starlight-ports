package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c8 {
    public static final byte[] a;
    public static final ThreadLocal b;
    public static final byte[] c;
    public static final ThreadLocal d;

    static {
        char c2 = File.separatorChar;
        a = new byte[0];
        System.lineSeparator();
        ee.b.getClass();
        ee.a.getClass();
        b = ThreadLocal.withInitial(new t6(15));
        c = new byte[CpioConstants.C_ISCHR];
        d = ThreadLocal.withInitial(new t6(16));
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int b(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jC = c(inputStream, outputStream, CpioConstants.C_ISCHR);
        if (jC > 2147483647L) {
            return -1;
        }
        return (int) jC;
    }

    public static long c(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        Objects.requireNonNull(inputStream, "inputStream");
        Objects.requireNonNull(outputStream, "outputStream");
        long j = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (-1 == i2) {
                return j;
            }
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
        }
    }

    public static void d(Reader reader, Writer writer) throws IOException {
        char[] cArr = (char[]) d.get();
        Arrays.fill(cArr, (char) 0);
        while (true) {
            int i = reader.read(cArr);
            if (-1 == i) {
                return;
            } else {
                writer.write(cArr, 0, i);
            }
        }
    }

    public static long e(InputStream inputStream, long j, OutputStream outputStream) throws IOException {
        byte[] bArr = (byte[]) b.get();
        Arrays.fill(bArr, (byte) 0);
        long j2 = 0;
        if (j == 0) {
            return 0L;
        }
        int length = bArr.length;
        int iMin = (j <= 0 || j >= ((long) length)) ? length : (int) j;
        while (iMin > 0) {
            int i = inputStream.read(bArr, 0, iMin);
            if (-1 == i) {
                break;
            }
            outputStream.write(bArr, 0, i);
            j2 += (long) i;
            if (j > 0) {
                iMin = (int) Math.min(j - j2, length);
            }
        }
        return j2;
    }

    public static long f(InputStream inputStream, long j) {
        t6 t6Var = new t6(14);
        if (j < 0) {
            k3.w(a9.c("Skip count must be non-negative, actual: ", j));
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            byte[] bArr = (byte[]) t6Var.get();
            long j3 = inputStream.read(bArr, 0, (int) Math.min(j2, bArr.length));
            if (j3 < 0) {
                break;
            }
            j2 -= j3;
        }
        return j - j2;
    }

    public static byte[] g(InputStream inputStream) {
        int i = ag.f;
        ag agVarB = new zf().get();
        k3 k3Var = new k3();
        l lVar = new l(8);
        lVar.b = agVarB;
        VarHandle.storeStoreFence();
        ve veVar = new ve();
        veVar.a = Integer.MAX_VALUE;
        veVar.b = k3Var;
        veVar.c = lVar;
        VarHandle.storeStoreFence();
        try {
            b(inputStream, veVar);
            byte[] bArrZ = agVarB.z();
            veVar.close();
            return bArrZ;
        } catch (Throwable th) {
            try {
                veVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
