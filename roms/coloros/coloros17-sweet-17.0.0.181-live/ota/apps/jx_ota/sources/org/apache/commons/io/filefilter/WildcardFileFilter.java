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
import sg.h;
import sg.i;

/* JADX INFO: loaded from: classes2.dex */
public class WildcardFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -7426486598995782105L;
    private final IOCase ioCase;
    private final String[] wildcards;

    public WildcardFileFilter(i iVar, h hVar) {
        this(iVar.f13093i, (String[]) null);
    }

    public static Object access$100(Object obj) {
        Objects.requireNonNull(obj, "wildcards");
        return obj;
    }

    public static i builder() {
        i iVar = new i();
        iVar.f13093i = IOCase.SENSITIVE;
        return iVar;
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        return Stream.of((Object[]) this.wildcards).anyMatch(new f(this, file.getName(), 3));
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
        append(this.wildcards, sb2);
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public WildcardFileFilter(List<String> list, IOCase iOCase) {
        this(iOCase, (String[]) list.toArray(e.f13090q));
        Objects.requireNonNull(list, "wildcards");
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return toFileVisitResult(Stream.of((Object[]) this.wildcards).anyMatch(new f(this, qg.f.a(path), 3)));
    }

    public WildcardFileFilter(IOCase iOCase, String... strArr) {
        Objects.requireNonNull(strArr, "wildcards");
        this.wildcards = (String[]) strArr.clone();
        this.ioCase = IOCase.value(iOCase, IOCase.SENSITIVE);
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return Stream.of((Object[]) this.wildcards).anyMatch(new f(this, str, 3));
    }

    @Deprecated
    public WildcardFileFilter(List<String> list) {
        this(list, IOCase.SENSITIVE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public WildcardFileFilter(String str) {
        IOCase iOCase = IOCase.SENSITIVE;
        Objects.requireNonNull(str, "wildcards");
        this(iOCase, str);
    }

    @Deprecated
    public WildcardFileFilter(String... strArr) {
        this(IOCase.SENSITIVE, strArr);
    }

    @Deprecated
    public WildcardFileFilter(String str, IOCase iOCase) {
        this(iOCase, str);
    }

    @Deprecated
    public WildcardFileFilter(String[] strArr, IOCase iOCase) {
        this(iOCase, strArr);
    }
}
