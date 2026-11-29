package org.apache.commons.io.input;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.time.Duration;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.ThreadUtils;
import org.apache.commons.io.build.AbstractOrigin;
import org.apache.commons.io.build.AbstractOriginSupplier;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.file.attribute.FileTimes;

/* JADX INFO: loaded from: classes.dex */
public class Tailer implements Runnable, AutoCloseable {
    private static final Charset DEFAULT_CHARSET = Charset.defaultCharset();
    private static final int DEFAULT_DELAY_MILLIS = 1000;
    private static final String RAF_READ_ONLY_MODE = "r";
    private final Charset charset;
    private final Duration delayDuration;
    private final byte[] inbuf;
    private final TailerListener listener;
    private final boolean reOpen;
    private volatile boolean run;
    private final boolean tailAtEnd;
    private final Tailable tailable;

    public static class Builder extends AbstractStreamBuilder<Tailer, Builder> {
        private static final Duration DEFAULT_DELAY_DURATION = Duration.ofMillis(1000);
        private boolean end;
        private boolean reOpen;
        private Tailable tailable;
        private TailerListener tailerListener;
        private Duration delayDuration = DEFAULT_DELAY_DURATION;
        private boolean startThread = true;
        private ExecutorService executorService = Executors.newSingleThreadExecutor(new com.oplus.epona.h(2));

