package sg;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.attribute.BasicFileAttributes;

/* JADX INFO: loaded from: classes2.dex */
public interface e extends FileFilter, FilenameFilter, PathMatcher {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f13090q = new String[0];

    FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes);

    @Override // java.io.FileFilter
    boolean accept(File file);

    boolean accept(File file, String str);

    e and(e eVar);

    default boolean matches(Path path) {
        return accept(path, (BasicFileAttributes) null) != FileVisitResult.TERMINATE;
    }

    e negate();
}
