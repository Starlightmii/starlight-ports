package org.apache.commons.compress.archivers.examples;

import defpackage.c8;
import defpackage.d5;
import defpackage.gb;
import defpackage.k3;
import defpackage.l;
import defpackage.n6;
import defpackage.o6;
import defpackage.p6;
import defpackage.q6;
import defpackage.r6;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Objects;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveInputStream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Expander {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArchiveEntry lambda$expand$0(ArchiveInputStream archiveInputStream) {
        ArchiveEntry nextEntry = archiveInputStream.getNextEntry();
        while (nextEntry != null && !archiveInputStream.canReadEntryData(nextEntry)) {
            nextEntry = archiveInputStream.getNextEntry();
        }
        return nextEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$expand$2(SevenZFile sevenZFile, SevenZArchiveEntry sevenZArchiveEntry, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[CpioConstants.C_ISCHR];
        while (true) {
            int i = sevenZFile.read(bArr);
            if (-1 == i) {
                return;
            }
            if (outputStream != null) {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TarArchiveEntry lambda$expand$3(Iterator it) {
        if (it.hasNext()) {
            return (TarArchiveEntry) it.next();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$expand$4(TarFile tarFile, TarArchiveEntry tarArchiveEntry, OutputStream outputStream) throws IOException {
        InputStream inputStream = tarFile.getInputStream(tarArchiveEntry);
        try {
            c8.b(inputStream, outputStream);
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x000f, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ org.apache.commons.compress.archivers.zip.ZipArchiveEntry lambda$expand$5(java.util.Enumeration r3, org.apache.commons.compress.archivers.zip.ZipFile r4) {
        /*
            boolean r0 = r3.hasMoreElements()
            r1 = 0
            if (r0 == 0) goto Le
            java.lang.Object r0 = r3.nextElement()
            org.apache.commons.compress.archivers.zip.ZipArchiveEntry r0 = (org.apache.commons.compress.archivers.zip.ZipArchiveEntry) r0
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L24
            boolean r2 = r4.canReadEntryData(r0)
            if (r2 != 0) goto L24
            boolean r0 = r3.hasMoreElements()
            if (r0 == 0) goto Le
            java.lang.Object r0 = r3.nextElement()
            org.apache.commons.compress.archivers.zip.ZipArchiveEntry r0 = (org.apache.commons.compress.archivers.zip.ZipArchiveEntry) r0
            goto Lf
        L24:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.compress.archivers.examples.Expander.lambda$expand$5(java.util.Enumeration, org.apache.commons.compress.archivers.zip.ZipFile):org.apache.commons.compress.archivers.zip.ZipArchiveEntry");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$expand$6(ZipFile zipFile, ZipArchiveEntry zipArchiveEntry, OutputStream outputStream) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipArchiveEntry);
        try {
            c8.b(inputStream, outputStream);
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private boolean prefersSeekableByteChannel(String str) {
        return ArchiveStreamFactory.TAR.equalsIgnoreCase(str) || ArchiveStreamFactory.ZIP.equalsIgnoreCase(str) || ArchiveStreamFactory.SEVEN_Z.equalsIgnoreCase(str);
    }

    private Path toPath(File file) {
        if (file != null) {
            return file.toPath();
        }
        return null;
    }

    public void expand(String str, SeekableByteChannel seekableByteChannel, Path path, CloseableConsumer closeableConsumer) {
        d5 d5Var = new d5(closeableConsumer);
        try {
            if (!prefersSeekableByteChannel(str)) {
                expand(str, (InputStream) d5Var.track(Channels.newInputStream(seekableByteChannel)), path, CloseableConsumer.NULL_CONSUMER);
            } else if (ArchiveStreamFactory.TAR.equalsIgnoreCase(str)) {
                expand((TarFile) d5Var.track(new TarFile(seekableByteChannel)), path);
            } else if (ArchiveStreamFactory.ZIP.equalsIgnoreCase(str)) {
                expand((ZipFile) d5Var.track(ZipFile.builder().setSeekableByteChannel(seekableByteChannel).get()), path);
            } else {
                if (!ArchiveStreamFactory.SEVEN_Z.equalsIgnoreCase(str)) {
                    throw new ArchiveException("Don't know how to handle format " + str);
                }
                expand((SevenZFile) d5Var.track(SevenZFile.builder().setSeekableByteChannel(seekableByteChannel).get()), path);
            }
            d5Var.close();
        } catch (Throwable th) {
            try {
                d5Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void expand(ArchiveInputStream<?> archiveInputStream, File file) throws IOException {
        expand(archiveInputStream, toPath(file));
    }

    public void expand(ArchiveInputStream<?> archiveInputStream, Path path) throws IOException {
        o6 o6Var = new o6();
        o6Var.a = archiveInputStream;
        VarHandle.storeStoreFence();
        o6 o6Var2 = new o6();
        o6Var2.a = archiveInputStream;
        VarHandle.storeStoreFence();
        expand(o6Var, o6Var2, path);
    }

    public void expand(File file, File file2) throws IOException {
        expand(file.toPath(), toPath(file2));
    }

    @Deprecated
    public void expand(InputStream inputStream, File file) {
        expand(inputStream, file, CloseableConsumer.NULL_CONSUMER);
    }

    public void expand(InputStream inputStream, File file, CloseableConsumer closeableConsumer) {
        d5 d5Var = new d5(closeableConsumer);
        try {
            expand((ArchiveInputStream<?>) d5Var.track(ArchiveStreamFactory.DEFAULT.createArchiveInputStream(inputStream)), file);
            d5Var.close();
        } catch (Throwable th) {
            try {
                d5Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void expand(Path path, Path path2) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path, new OpenOption[0]));
        try {
            expand(ArchiveStreamFactory.detect(bufferedInputStream), path, path2);
            bufferedInputStream.close();
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void expand(SevenZFile sevenZFile, File file) throws IOException {
        expand(sevenZFile, toPath(file));
    }

    public void expand(SevenZFile sevenZFile, Path path) throws IOException {
        Objects.requireNonNull(sevenZFile);
        n6 n6Var = new n6();
        n6Var.a = sevenZFile;
        VarHandle.storeStoreFence();
        n6 n6Var2 = new n6();
        n6Var2.a = sevenZFile;
        VarHandle.storeStoreFence();
        expand(n6Var, n6Var2, path);
    }

    public void expand(String str, File file, File file2) throws IOException {
        expand(str, file.toPath(), toPath(file2));
    }

    @Deprecated
    public void expand(String str, InputStream inputStream, File file) {
        expand(str, inputStream, file, CloseableConsumer.NULL_CONSUMER);
    }

    public void expand(String str, InputStream inputStream, File file, CloseableConsumer closeableConsumer) {
        expand(str, inputStream, toPath(file), closeableConsumer);
    }

    public void expand(String str, InputStream inputStream, Path path, CloseableConsumer closeableConsumer) {
        d5 d5Var = new d5(closeableConsumer);
        try {
            expand((ArchiveInputStream<?>) d5Var.track(ArchiveStreamFactory.DEFAULT.createArchiveInputStream(str, inputStream)), path);
            d5Var.close();
        } catch (Throwable th) {
            try {
                d5Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void expand(String str, Path path, Path path2) throws IOException {
        if (prefersSeekableByteChannel(str)) {
            FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.READ);
            try {
                expand(str, fileChannelOpen, path2, CloseableConsumer.CLOSING_CONSUMER);
                if (fileChannelOpen != null) {
                    fileChannelOpen.close();
                    return;
                }
                return;
            } catch (Throwable th) {
                if (fileChannelOpen != null) {
                    try {
                        fileChannelOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path, new OpenOption[0]));
        try {
            expand(str, bufferedInputStream, path2, CloseableConsumer.CLOSING_CONSUMER);
            bufferedInputStream.close();
        } catch (Throwable th3) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Deprecated
    public void expand(String str, SeekableByteChannel seekableByteChannel, File file) {
        expand(str, seekableByteChannel, file, CloseableConsumer.NULL_CONSUMER);
    }

    public void expand(String str, SeekableByteChannel seekableByteChannel, File file, CloseableConsumer closeableConsumer) {
        expand(str, seekableByteChannel, toPath(file), closeableConsumer);
    }

    private <T extends ArchiveEntry> void expand(r6 r6Var, q6 q6Var, Path path) throws IOException {
        boolean z = path == null;
        Path pathNormalize = z ? null : path.normalize();
        ArchiveEntry archiveEntry = r6Var.get();
        while (archiveEntry != null) {
            Path pathResolveIn = z ? null : archiveEntry.resolveIn(pathNormalize);
            if (archiveEntry.isDirectory()) {
                if (!z && !Files.isDirectory(pathResolveIn, new LinkOption[0]) && Files.createDirectories(pathResolveIn, new FileAttribute[0]) == null) {
                    k3.v(pathResolveIn, "Failed to create directory ");
                    return;
                }
            } else {
                Path parent = z ? null : pathResolveIn.getParent();
                if (!z && !Files.isDirectory(parent, new LinkOption[0]) && Files.createDirectories(parent, new FileAttribute[0]) == null) {
                    k3.v(parent, "Failed to create directory ");
                    return;
                }
                if (z) {
                    q6Var.accept(archiveEntry, gb.a);
                } else {
                    OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathResolveIn, new OpenOption[0]);
                    try {
                        q6Var.accept(archiveEntry, outputStreamNewOutputStream);
                        if (outputStreamNewOutputStream != null) {
                            outputStreamNewOutputStream.close();
                        }
                    } catch (Throwable th) {
                        if (outputStreamNewOutputStream != null) {
                            try {
                                outputStreamNewOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
            }
            archiveEntry = r6Var.get();
        }
    }

    public void expand(TarFile tarFile, File file) throws IOException {
        expand(tarFile, toPath(file));
    }

    public void expand(TarFile tarFile, Path path) throws IOException {
        Iterator<TarArchiveEntry> it = tarFile.getEntries().iterator();
        l lVar = new l(3);
        lVar.b = it;
        VarHandle.storeStoreFence();
        l lVar2 = new l(4);
        lVar2.b = tarFile;
        VarHandle.storeStoreFence();
        expand(lVar, lVar2, path);
    }

    public void expand(ZipFile zipFile, File file) throws IOException {
        expand(zipFile, toPath(file));
    }

    public void expand(ZipFile zipFile, Path path) throws IOException {
        Enumeration<ZipArchiveEntry> entries = zipFile.getEntries();
        p6 p6Var = new p6();
        p6Var.a = entries;
        p6Var.b = zipFile;
        VarHandle.storeStoreFence();
        l lVar = new l(5);
        lVar.b = zipFile;
        VarHandle.storeStoreFence();
        expand(p6Var, lVar, path);
    }
}