        /* JADX INFO: Access modifiers changed from: private */
        public static Thread newDaemonThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "commons-io-tailer");
            thread.setDaemon(true);
            return thread;
        }

        public Builder setDelayDuration(Duration duration) {
            if (duration == null) {
                duration = DEFAULT_DELAY_DURATION;
            }
            this.delayDuration = duration;
            return this;
        }

        public Builder setExecutorService(ExecutorService executorService) {
            Objects.requireNonNull(executorService, "executorService");
            this.executorService = executorService;
            return this;
        }

        @Override // org.apache.commons.io.build.AbstractOriginSupplier
        public /* bridge */ /* synthetic */ AbstractOriginSupplier setOrigin(AbstractOrigin abstractOrigin) {
            return setOrigin((AbstractOrigin<?, ?>) abstractOrigin);
        }

        public Builder setReOpen(boolean z10) {
            this.reOpen = z10;
            return this;
        }

        public Builder setStartThread(boolean z10) {
            this.startThread = z10;
            return this;
        }

        public Builder setTailFromEnd(boolean z10) {
            this.end = z10;
            return this;
        }

        public Builder setTailable(Tailable tailable) {
            Objects.requireNonNull(tailable, "tailable");
            this.tailable = tailable;
            return this;
        }

        public Builder setTailerListener(TailerListener tailerListener) {
            Objects.requireNonNull(tailerListener, "tailerListener");
            this.tailerListener = tailerListener;
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
        public Tailer get() {
            Tailer tailer = new Tailer(this.tailable, getCharset(), this.tailerListener, this.delayDuration, this.end, this.reOpen, getBufferSize());
            if (this.startThread) {
                this.executorService.submit(tailer);
            }
            return tailer;
        }

        @Override // org.apache.commons.io.build.AbstractOriginSupplier
        public Builder setOrigin(AbstractOrigin<?, ?> abstractOrigin) {
            setTailable(new TailablePath(abstractOrigin.getPath(), new LinkOption[0]));
            return (Builder) super.setOrigin(abstractOrigin);
        }
    }

    public static final class RandomAccessFileBridge implements RandomAccessResourceBridge {
        private final RandomAccessFile randomAccessFile;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.randomAccessFile.close();
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        public long getPointer() {
            return this.randomAccessFile.getFilePointer();
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        public int read(byte[] bArr) {
            return this.randomAccessFile.read(bArr);
        }

        @Override // org.apache.commons.io.input.Tailer.RandomAccessResourceBridge
        public void seek(long j) throws IOException {
            this.randomAccessFile.seek(j);
        }

        private RandomAccessFileBridge(File file, String str) {
            this.randomAccessFile = new RandomAccessFile(file, str);
        }
    }

    public interface RandomAccessResourceBridge extends Closeable {
        long getPointer();

        int read(byte[] bArr);

        void seek(long j);
    }

    public interface Tailable {
        RandomAccessResourceBridge getRandomAccess(String str);

        boolean isNewer(FileTime fileTime);

        FileTime lastModifiedFileTime();

        long size();
    }

    public static final class TailablePath implements Tailable {
        private final LinkOption[] linkOptions;
        private final Path path;

        public Path getPath() {
            return this.path;
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        public RandomAccessResourceBridge getRandomAccess(String str) {
            return new RandomAccessFileBridge(this.path.toFile(), str);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        public boolean isNewer(FileTime fileTime) {
            return PathUtils.isNewer(this.path, fileTime, this.linkOptions);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        public FileTime lastModifiedFileTime() {
            return Files.getLastModifiedTime(this.path, this.linkOptions);
        }

        @Override // org.apache.commons.io.input.Tailer.Tailable
        public long size() {
            return Files.size(this.path);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TailablePath [file=");
            sb.append(this.path);
            sb.append(", linkOptions=");
            return a0.c.q(sb, Arrays.toString(this.linkOptions), "]");
        }

        private TailablePath(Path path, LinkOption... linkOptionArr) {
            Objects.requireNonNull(path, "path");
            this.path = path;
            this.linkOptions = linkOptionArr;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, Charset charset, TailerListener tailerListener, long j, boolean z10, boolean z11, int i7) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setCharset(charset).setDelayDuration(Duration.ofMillis(j)).setTailFromEnd(z10).setReOpen(z11).setBufferSize(i7).get();
    }

    private long readLines(RandomAccessResourceBridge randomAccessResourceBridge) throws IOException {
        int i7;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(64);
        try {
            long pointer = randomAccessResourceBridge.getPointer();
            long pointer2 = pointer;
            boolean z10 = false;
            while (getRun() && (i7 = randomAccessResourceBridge.read(this.inbuf)) != -1) {
                for (int i10 = 0; i10 < i7; i10++) {
                    byte b10 = this.inbuf[i10];
                    if (b10 == 10) {
                        this.listener.handle(new String(byteArrayOutputStream.toByteArray(), this.charset));
                        byteArrayOutputStream.reset();
                        pointer = ((long) i10) + pointer2 + 1;
                        z10 = false;
                    } else if (b10 != 13) {
                        if (z10) {
                            this.listener.handle(new String(byteArrayOutputStream.toByteArray(), this.charset));
                            byteArrayOutputStream.reset();
                            pointer = ((long) i10) + pointer2 + 1;
                            z10 = false;
                        }
                        byteArrayOutputStream.write(b10);
                    } else {
                        if (z10) {
                            byteArrayOutputStream.write(13);
                        }
                        z10 = true;
                    }
                }
                pointer2 = randomAccessResourceBridge.getPointer();
            }
            randomAccessResourceBridge.seek(pointer);
            TailerListener tailerListener = this.listener;
            if (tailerListener instanceof TailerListenerAdapter) {
                ((TailerListenerAdapter) tailerListener).endOfFileReached();
            }
            byteArrayOutputStream.close();
            return pointer;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.run = false;
    }

    @Deprecated
    public long getDelay() {
        return this.delayDuration.toMillis();
    }

    public Duration getDelayDuration() {
        return this.delayDuration;
    }

    public File getFile() {
        Tailable tailable = this.tailable;
        if (tailable instanceof TailablePath) {
            return ((TailablePath) tailable).getPath().toFile();
        }
        throw new IllegalStateException("Cannot extract java.io.File from ".concat(this.tailable.getClass().getName()));
    }

    public boolean getRun() {
        return this.run;
    }

    public Tailable getTailable() {
        return this.tailable;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        RandomAccessResourceBridge randomAccess;
        RandomAccessResourceBridge randomAccess2 = null;
        try {
            try {
                FileTime fileTimeLastModifiedFileTime = FileTimes.EPOCH;
                long lines = 0;
                while (getRun() && randomAccess2 == null) {
                    try {
                        randomAccess2 = this.tailable.getRandomAccess(RAF_READ_ONLY_MODE);
                    } catch (FileNotFoundException unused) {
                        this.listener.fileNotFound();
                    }
                    if (randomAccess2 == null) {
                        ThreadUtils.sleep(this.delayDuration);
                    } else {
                        lines = this.tailAtEnd ? this.tailable.size() : 0L;
                        fileTimeLastModifiedFileTime = this.tailable.lastModifiedFileTime();
                        randomAccess2.seek(lines);
                    }
                }
                while (getRun()) {
                    boolean zIsNewer = this.tailable.isNewer(fileTimeLastModifiedFileTime);
                    long size = this.tailable.size();
                    if (size < lines) {
                        this.listener.fileRotated();
                        try {
                            randomAccess = this.tailable.getRandomAccess(RAF_READ_ONLY_MODE);
                            try {
                                try {
                                    readLines(randomAccess2);
                                } catch (Throwable th) {
                                    th = th;
                                    if (randomAccess2 != null) {
                                        try {
                                            randomAccess2.close();
                                        } catch (Throwable th2) {
                                            try {
                                                th.addSuppressed(th2);
                                            } catch (FileNotFoundException unused2) {
                                                randomAccess2 = randomAccess;
                                                this.listener.fileNotFound();
                                                ThreadUtils.sleep(this.delayDuration);
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e10) {
                                this.listener.handle(e10);
                            }
                            if (randomAccess2 != null) {
                                try {
                                    try {
                                        randomAccess2.close();
                                    } catch (FileNotFoundException unused3) {
                                        lines = 0;
                                        randomAccess2 = randomAccess;
                                        this.listener.fileNotFound();
                                        ThreadUtils.sleep(this.delayDuration);
                                    }
                                } catch (InterruptedException e11) {
                                    e = e11;
                                    randomAccess2 = randomAccess;
                                    Thread.currentThread().interrupt();
                                    this.listener.handle(e);
                                    try {
                                        IOUtils.close(randomAccess2);
                                    } catch (IOException e12) {
                                        e = e12;
                                        this.listener.handle(e);
                                    }
                                    close();
                                } catch (Exception e13) {
                                    e = e13;
                                    randomAccess2 = randomAccess;
                                    this.listener.handle(e);
                                    try {
                                        IOUtils.close(randomAccess2);
                                    } catch (IOException e14) {
                                        e = e14;
                                        this.listener.handle(e);
                                    }
                                    close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    randomAccess2 = randomAccess;
                                    try {
                                        IOUtils.close(randomAccess2);
                                    } catch (IOException e15) {
                                        this.listener.handle(e15);
                                    }
                                    close();
                                    throw th;
                                }
                            }
                            lines = 0;
                            randomAccess2 = randomAccess;
                        } catch (Throwable th4) {
                            th = th4;
                            randomAccess = randomAccess2;
                        }
                    } else {
                        if (size > lines) {
                            lines = readLines(randomAccess2);
                            fileTimeLastModifiedFileTime = this.tailable.lastModifiedFileTime();
                        } else if (zIsNewer) {
                            randomAccess2.seek(0L);
                            lines = readLines(randomAccess2);
                            fileTimeLastModifiedFileTime = this.tailable.lastModifiedFileTime();
                        }
                        if (this.reOpen && randomAccess2 != null) {
                            randomAccess2.close();
                        }
                        ThreadUtils.sleep(this.delayDuration);
                        if (getRun() && this.reOpen) {
                            randomAccess2 = this.tailable.getRandomAccess(RAF_READ_ONLY_MODE);
                            randomAccess2.seek(lines);
                        }
                    }
                }
                try {
                    IOUtils.close(randomAccess2);
                } catch (IOException e16) {
                    e = e16;
                    this.listener.handle(e);
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (InterruptedException e17) {
            e = e17;
        } catch (Exception e18) {
            e = e18;
        }
        close();
    }

    @Deprecated
    public void stop() {
        close();
    }

    @Deprecated
    public Tailer(File file, Charset charset, TailerListener tailerListener, long j, boolean z10, boolean z11, int i7) {
        this(new TailablePath(file.toPath(), new LinkOption[0]), charset, tailerListener, Duration.ofMillis(j), z10, z11, i7);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener) {
        this(file, tailerListener, 1000L);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener, long j) {
        this(file, tailerListener, j, false);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener, long j, boolean z10) {
        this(file, tailerListener, j, z10, 8192);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener, long j, boolean z10, boolean z11) {
        this(file, tailerListener, j, z10, z11, 8192);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener, long j, boolean z10, boolean z11, int i7) {
        this(file, DEFAULT_CHARSET, tailerListener, j, z10, z11, i7);
    }

    @Deprecated
    public Tailer(File file, TailerListener tailerListener, long j, boolean z10, int i7) {
        this(file, tailerListener, j, z10, false, i7);
    }

    private Tailer(Tailable tailable, Charset charset, TailerListener tailerListener, Duration duration, boolean z10, boolean z11, int i7) {
        this.run = true;
        Objects.requireNonNull(tailable, "tailable");
        this.tailable = tailable;
        Objects.requireNonNull(tailerListener, "listener");
        this.listener = tailerListener;
        this.delayDuration = duration;
        this.tailAtEnd = z10;
        this.inbuf = IOUtils.byteArray(i7);
        tailerListener.init(this);
        this.reOpen = z11;
        this.charset = charset;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener, long j) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setDelayDuration(Duration.ofMillis(j)).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener, long j, boolean z10) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setDelayDuration(Duration.ofMillis(j)).setTailFromEnd(z10).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener, long j, boolean z10, boolean z11) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setDelayDuration(Duration.ofMillis(j)).setTailFromEnd(z10).setReOpen(z11).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener, long j, boolean z10, boolean z11, int i7) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setDelayDuration(Duration.ofMillis(j)).setTailFromEnd(z10).setReOpen(z11).setBufferSize(i7).get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static Tailer create(File file, TailerListener tailerListener, long j, boolean z10, int i7) {
        return ((Builder) builder().setFile(file)).setTailerListener(tailerListener).setDelayDuration(Duration.ofMillis(j)).setTailFromEnd(z10).setBufferSize(i7).get();
    }
}
