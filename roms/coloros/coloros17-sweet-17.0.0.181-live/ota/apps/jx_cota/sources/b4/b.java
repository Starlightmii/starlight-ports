package b4;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.function.BiPredicate;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements IOFunction, IOSupplier, IOTriFunction, IOQuadFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2541a;

    public /* synthetic */ b(int i7) {
        this.f2541a = i7;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f2541a) {
            case 8:
                return Long.valueOf(FileUtils.lastModified((File) obj));
            case 11:
                return Files.list((Path) obj);
            case 13:
                return Files.readAllBytes((Path) obj);
            case 16:
                return Files.readAllLines((Path) obj);
            case 18:
                return Long.valueOf(Files.size((Path) obj));
            case 23:
                return Files.newBufferedReader((Path) obj);
            case 25:
                return Files.readSymbolicLink((Path) obj);
            default:
                return Files.probeContentType((Path) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        return IOUtils.lambda$toString$2();
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        switch (this.f2541a) {
            case 10:
                return Files.write((Path) obj, (byte[]) obj2, (OpenOption[]) obj3);
            case 11:
            case 13:
            case 16:
            case 18:
            case 21:
            default:
                return Files.write((Path) obj, (Iterable<? extends CharSequence>) obj2, (OpenOption[]) obj3);
            case 12:
                return Files.walk((Path) obj, ((Integer) obj2).intValue(), (FileVisitOption[]) obj3);
            case 14:
                return Files.getAttribute((Path) obj, (String) obj2, (LinkOption[]) obj3);
            case 15:
                return Files.move((Path) obj, (Path) obj2, (CopyOption[]) obj3);
            case 17:
                return Files.readAttributes((Path) obj, (Class) obj2, (LinkOption[]) obj3);
            case 19:
                return Files.createTempFile((String) obj, (String) obj2, (FileAttribute[]) obj3);
            case 20:
                return Files.newBufferedWriter((Path) obj, (Charset) obj2, (OpenOption[]) obj3);
            case 22:
                return Files.copy((Path) obj, (Path) obj2, (CopyOption[]) obj3);
        }
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        Path path = (Path) obj;
        switch (this.f2541a) {
            case 21:
                return Files.find(path, ((Integer) obj2).intValue(), (BiPredicate) obj3, (FileVisitOption[]) obj4);
            case 24:
                return Files.setAttribute(path, (String) obj2, obj3, (LinkOption[]) obj4);
            case 26:
                return Files.write(path, (Iterable) obj2, (Charset) obj3, (OpenOption[]) obj4);
            default:
                return Files.createTempFile(path, (String) obj2, (String) obj3, (FileAttribute[]) obj4);
        }
    }
}
