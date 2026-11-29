package defpackage;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.invoke.VarHandle;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.function.IntUnaryOperator;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends w {
    private static final int DEFAULT_MAX_VALUE = Integer.MAX_VALUE;
    private static final OpenOption[] DEFAULT_OPEN_OPTIONS = tb.a;
    private IntUnaryOperator bufferSizeChecker;
    private final IntUnaryOperator defaultSizeChecker;
    private int bufferSize = CpioConstants.C_ISCHR;
    private int bufferSizeDefault = CpioConstants.C_ISCHR;
    private int bufferSizeMax = DEFAULT_MAX_VALUE;
    private Charset charset = Charset.defaultCharset();
    private Charset charsetDefault = Charset.defaultCharset();
    private OpenOption[] openOptions = DEFAULT_OPEN_OPTIONS;

    public z() {
        y yVar = new y(0);
        yVar.b = this;
        VarHandle.storeStoreFence();
        this.defaultSizeChecker = yVar;
        this.bufferSizeChecker = yVar;
    }

    public static void a(z zVar, int i) {
        int i2 = zVar.bufferSizeMax;
        if (i > i2) {
            throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public int getBufferSizeDefault() {
        return this.bufferSizeDefault;
    }

    public CharSequence getCharSequence() {
        return checkOrigin().b(getCharset());
    }

    public Charset getCharset() {
        return this.charset;
    }

    public Charset getCharsetDefault() {
        return this.charsetDefault;
    }

    public InputStream getInputStream() {
        return checkOrigin().c(getOpenOptions());
    }

    public OpenOption[] getOpenOptions() {
        return this.openOptions;
    }

    public OutputStream getOutputStream() {
        return checkOrigin().d(getOpenOptions());
    }

    public Path getPath() {
        return checkOrigin().getPath();
    }

    public Writer getWriter() {
        return checkOrigin().f(getCharset(), getOpenOptions());
    }

    public z setBufferSize(int i) {
        if (i <= 0) {
            i = this.bufferSizeDefault;
        }
        this.bufferSize = this.bufferSizeChecker.applyAsInt(i);
        return (z) asThis();
    }

    public z setBufferSizeChecker(IntUnaryOperator intUnaryOperator) {
        if (intUnaryOperator == null) {
            intUnaryOperator = this.defaultSizeChecker;
        }
        this.bufferSizeChecker = intUnaryOperator;
        return (z) asThis();
    }

    public z setBufferSizeDefault(int i) {
        this.bufferSizeDefault = i;
        return (z) asThis();
    }

    public z setBufferSizeMax(int i) {
        if (i <= 0) {
            i = DEFAULT_MAX_VALUE;
        }
        this.bufferSizeMax = i;
        return (z) asThis();
    }

    public z setCharset(Charset charset) {
        Charset charset2 = this.charsetDefault;
        int i = v4.a;
        if (charset == null) {
            charset = charset2;
        }
        this.charset = charset;
        return (z) asThis();
    }

    public z setCharsetDefault(Charset charset) {
        this.charsetDefault = charset;
        return (z) asThis();
    }

    public z setOpenOptions(OpenOption... openOptionArr) {
        if (openOptionArr == null) {
            openOptionArr = DEFAULT_OPEN_OPTIONS;
        }
        this.openOptions = openOptionArr;
        return (z) asThis();
    }

    public z setCharset(String str) {
        Charset charsetForName = this.charsetDefault;
        int i = v4.a;
        if (str != null) {
            charsetForName = Charset.forName(str);
        }
        return setCharset(charsetForName);
    }

    public z setBufferSize(Integer num) {
        setBufferSize(num != null ? num.intValue() : this.bufferSizeDefault);
        return (z) asThis();
    }
}
