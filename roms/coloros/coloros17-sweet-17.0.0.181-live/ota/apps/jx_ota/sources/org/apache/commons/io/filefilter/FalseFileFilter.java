package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class FalseFileFilter implements e, Serializable {
    public static final e FALSE;
    public static final e INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12332a = Boolean.FALSE.toString();
    private static final long serialVersionUID = 6210271677940926200L;

    static {
        FalseFileFilter falseFileFilter = new FalseFileFilter();
        FALSE = falseFileFilter;
        INSTANCE = falseFileFilter;
    }

    @Override // sg.e, java.io.FileFilter
    public boolean accept(File file) {
        return false;
    }

    @Override // sg.e
    public e and(e eVar) {
        return INSTANCE;
    }

    @Override // sg.e, java.nio.file.PathMatcher
    public /* bridge */ /* synthetic */ boolean matches(Path path) {
        return super.matches(path);
    }

    @Override // sg.e
    public e negate() {
        return TrueFileFilter.INSTANCE;
    }

    public e or(e eVar) {
        return eVar;
    }

    public String toString() {
        return f12332a;
    }

    @Override // sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return false;
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return FileVisitResult.TERMINATE;
    }
}
