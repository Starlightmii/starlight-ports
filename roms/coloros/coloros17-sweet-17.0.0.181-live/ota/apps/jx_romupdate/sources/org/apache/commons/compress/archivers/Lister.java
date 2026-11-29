package org.apache.commons.compress.archivers;

import defpackage.j4;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.apache.commons.compress.archivers.sevenz.SevenZArchiveEntry;
import org.apache.commons.compress.archivers.sevenz.SevenZFile;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarFile;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Lister {
    private static final ArchiveStreamFactory FACTORY = ArchiveStreamFactory.DEFAULT;
    private final String[] args;
    private final boolean quiet;

    public Lister(boolean z, String... strArr) {
        this.quiet = z;
        this.args = (String[]) strArr.clone();
        Objects.requireNonNull(strArr[0], "args[0]");
    }

    private static <T extends ArchiveInputStream<? extends E>, E extends ArchiveEntry> T createArchiveInputStream(String[] strArr, InputStream inputStream) {
        return strArr.length > 1 ? (T) FACTORY.createArchiveInputStream(strArr[1], inputStream) : (T) FACTORY.createArchiveInputStream(inputStream);
    }

    private static String detectFormat(Path path) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path, new OpenOption[0]));
        try {
            String strDetect = ArchiveStreamFactory.detect(bufferedInputStream);
            bufferedInputStream.close();
            return strDetect;
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void list(Path path, String... strArr) throws IOException {
        println("Analyzing " + path);
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            System.err.println(path + " doesn't exist or is a directory");
        }
        String lowerCase = (strArr.length > 1 ? strArr[1] : detectFormat(path)).toLowerCase(Locale.ROOT);
        println("Detected format " + lowerCase);
        lowerCase.getClass();
        switch (lowerCase) {
            case "7z":
                list7z(path);
                break;
            case "tar":
                listZipUsingTarFile(path);
                break;
            case "zip":
                listZipUsingZipFile(path);
                break;
            default:
                listStream(path, strArr);
                break;
        }
    }

    private void list7z(Path path) throws IOException {
        String name;
        SevenZFile sevenZFile = ((SevenZFile.Builder) SevenZFile.builder().setPath(path)).get();
        try {
            println("Created " + sevenZFile);
            while (true) {
                SevenZArchiveEntry nextEntry = sevenZFile.getNextEntry();
                if (nextEntry == null) {
                    sevenZFile.close();
                    return;
                }
                if (nextEntry.getName() == null) {
                    name = sevenZFile.getDefaultName() + " (entry name was null)";
                } else {
                    name = nextEntry.getName();
                }
                println(name);
            }
        } catch (Throwable th) {
            if (sevenZFile != null) {
                try {
                    sevenZFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void listStream(Path path, String[] strArr) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path, new OpenOption[0]));
        try {
            ArchiveInputStream archiveInputStreamCreateArchiveInputStream = createArchiveInputStream(strArr, bufferedInputStream);
            try {
                println("Created " + archiveInputStreamCreateArchiveInputStream.toString());
                while (true) {
                    ArchiveEntry nextEntry = archiveInputStreamCreateArchiveInputStream.getNextEntry();
                    if (nextEntry == null) {
                        archiveInputStreamCreateArchiveInputStream.close();
                        bufferedInputStream.close();
                        return;
                    }
                    println(nextEntry);
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                if (archiveInputStreamCreateArchiveInputStream != null) {
                    try {
                        archiveInputStreamCreateArchiveInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            bufferedInputStream.close();
            throw th4;
        }
    }

    private void listZipUsingTarFile(Path path) {
        TarFile tarFile = new TarFile(path);
        try {
            println("Created " + tarFile);
            List<TarArchiveEntry> entries = tarFile.getEntries();
            j4 j4Var = new j4(5);
            j4Var.b = this;
            VarHandle.storeStoreFence();
            entries.forEach(j4Var);
            tarFile.close();
        } catch (Throwable th) {
            try {
                tarFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void listZipUsingZipFile(Path path) throws IOException {
        ZipFile zipFile = ((ZipFile.Builder) ZipFile.builder().setPath(path)).get();
        try {
            println("Created " + zipFile);
            Enumeration<ZipArchiveEntry> entries = zipFile.getEntries();
            while (entries.hasMoreElements()) {
                println(entries.nextElement());
            }
            zipFile.close();
        } catch (Throwable th) {
            if (zipFile != null) {
                try {
                    zipFile.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static void main(String... strArr) throws IOException {
        if (strArr == null || strArr.length == 0) {
            usage();
        } else {
            new Lister(false, strArr).go();
        }
    }

    private void println(String str) {
        if (this.quiet) {
            return;
        }
        System.out.println(str);
    }

    private static void usage() {
        System.err.println("Parameters: archive-name [archive-type]\n");
        System.err.println("The magic archive-type 'zipfile' prefers ZipFile over ZipArchiveInputStream");
        System.err.println("The magic archive-type 'tarfile' prefers TarFile over TarArchiveInputStream");
    }

    public void go() throws IOException {
        list(Paths.get(this.args[0], new String[0]), this.args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void println(ArchiveEntry archiveEntry) {
        println(archiveEntry.getName());
    }

    @Deprecated
    public Lister() {
        this(false, "");
    }
}
