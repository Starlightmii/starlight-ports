package org.apache.commons.io.filefilter;

import com.oplus.ota.opex.b;
import java.io.File;
import java.io.Serializable;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import sg.a;
import sg.c;
import sg.d;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class OrFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 5767770777065432721L;
    private final List<e> fileFilters;

    public OrFileFilter() {
        this(0);
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        return this.fileFilters.stream().anyMatch(new c(file, 1));
    }

    public void addFileFilter(e eVar) {
        List<e> list = this.fileFilters;
        Objects.requireNonNull(eVar, "fileFilter");
        list.add(eVar);
    }

    @Override // sg.e
    public e and(e eVar) {
        return new AndFileFilter(this, eVar);
    }

    public List<e> getFileFilters() {
        return Collections.unmodifiableList(this.fileFilters);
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

    public boolean removeFileFilter(e eVar) {
        return this.fileFilters.remove(eVar);
    }

    public void setFileFilters(List<e> list) {
        this.fileFilters.clear();
        List<e> list2 = this.fileFilters;
        Objects.requireNonNull(list, "fileFilters");
        list2.addAll(list);
    }

    @Override // sg.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("(");
        append(this.fileFilters, sb2);
        sb2.append(")");
        return sb2.toString();
    }

    public OrFileFilter(ArrayList arrayList) {
        this.fileFilters = arrayList;
    }

    @Override // sg.a, sg.e, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return this.fileFilters.stream().anyMatch(new d(str, 1, file));
    }

    public void addFileFilter(e... eVarArr) {
        Objects.requireNonNull(eVarArr, "fileFilters");
        Stream.of((Object[]) eVarArr).forEach(new b(this, 5));
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return a.toDefaultFileVisitResult(this.fileFilters.stream().anyMatch(new sg.b(path, basicFileAttributes, 1)));
    }

    public OrFileFilter(int i9) {
        this(new ArrayList(i9));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrFileFilter(e... eVarArr) {
        this(eVarArr.length);
        Objects.requireNonNull(eVarArr, "fileFilters");
        addFileFilter(eVarArr);
    }

    public OrFileFilter(e eVar, e eVar2) {
        this(2);
        addFileFilter(eVar);
        addFileFilter(eVar2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrFileFilter(List<e> list) {
        this(new ArrayList(list));
        Objects.requireNonNull(list, "fileFilters");
    }
}
