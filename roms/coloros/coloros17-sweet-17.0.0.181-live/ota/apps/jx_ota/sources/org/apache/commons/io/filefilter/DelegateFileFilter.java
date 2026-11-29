package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import sg.a;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class DelegateFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -8723373124984771318L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient FileFilter f12330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient FilenameFilter f12331b;

    public DelegateFileFilter(FileFilter fileFilter) {
        Objects.requireNonNull(fileFilter, "filter");
        this.f12330a = fileFilter;
        this.f12331b = null;
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        FileFilter fileFilter = this.f12330a;
        return fileFilter != null ? fileFilter.accept(file) : super.accept(file);
    }

    @Override // sg.e
    public e and(e eVar) {
        return new AndFileFilter(this, eVar);
    }

    @Override // sg.e, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // sg.e
    public e negate() {
        return new NotFileFilter(this);
    }

    public e or(e eVar) {
        return new OrFileFilter(this, eVar);
    }

    @Override // sg.a
    public String toString() {
        return dc.a.i(new StringBuilder(), super.toString(), "(", Objects.toString(this.f12330a, Objects.toString(this.f12331b, null)), ")");
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return a.toDefaultFileVisitResult(path != null && accept(path.toFile()));
    }

    public DelegateFileFilter(FilenameFilter filenameFilter) {
        Objects.requireNonNull(filenameFilter, "filter");
        this.f12331b = filenameFilter;
        this.f12330a = null;
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        FilenameFilter filenameFilter = this.f12331b;
        if (filenameFilter != null) {
            return filenameFilter.accept(file, str);
        }
        return super.accept(file, str);
    }
}
