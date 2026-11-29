package org.apache.commons.io.filefilter;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7725b;

    public /* synthetic */ b(File file, int i7) {
        this.f7724a = i7;
        this.f7725b = file;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7724a;
        File file = this.f7725b;
        switch (i7) {
            case 0:
                return AndFileFilter.lambda$accept$0(file, (IOFileFilter) obj);
            case 1:
                return OrFileFilter.lambda$accept$0(file, (IOFileFilter) obj);
            default:
                return WildcardFilter.lambda$accept$0(file, (String) obj);
        }
    }
}
