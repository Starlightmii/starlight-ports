package sg;

import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Path f13085b;
    public final /* synthetic */ BasicFileAttributes c;

    public /* synthetic */ b(Path path, BasicFileAttributes basicFileAttributes, int i9) {
        this.f13084a = i9;
        this.f13085b = path;
        this.c = basicFileAttributes;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        e eVar = (e) obj;
        switch (this.f13084a) {
            case 0:
                return eVar.accept(this.f13085b, this.c) == FileVisitResult.CONTINUE;
            default:
                return eVar.accept(this.f13085b, this.c) == FileVisitResult.CONTINUE;
        }
    }
}
