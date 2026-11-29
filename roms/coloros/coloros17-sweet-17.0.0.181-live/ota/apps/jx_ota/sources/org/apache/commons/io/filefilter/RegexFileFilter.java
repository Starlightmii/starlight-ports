package org.apache.commons.io.filefilter;

import com.google.common.math.o;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Objects;
import java.util.function.Function;
import java.util.regex.Pattern;
import org.apache.commons.io.IOCase;
import sg.a;
import sg.e;
import sg.g;

/* JADX INFO: loaded from: classes2.dex */
public class RegexFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 4269646126155225062L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Function f12333a;
    private final Pattern pattern;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RegexFileFilter(String str, int i9) {
        this(Pattern.compile(str, i9));
        Objects.requireNonNull(str, "pattern");
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.pattern.matcher(str).matches();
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
        return "RegexFileFilter [pattern=" + this.pattern + "]";
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        String str = (String) this.f12333a.apply(path);
        return toFileVisitResult(str != null && this.pattern.matcher(str).matches());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RegexFileFilter(String str, IOCase iOCase) {
        int i9 = IOCase.isCaseSensitive(iOCase) ? 0 : 2;
        Objects.requireNonNull(str, "pattern");
        this(Pattern.compile(str, i9));
    }

    public RegexFileFilter(Pattern pattern) {
        this(pattern, new g());
    }

    public RegexFileFilter(Pattern pattern, Function<Path, String> function) {
        Objects.requireNonNull(pattern, "pattern");
        this.pattern = pattern;
        this.f12333a = function == null ? new o(6) : function;
    }

    public RegexFileFilter(String str) {
        this(str, 0);
    }
}
