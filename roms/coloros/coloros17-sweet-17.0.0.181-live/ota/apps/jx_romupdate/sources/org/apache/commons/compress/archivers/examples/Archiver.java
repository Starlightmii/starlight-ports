package org.apache.commons.compress.archivers.examples;

import defpackage.d5;
import defpackage.k3;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.EnumSet;
import java.util.Objects;
import org.apache.commons.compress.archivers.ArchiveException;
import org.apache.commons.compress.archivers.ArchiveOutputStream;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.compress.archivers.sevenz.SevenZOutputFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;
import org.apache.commons.compress.utils.IOUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Archiver {
    public static final EnumSet<FileVisitOption> EMPTY_FileVisitOption = EnumSet.noneOf(FileVisitOption.class);

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public class a extends b {
        final /* synthetic */ Path val$directory;
        final /* synthetic */ SevenZOutputFile val$target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArchiveOutputStream archiveOutputStream, Path path, LinkOption[] linkOptionArr, Path path2, SevenZOutputFile sevenZOutputFile) {
            super(archiveOutputStream, path, linkOptionArr, null);
            this.val$directory = path2;
            this.val$target = sevenZOutputFile;
        }

        @Override // org.apache.commons.compress.archivers.examples.Archiver.b
        public FileVisitResult visit(Path path, BasicFileAttributes basicFileAttributes, boolean z) throws IOException {
            Objects.requireNonNull(path);
            Objects.requireNonNull(basicFileAttributes);
            String strReplace = this.val$directory.relativize(path).toString().replace('\\', '/');
            if (!strReplace.isEmpty()) {
                SevenZOutputFile sevenZOutputFile = this.val$target;
                if (!z && !strReplace.endsWith("/")) {
                    strReplace = strReplace.concat("/");
                }
                this.val$target.putArchiveEntry(sevenZOutputFile.createArchiveEntry(path, strReplace, new LinkOption[0]));
                if (z) {
                    this.val$target.write(path, new OpenOption[0]);
                }
                this.val$target.closeArchiveEntry();
            }
            return FileVisitResult.CONTINUE;
        }
    }

    private boolean prefersSeekableByteChannel(String str) {
        return ArchiveStreamFactory.ZIP.equalsIgnoreCase(str) || ArchiveStreamFactory.SEVEN_Z.equalsIgnoreCase(str);
    }

    public void create(String str, SeekableByteChannel seekableByteChannel, File file, CloseableConsumer closeableConsumer) {
        d5 d5Var = new d5(closeableConsumer);
        try {
            if (!prefersSeekableByteChannel(str)) {
                create(str, (OutputStream) d5Var.track(Channels.newOutputStream(seekableByteChannel)), file);
            } else if (ArchiveStreamFactory.ZIP.equalsIgnoreCase(str)) {
                create((ArchiveOutputStream<?>) d5Var.track(new ZipArchiveOutputStream(seekableByteChannel)), file);
            } else {
                if (!ArchiveStreamFactory.SEVEN_Z.equalsIgnoreCase(str)) {
                    throw new ArchiveException("Don't know how to handle format " + str);
                }
                create((SevenZOutputFile) d5Var.track(new SevenZOutputFile(seekableByteChannel)), file);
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

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static class b extends SimpleFileVisitor {
        private final Path directory;
        private final LinkOption[] linkOptions;
        private final ArchiveOutputStream<Object> target;

        private b(ArchiveOutputStream<Object> archiveOutputStream, Path path, LinkOption... linkOptionArr) {
            this.target = archiveOutputStream;
            this.directory = path;
            this.linkOptions = linkOptionArr == null ? IOUtils.EMPTY_LINK_OPTIONS : (LinkOption[]) linkOptionArr.clone();
        }

        public FileVisitResult visit(Path path, BasicFileAttributes basicFileAttributes, boolean z) throws IOException {
            Objects.requireNonNull(path);
            Objects.requireNonNull(basicFileAttributes);
            String strReplace = this.directory.relativize(path).toString().replace('\\', '/');
            if (!strReplace.isEmpty()) {
                ArchiveOutputStream<Object> archiveOutputStream = this.target;
                if (!z && !strReplace.endsWith("/")) {
                    strReplace = strReplace.concat("/");
                }
                this.target.putArchiveEntry(archiveOutputStream.createArchiveEntry(path, strReplace, this.linkOptions));
                if (z) {
                    Files.copy(path, this.target);
                }
                this.target.closeArchiveEntry();
            }
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
            return visit(path, basicFileAttributes, false);
        }

        @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
        public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
            return visit(path, basicFileAttributes, true);
        }

        public /* synthetic */ b(ArchiveOutputStream archiveOutputStream, Path path, LinkOption[] linkOptionArr, a aVar) {
            this(archiveOutputStream, path, linkOptionArr);
        }
    }

    public void create(ArchiveOutputStream<?> archiveOutputStream, Path path) throws IOException {
        create(archiveOutputStream, path, EMPTY_FileVisitOption, new LinkOption[0]);
    }

    public void create(ArchiveOutputStream<?> archiveOutputStream, Path path, EnumSet<FileVisitOption> enumSet, LinkOption... linkOptionArr) throws IOException {
        Files.walkFileTree(path, enumSet, Integer.MAX_VALUE, new b(archiveOutputStream, path, linkOptionArr, null));
        archiveOutputStream.finish();
    }

    public void create(SevenZOutputFile sevenZOutputFile, File file) throws IOException {
        create(sevenZOutputFile, file.toPath());
    }

    public void create(SevenZOutputFile sevenZOutputFile, Path path) throws IOException {
        Files.walkFileTree(path, new a(null, path, new LinkOption[0], path, sevenZOutputFile));
        sevenZOutputFile.finish();
    }

    public void create(String str, File file, File file2) throws IOException {
        create(str, file.toPath(), file2.toPath());
    }

    @Deprecated
    public void create(String str, OutputStream outputStream, File file) {
        create(str, outputStream, file, CloseableConsumer.NULL_CONSUMER);
    }

    public void create(String str, OutputStream outputStream, File file, CloseableConsumer closeableConsumer) {
        d5 d5Var = new d5(closeableConsumer);
        try {
            create((ArchiveOutputStream<?>) d5Var.track(ArchiveStreamFactory.DEFAULT.createArchiveOutputStream(str, outputStream)), file);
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

    public void create(String str, Path path, Path path2) throws IOException {
        if (prefersSeekableByteChannel(str)) {
            FileChannel fileChannelOpen = FileChannel.open(path, StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                create(str, fileChannelOpen, path2);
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
        ArchiveOutputStream<?> archiveOutputStreamCreateArchiveOutputStream = ArchiveStreamFactory.DEFAULT.createArchiveOutputStream(str, Files.newOutputStream(path, new OpenOption[0]));
        try {
            create(archiveOutputStreamCreateArchiveOutputStream, path2, EMPTY_FileVisitOption, new LinkOption[0]);
            if (archiveOutputStreamCreateArchiveOutputStream != null) {
                archiveOutputStreamCreateArchiveOutputStream.close();
            }
        } catch (Throwable th3) {
            if (archiveOutputStreamCreateArchiveOutputStream != null) {
                try {
                    archiveOutputStreamCreateArchiveOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Deprecated
    public void create(String str, SeekableByteChannel seekableByteChannel, File file) {
        create(str, seekableByteChannel, file, CloseableConsumer.NULL_CONSUMER);
    }

    public void create(ArchiveOutputStream<?> archiveOutputStream, File file) throws IOException {
        create(archiveOutputStream, file.toPath(), EMPTY_FileVisitOption, new LinkOption[0]);
    }

    public void create(String str, SeekableByteChannel seekableByteChannel, Path path) throws IOException {
        if (ArchiveStreamFactory.SEVEN_Z.equalsIgnoreCase(str)) {
            SevenZOutputFile sevenZOutputFile = new SevenZOutputFile(seekableByteChannel);
            try {
                create(sevenZOutputFile, path);
                sevenZOutputFile.close();
                return;
            } catch (Throwable th) {
                try {
                    sevenZOutputFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (ArchiveStreamFactory.ZIP.equalsIgnoreCase(str)) {
            ZipArchiveOutputStream zipArchiveOutputStream = new ZipArchiveOutputStream(seekableByteChannel);
            try {
                create(zipArchiveOutputStream, path, EMPTY_FileVisitOption, new LinkOption[0]);
                zipArchiveOutputStream.close();
                return;
            } catch (Throwable th3) {
                try {
                    zipArchiveOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        k3.k(str);
    }
}
