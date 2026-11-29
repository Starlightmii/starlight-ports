package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import og.h;
import sg.a;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class EmptyFileFilter extends a implements Serializable {
    public static final e EMPTY;
    public static final e NOT_EMPTY;
    private static final long serialVersionUID = 3631422087512832211L;

    static {
        EmptyFileFilter emptyFileFilter = new EmptyFileFilter();
        EMPTY = emptyFileFilter;
        NOT_EMPTY = emptyFileFilter.negate();
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        if (file == null) {
            return true;
        }
        if (!file.isDirectory()) {
            return file.length() == 0;
        }
        File[] fileArrListFiles = file.listFiles();
        byte[] bArr = h.f12065a;
        return (fileArrListFiles == null ? 0 : fileArrListFiles.length) == 0;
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

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        if (path == null) {
            return toFileVisitResult(true);
        }
        return get(new androidx.window.embedding.a(2, this, path));
    }
}
