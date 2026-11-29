package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.commons.io.IOCase;
import sg.a;
import sg.e;
import sg.f;

/* JADX INFO: loaded from: classes2.dex */
public class SuffixFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -3389157631240246157L;
    private final IOCase ioCase;
    private final String[] suffixes;

    public SuffixFileFilter(List<String> list) {
        this(list, IOCase.SENSITIVE);
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        return Stream.of((Object[]) this.suffixes).anyMatch(new f(this, file.getName(), 2));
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
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        append(this.suffixes, sb2);
        sb2.append(")");
        return sb2.toString();
    }

    public SuffixFileFilter(List<String> list, IOCase iOCase) {
        Objects.requireNonNull(list, "suffixes");
        this.suffixes = (String[]) list.toArray(e.f13090q);
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return toFileVisitResult(Stream.of((Object[]) this.suffixes).anyMatch(new f(this, qg.f.a(path), 2)));
    }

    public SuffixFileFilter(String str) {
        this(str, IOCase.SENSITIVE);
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return Stream.of((Object[]) this.suffixes).anyMatch(new f(this, str, 2));
    }

    public SuffixFileFilter(String... strArr) {
        this(strArr, IOCase.SENSITIVE);
    }

    public SuffixFileFilter(String str, IOCase iOCase) {
        Objects.requireNonNull(str, "suffix");
        this.suffixes = new String[]{str};
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }

    public SuffixFileFilter(String[] strArr, IOCase iOCase) {
        Objects.requireNonNull(strArr, "suffixes");
        this.suffixes = (String[]) strArr.clone();
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }
}
