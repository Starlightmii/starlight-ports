package org.apache.commons.compress.harmony.pack200;

import defpackage.k3;
import defpackage.w4;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class PackingUtils {
    private static FileHandler fileHandler;
    private static a packingLogger = new a("org.harmony.apache.pack200", null);

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a extends Logger {
        private boolean verbose;

        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // java.util.logging.Logger
        public void log(LogRecord logRecord) {
            if (this.verbose) {
                super.log(logRecord);
            }
        }

        public void setVerbose(boolean z) {
            this.verbose = z;
        }
    }

    static {
        LogManager.getLogManager().addLogger(packingLogger);
    }

    public static void config(PackingOptions packingOptions) {
        String logFile = packingOptions != null ? packingOptions.getLogFile() : null;
        FileHandler fileHandler2 = fileHandler;
        if (fileHandler2 != null) {
            fileHandler2.close();
        }
        if (logFile != null) {
            FileHandler fileHandler3 = new FileHandler(logFile, false);
            fileHandler = fileHandler3;
            fileHandler3.setFormatter(new SimpleFormatter());
            packingLogger.addHandler(fileHandler);
            packingLogger.setUseParentHandlers(false);
        }
        if (packingOptions != null) {
            packingLogger.setVerbose(packingOptions.isVerbose());
        }
    }

    public static void copyThroughJar(JarFile jarFile, OutputStream outputStream) throws IOException {
        JarOutputStream jarOutputStream = new JarOutputStream(outputStream);
        try {
            jarOutputStream.setComment("PACK200");
            byte[] bArr = new byte[16384];
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                jarOutputStream.putNextEntry(jarEntryNextElement);
                InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            jarOutputStream.write(bArr, 0, i);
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
                jarOutputStream.closeEntry();
                log("Packed " + jarEntryNextElement.getName());
                inputStream.close();
            }
            jarFile.close();
            jarOutputStream.close();
        } catch (Throwable th3) {
            try {
                jarOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static List<Archive.a> getPackingFileListFromJar(JarFile jarFile, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
            try {
                arrayList.add(new Archive.a(readJarEntry(jarEntryNextElement, new BufferedInputStream(inputStream)), jarEntryNextElement));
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
        if (!z) {
            reorderPackingFiles(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$reorderPackingFiles$0(Archive.a aVar, Archive.a aVar2) {
        String name = aVar.getName();
        String name2 = aVar2.getName();
        if (name.equals(name2)) {
            return 0;
        }
        if ("META-INF/MANIFEST.MF".equals(name)) {
            return -1;
        }
        if ("META-INF/MANIFEST.MF".equals(name2)) {
            return 1;
        }
        return name.compareTo(name2);
    }

    public static void log(String str) {
        packingLogger.log(Level.INFO, str);
    }

    private static byte[] readJarEntry(JarEntry jarEntry, InputStream inputStream) {
        long size = jarEntry.getSize();
        if (size > 2147483647L) {
            k3.w("Large Class!");
            return null;
        }
        if (size < 0) {
            size = 0;
        }
        byte[] bArr = new byte[(int) size];
        if (inputStream.read(bArr) == size) {
            return bArr;
        }
        k3.w("Error reading from stream");
        return null;
    }

    private static void reorderPackingFiles(List<Archive.a> list) {
        Iterator<Archive.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isDirectory()) {
                it.remove();
            }
        }
        list.sort(new w4(4));
    }

    public static List<Archive.a> getPackingFileListFromJar(JarInputStream jarInputStream, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        Manifest manifest = jarInputStream.getManifest();
        if (manifest != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            manifest.write(byteArrayOutputStream);
            arrayList.add(new Archive.a("META-INF/MANIFEST.MF", byteArrayOutputStream.toByteArray(), 0L));
        }
        while (true) {
            JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
            if (nextJarEntry == null) {
                break;
            }
            arrayList.add(new Archive.a(readJarEntry(nextJarEntry, new BufferedInputStream(jarInputStream)), nextJarEntry));
        }
        if (!z) {
            reorderPackingFiles(arrayList);
        }
        return arrayList;
    }

    public static void copyThroughJar(JarInputStream jarInputStream, OutputStream outputStream) throws IOException {
        JarOutputStream jarOutputStream = new JarOutputStream(outputStream, jarInputStream.getManifest());
        try {
            jarOutputStream.setComment("PACK200");
            log("Packed META-INF/MANIFEST.MF");
            byte[] bArr = new byte[16384];
            while (true) {
                JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
                if (nextJarEntry != null) {
                    jarOutputStream.putNextEntry(nextJarEntry);
                    while (true) {
                        int i = jarInputStream.read(bArr);
                        if (i != -1) {
                            jarOutputStream.write(bArr, 0, i);
                        }
                    }
                    log("Packed " + nextJarEntry.getName());
                } else {
                    jarInputStream.close();
                    jarOutputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                jarOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
