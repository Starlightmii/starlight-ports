package org.apache.commons.compress.harmony.unpack200;

import defpackage.k3;
import defpackage.k4;
import defpackage.yb;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.jar.JarOutputStream;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.harmony.pack200.Pack200Adapter;
import org.apache.commons.compress.harmony.pack200.Pack200Exception;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class Pack200UnpackerAdapter extends Pack200Adapter implements Pack200.Unpacker {
    public static k4 newBoundedInputStream(InputStream inputStream) {
        if (inputStream instanceof k4) {
            return (k4) inputStream;
        }
        if (inputStream instanceof FilterInputStream) {
            return newBoundedInputStream(unwrap((FilterInputStream) inputStream));
        }
        return inputStream instanceof FileInputStream ? newBoundedInputStream((FileInputStream) inputStream) : new k4(inputStream);
    }

    private static <T> T readField(Object obj, String str) {
        try {
            return (T) yb.t(obj, str);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public static String readPath(FileInputStream fileInputStream) {
        return (String) readField(fileInputStream, "path");
    }

    public static InputStream unwrap(InputStream inputStream) {
        return inputStream instanceof FilterInputStream ? unwrap((FilterInputStream) inputStream) : inputStream;
    }

    @Override // org.apache.commons.compress.java.util.jar.Pack200.Unpacker
    public void unpack(File file, JarOutputStream jarOutputStream) throws IOException {
        if (file == null || jarOutputStream == null) {
            k3.w("Must specify both input and output streams");
            return;
        }
        long length = file.length();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(file.toPath(), new OpenOption[0]), (length <= 0 || length >= 8192) ? CpioConstants.C_ISCHR : (int) length);
        try {
            unpack(bufferedInputStream, jarOutputStream);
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

    public static InputStream unwrap(FilterInputStream filterInputStream) {
        return (InputStream) readField(filterInputStream, "in");
    }

    private static k4 newBoundedInputStream(FileInputStream fileInputStream) {
        return newBoundedInputStream(readPath(fileInputStream), new String[0]);
    }

    public static k4 newBoundedInputStream(File file) {
        return newBoundedInputStream(file.toPath());
    }

    public static k4 newBoundedInputStream(Path path) {
        return new k4(new BufferedInputStream(Files.newInputStream(path, new OpenOption[0])), Files.size(path));
    }

    public static k4 newBoundedInputStream(String str, String... strArr) {
        return newBoundedInputStream(Paths.get(str, strArr));
    }

    public static k4 newBoundedInputStream(URL url) {
        return newBoundedInputStream(Paths.get(url.toURI()));
    }

    @Override // org.apache.commons.compress.java.util.jar.Pack200.Unpacker
    public void unpack(InputStream inputStream, JarOutputStream jarOutputStream) throws IOException {
        if (inputStream != null && jarOutputStream != null) {
            completed(0.0d);
            try {
                new Archive(inputStream, jarOutputStream).unpack();
                completed(1.0d);
                return;
            } catch (Pack200Exception e) {
                k3.v(e, "Failed to unpack Jar:");
                return;
            }
        }
        k3.w("Must specify both input and output streams");
    }
}
