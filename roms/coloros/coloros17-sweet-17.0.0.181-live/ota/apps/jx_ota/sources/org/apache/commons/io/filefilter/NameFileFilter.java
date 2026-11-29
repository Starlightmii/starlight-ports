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
public class NameFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 176844364689077340L;
    private final IOCase ioCase;
    private final String[] names;

    public NameFileFilter(List<String> list) {
        this(list, (IOCase) null);
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        if (file != null) {
            if (Stream.of((Object[]) this.names).anyMatch(new f(this, file.getName(), 0))) {
                return true;
            }
        }
        return false;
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
        append(this.names, sb2);
        sb2.append(")");
        return sb2.toString();
    }

    public NameFileFilter(List<String> list, IOCase iOCase) {
        Objects.requireNonNull(list, "names");
        this.names = (String[]) list.toArray(e.f13090q);
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return toFileVisitResult(Stream.of((Object[]) this.names).anyMatch(new f(this, qg.f.a(path), 0)));
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return Stream.of((Object[]) this.names).anyMatch(new f(this, str, 0));
    }

    public NameFileFilter(String str) {
        this(str, IOCase.SENSITIVE);
    }

    public NameFileFilter(String... strArr) {
        this(strArr, IOCase.SENSITIVE);
    }

    public NameFileFilter(String str, IOCase iOCase) {
        Objects.requireNonNull(str, "name");
        this.names = new String[]{str};
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }

    public NameFileFilter(String[] strArr, IOCase iOCase) {
        Objects.requireNonNull(strArr, "names");
        this.names = (String[]) strArr.clone();
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }
}
