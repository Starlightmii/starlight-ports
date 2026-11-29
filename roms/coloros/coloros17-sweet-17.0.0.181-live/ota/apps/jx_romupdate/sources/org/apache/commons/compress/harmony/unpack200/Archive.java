package org.apache.commons.compress.harmony.unpack200;

import defpackage.c8;
import defpackage.k4;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Archive {
    private static final int[] MAGIC = {202, 254, 208, 13};
    private boolean deflateHint;
    private final Path inputPath;
    private final long inputSize;
    private k4 inputStream;
    private FileOutputStream logFile;
    private int logLevel = 1;
    private String outputFileName;
    private final JarOutputStream outputStream;
    private boolean overrideDeflateHint;
    private boolean removePackFile;

    public Archive(String str, String str2) throws IOException {
        Path path = Paths.get(str, new String[0]);
        this.inputPath = path;
        long size = Files.size(path);
        this.inputSize = size;
        this.inputStream = new k4(Files.newInputStream(path, new OpenOption[0]), size);
        this.outputStream = new JarOutputStream(new BufferedOutputStream(new FileOutputStream(str2)));
        this.outputFileName = str2;
    }

    private boolean available(InputStream inputStream) throws IOException {
        inputStream.mark(1);
        int i = inputStream.read();
        inputStream.reset();
        return i != -1;
    }

    public void setDeflateHint(boolean z) {
        this.overrideDeflateHint = true;
        this.deflateHint = z;
    }

    public void setLogFile(String str) {
        this.logFile = new FileOutputStream(str);
    }

    public void setQuiet(boolean z) {
        if (z || this.logLevel == 0) {
            this.logLevel = 0;
        }
    }

    public void setRemovePackFile(boolean z) {
        this.removePackFile = z;
    }

    public void setVerbose(boolean z) {
        if (z) {
            this.logLevel = 2;
        } else if (this.logLevel == 2) {
            this.logLevel = 1;
        }
    }

    public void unpack() {
        Path path;
        JarOutputStream jarOutputStream;
        this.outputStream.setComment("PACK200");
        try {
            if (!this.inputStream.markSupported()) {
                k4 k4Var = new k4(new BufferedInputStream(this.inputStream));
                this.inputStream = k4Var;
                if (!k4Var.markSupported()) {
                    throw new IllegalStateException();
                }
            }
            this.inputStream.mark(2);
            int i = (this.inputStream.read() & 255) | ((this.inputStream.read() & 255) << 8);
            k4 k4Var2 = this.inputStream;
            if (i == 35615) {
                k4Var2.reset();
                this.inputStream = new k4(new BufferedInputStream(new GZIPInputStream(this.inputStream)));
            } else {
                k4Var2.reset();
            }
            k4 k4Var3 = this.inputStream;
            int[] iArr = MAGIC;
            k4Var3.mark(iArr.length);
            int length = iArr.length;
            int[] iArr2 = new int[length];
            for (int i2 = 0; i2 < length; i2++) {
                iArr2[i2] = this.inputStream.read();
            }
            int i3 = 0;
            boolean z = false;
            while (true) {
                int[] iArr3 = MAGIC;
                if (i3 >= iArr3.length) {
                    break;
                }
                if (iArr2[i3] != iArr3[i3]) {
                    z = true;
                }
                i3++;
            }
            this.inputStream.reset();
            if (z) {
                JarInputStream jarInputStream = new JarInputStream(this.inputStream);
                while (true) {
                    JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
                    if (nextJarEntry == null) {
                        break;
                    }
                    this.outputStream.putNextEntry(nextJarEntry);
                    byte[] bArr = new byte[16384];
                    int i4 = jarInputStream.read(bArr);
                    while (true) {
                        jarOutputStream = this.outputStream;
                        if (i4 != -1) {
                            jarOutputStream.write(bArr, 0, i4);
                            i4 = jarInputStream.read(bArr);
                        }
                    }
                    jarOutputStream.closeEntry();
                }
            } else {
                int i5 = 0;
                while (available(this.inputStream)) {
                    i5++;
                    Segment segment = new Segment();
                    segment.setLogLevel(this.logLevel);
                    OutputStream outputStream = this.logFile;
                    if (outputStream == null) {
                        outputStream = System.out;
                    }
                    segment.setLogStream(outputStream);
                    segment.setPreRead(false);
                    if (i5 == 1) {
                        segment.log(2, "Unpacking from " + this.inputPath + " to " + this.outputFileName);
                    }
                    segment.log(2, "Reading segment " + i5);
                    if (this.overrideDeflateHint) {
                        segment.overrideDeflateHint(this.deflateHint);
                    }
                    segment.unpack(this.inputStream, this.outputStream);
                    this.outputStream.flush();
                }
            }
            c8.a(this.inputStream);
            c8.a(this.outputStream);
            c8.a(this.logFile);
            if (!this.removePackFile || (path = this.inputPath) == null) {
                return;
            }
            Files.delete(path);
        } catch (Throwable th) {
            c8.a(this.inputStream);
            c8.a(this.outputStream);
            c8.a(this.logFile);
            throw th;
        }
    }

    public void setLogFile(String str, boolean z) {
        this.logFile = new FileOutputStream(str, z);
    }

    public Archive(InputStream inputStream, JarOutputStream jarOutputStream) {
        this.inputStream = Pack200UnpackerAdapter.newBoundedInputStream(inputStream);
        this.outputStream = jarOutputStream;
        if (inputStream instanceof FileInputStream) {
            this.inputPath = Paths.get(Pack200UnpackerAdapter.readPath((FileInputStream) inputStream), new String[0]);
        } else {
            this.inputPath = null;
        }
        this.inputSize = -1L;
    }
}
