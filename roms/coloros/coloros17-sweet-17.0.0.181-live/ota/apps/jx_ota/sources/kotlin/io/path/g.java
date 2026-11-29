package kotlin.io.path;

import java.nio.file.FileSystem;
import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.jvm.internal.j;
import kotlin.text.o;
import kotlin.text.v;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Path f10912a = Paths.get("", new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f10913b = Paths.get("..", new String[0]);

    public static Path a(Path path, Path base) {
        Path path2;
        j.g(path, "path");
        j.g(base, "base");
        Path pathNormalize = base.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i9 = 0; i9 < iMin; i9++) {
            Path name = pathNormalize.getName(i9);
            Path path3 = f10913b;
            if (!j.b(name, path3)) {
                break;
            }
            if (!j.b(pathNormalize2.getName(i9), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (pathNormalize2.equals(pathNormalize) || !pathNormalize.equals(f10912a)) {
            path2 = pathNormalize2;
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            j.f(separator, "getSeparator(...)");
            if (v.N(string, separator, false)) {
                FileSystem fileSystem = pathRelativize.getFileSystem();
                int length = pathRelativize.getFileSystem().getSeparator().length();
                if (length < 0) {
                    throw new IllegalArgumentException(androidx.view.e.h(length, "Requested character count ", " is less than zero.").toString());
                }
                int length2 = string.length() - length;
                if (length2 < 0) {
                    length2 = 0;
                }
                path2 = fileSystem.getPath(o.v0(length2, string), new String[0]);
            } else {
                path2 = pathRelativize;
            }
        }
        path2 = pathNormalize2;
        j.d(path2);
        return path2;
    }
}
