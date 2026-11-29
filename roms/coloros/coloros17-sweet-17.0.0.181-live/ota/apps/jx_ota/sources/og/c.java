package og;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.UnaryOperator;
import org.apache.commons.io.filefilter.SymbolicLinkFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File[] f12057a;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf)))));
        bigIntegerValueOf.multiply(BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L)));
        f12057a = new File[0];
    }

    public static long a(File file) {
        try {
            Objects.requireNonNull(file, "file");
            return Files.getLastModifiedTime(file.toPath(), new LinkOption[0]).toMillis();
        } catch (IOException e3) {
            throw new UncheckedIOException(e3);
        }
    }

    public static void b(File file) throws FileNotFoundException {
        Objects.requireNonNull(file, "directory");
        if (file.isDirectory()) {
            return;
        }
        if (file.exists()) {
            throw new IllegalArgumentException("Parameter 'directory' is not a directory: '" + file + "'");
        }
        throw new FileNotFoundException("Directory '" + file + "' does not exist.");
    }

    public static long c(File file) {
        try {
            b(file);
            try {
                Path path = file.toPath();
                OpenOption[] openOptionArr = qg.f.f12689a;
                int i9 = qg.d.f12685f;
                qg.c cVar = new qg.c();
                cVar.f12681i = new qg.b();
                cVar.f12682j = new SymbolicLinkFileFilter(FileVisitResult.TERMINATE, FileVisitResult.CONTINUE);
                cVar.f12683p = TrueFileFilter.INSTANCE;
                cVar.f12684r = UnaryOperator.identity();
                cVar.f12681i = new qg.b();
                qg.d dVar = new qg.d(cVar);
                Files.walkFileTree(path, dVar);
                return dVar.f12687b.f12679a.f12678a;
            } catch (IOException e3) {
                throw new UncheckedIOException(e3);
            }
        } catch (FileNotFoundException e10) {
            throw new UncheckedIOException(e10);
        }
    }
}
