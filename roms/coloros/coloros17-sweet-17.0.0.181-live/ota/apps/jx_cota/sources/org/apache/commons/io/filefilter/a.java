package org.apache.commons.io.filefilter;

import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Path f7722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BasicFileAttributes f7723c;

    public /* synthetic */ a(Path path, BasicFileAttributes basicFileAttributes, int i7) {
        this.f7721a = i7;
        this.f7722b = path;
        this.f7723c = basicFileAttributes;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        IOFileFilter iOFileFilter = (IOFileFilter) obj;
        switch (this.f7721a) {
            case 0:
                return AndFileFilter.lambda$accept$2(this.f7722b, this.f7723c, iOFileFilter);
            default:
                return OrFileFilter.lambda$accept$2(this.f7722b, this.f7723c, iOFileFilter);
        }
    }
}
