package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.io.UncheckedIOException;
import java.nio.file.FileVisitResult;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.Date;
import java.util.Objects;
import og.c;
import qg.f;
import sg.a;
import sg.e;

/* JADX INFO: loaded from: classes2.dex */
public class AgeFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -2132740084016138541L;
    private final boolean acceptOlder;
    private final Instant cutoffInstant;

    public AgeFileFilter(Date date) {
        this(date, true);
    }

    @Override // sg.a, sg.e, java.io.FileFilter
    public boolean accept(File file) {
        boolean z10 = this.acceptOlder;
        Instant instant = this.cutoffInstant;
        File[] fileArr = c.f12057a;
        Objects.requireNonNull(instant, "instant");
        try {
            return z10 != f.b(file.toPath(), instant, new LinkOption[0]);
        } catch (IOException e3) {
            throw new UncheckedIOException(e3);
        }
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
        return super.toString() + "(" + (this.acceptOlder ? "<=" : ">") + this.cutoffInstant + ")";
    }

    public AgeFileFilter(Date date, boolean z10) {
        this(date.toInstant(), z10);
    }

    public AgeFileFilter(File file) {
        this(file, true);
    }

    public AgeFileFilter(File file, boolean z10) {
        this(c.a(file), z10);
    }

    public AgeFileFilter(Instant instant) {
        this(instant, true);
    }

    public AgeFileFilter(Instant instant, boolean z10) {
        this.acceptOlder = z10;
        this.cutoffInstant = instant;
    }

    @Override // sg.e
    public FileVisitResult accept(Path path, BasicFileAttributes basicFileAttributes) {
        return get(new androidx.window.embedding.a(1, this, path));
    }

    public AgeFileFilter(long j2) {
        this(Instant.ofEpochMilli(j2), true);
    }

    public AgeFileFilter(long j2, boolean z10) {
        this(Instant.ofEpochMilli(j2), z10);
    }
}
