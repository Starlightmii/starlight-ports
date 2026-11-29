package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import sg.a;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class SizeFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 7388077430788600069L;
    private final boolean acceptLarger;
    private final long size;

    public SizeFileFilter(long j2) {
        this(j2, true);
    }

    public final boolean a(long j2) {
        return this.acceptLarger != ((j2 > this.size ? 1 : (j2 == this.size ? 0 : -1)) < 0);
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        return a(file != null ? file.length() : 0L);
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
        String str = this.acceptLarger ? ">=" : "<";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        sb2.append(str);
        return androidx.view.e.n(sb2, this.size, ")");
    }

    public SizeFileFilter(long j2, boolean z10) {
        if (j2 < 0) {
            throw new IllegalArgumentException("The size must be non-negative");
        }
        this.size = j2;
        this.acceptLarger = z10;
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return get(new androidx.window.embedding.a(4, this, path));
    }

    @Override // sg.a, java.nio.file.FileVisitor
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        return toFileVisitResult(a(Files.size(path)));
    }
}
