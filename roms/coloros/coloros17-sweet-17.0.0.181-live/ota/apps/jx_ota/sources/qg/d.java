package qg;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.util.function.UnaryOperator;
import org.apache.commons.io.filefilter.SymbolicLinkFileFilter;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends SimpleFileVisitor implements FileVisitor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f12685f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.area.c f12686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f12687b;
    public final SymbolicLinkFileFilter c;
    public final sg.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UnaryOperator f12688e;

    public d(c cVar) {
        cVar.getClass();
        this.f12686a = new androidx.window.area.c(this, 14);
        this.f12687b = cVar.f12681i;
        this.c = cVar.f12682j;
        this.d = cVar.f12683p;
        this.f12688e = cVar.f12684r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Objects.equals(this.f12687b, ((d) obj).f12687b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12687b);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        this.f12687b.f12680b.f12678a++;
        return FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        FileVisitResult fileVisitResultAccept = this.d.accept((Path) obj, basicFileAttributes);
        FileVisitResult fileVisitResult = FileVisitResult.CONTINUE;
        return fileVisitResultAccept != fileVisitResult ? FileVisitResult.SKIP_SUBTREE : fileVisitResult;
    }

    public final String toString() {
        return this.f12687b.toString();
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        Path path = (Path) obj;
        if (Files.exists(path, new LinkOption[0]) && this.c.accept(path, basicFileAttributes) == FileVisitResult.CONTINUE) {
            b bVar = this.f12687b;
            bVar.c.f12678a++;
            bVar.f12679a.f12678a += basicFileAttributes.size();
        }
        return FileVisitResult.CONTINUE;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        androidx.window.area.c cVar = this.f12686a;
        cVar.getClass();
        return super.visitFileFailed((Path) obj, iOException);
    }
}
