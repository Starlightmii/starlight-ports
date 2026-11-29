package org.apache.commons.io.output;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Objects;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.build.AbstractOrigin;
import org.apache.commons.io.build.AbstractOriginSupplier;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes.dex */
public class LockableFileWriter extends Writer {
    private static final String LCK = ".lck";
    private final File lockFile;
    private final Writer out;

    public static class Builder extends AbstractStreamBuilder<LockableFileWriter, Builder> {
        private boolean append;
        private AbstractOrigin<?, ?> lockDirectory = AbstractOriginSupplier.newFileOrigin(FileUtils.getTempDirectoryPath());

        public Builder() {
            setBufferSizeDefault(1024);
            setBufferSize(1024);
        }

        public Builder setAppend(boolean z10) {
            this.append = z10;
            return this;
        }

        public Builder setLockDirectory(File file) {
            if (file == null) {
                file = FileUtils.getTempDirectory();
            }
            this.lockDirectory = AbstractOriginSupplier.newFileOrigin(file);
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public LockableFileWriter get() {
            return new LockableFileWriter(checkOrigin().getFile(), getCharset(), this.append, this.lockDirectory.getFile().toString());
        }

        public Builder setLockDirectory(String str) {
            if (str == null) {
                str = FileUtils.getTempDirectoryPath();
            }
            this.lockDirectory = AbstractOriginSupplier.newFileOrigin(str);
            return this;
        }
    }

    @Deprecated
    public LockableFileWriter(File file) {
        this(file, false, (String) null);
    }

    public static Builder builder() {
        return new Builder();
    }

    private void createLock() {
        synchronized (LockableFileWriter.class) {
            try {
                if (!this.lockFile.createNewFile()) {
                    throw new IOException("Can't write file, lock " + this.lockFile.getAbsolutePath() + " exists");
                }
                this.lockFile.deleteOnExit();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Writer initWriter(File file, Charset charset, boolean z10) {
        boolean zExists = file.exists();
        try {
            return new OutputStreamWriter(new FileOutputStream(file.getAbsolutePath(), z10), Charsets.toCharset(charset));
        } catch (IOException | RuntimeException e10) {
            FileUtils.deleteQuietly(this.lockFile);
            if (!zExists) {
                FileUtils.deleteQuietly(file);
            }
            throw e10;
        }
    }

    private void testLockDir(File file) throws IOException {
        if (!file.exists()) {
            throw new IOException("Could not find lockDir: " + file.getAbsolutePath());
        }
        if (file.canWrite()) {
            return;
        }
        throw new IOException("Could not write to lockDir: " + file.getAbsolutePath());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.out.close();
        } finally {
            FileUtils.delete(this.lockFile);
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        this.out.write(cArr);
    }

    @Deprecated
    public LockableFileWriter(File file, boolean z10) {
        this(file, z10, (String) null);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i10) throws IOException {
        this.out.write(cArr, i7, i10);
    }

    @Deprecated
    public LockableFileWriter(File file, boolean z10, String str) {
        this(file, Charset.defaultCharset(), z10, str);
    }

    @Override // java.io.Writer
    public void write(int i7) throws IOException {
        this.out.write(i7);
    }

    @Deprecated
    public LockableFileWriter(File file, Charset charset) {
        this(file, charset, false, (String) null);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        this.out.write(str);
    }

    @Deprecated
    public LockableFileWriter(File file, Charset charset, boolean z10, String str) throws IOException {
        Objects.requireNonNull(file, "file");
        File absoluteFile = file.getAbsoluteFile();
        if (absoluteFile.getParentFile() != null) {
            FileUtils.forceMkdir(absoluteFile.getParentFile());
        }
        if (!absoluteFile.isDirectory()) {
            File file2 = new File(str == null ? FileUtils.getTempDirectoryPath() : str);
            FileUtils.forceMkdir(file2);
            testLockDir(file2);
            this.lockFile = new File(file2, absoluteFile.getName() + LCK);
            createLock();
            this.out = initWriter(absoluteFile, charset, z10);
            return;
        }
        throw new IOException("File specified is a directory");
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i10) throws IOException {
        this.out.write(str, i7, i10);
    }

    @Deprecated
    public LockableFileWriter(File file, String str) {
        this(file, str, false, (String) null);
    }

    @Deprecated
    public LockableFileWriter(File file, String str, boolean z10, String str2) {
        this(file, Charsets.toCharset(str), z10, str2);
    }

    @Deprecated
    public LockableFileWriter(String str) {
        this(str, false, (String) null);
    }

    @Deprecated
    public LockableFileWriter(String str, boolean z10) {
        this(str, z10, (String) null);
    }

    @Deprecated
    public LockableFileWriter(String str, boolean z10, String str2) {
        this(new File(str), z10, str2);
    }
}
