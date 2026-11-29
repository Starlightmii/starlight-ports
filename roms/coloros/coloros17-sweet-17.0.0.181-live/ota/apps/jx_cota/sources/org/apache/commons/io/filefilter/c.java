package org.apache.commons.io.filefilter;

import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f7727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7728c;

    public /* synthetic */ c(File file, int i7, String str) {
        this.f7726a = i7;
        this.f7727b = file;
        this.f7728c = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        IOFileFilter iOFileFilter = (IOFileFilter) obj;
        switch (this.f7726a) {
            case 0:
                return AndFileFilter.lambda$accept$1(this.f7727b, this.f7728c, iOFileFilter);
            default:
                return OrFileFilter.lambda$accept$1(this.f7727b, this.f7728c, iOFileFilter);
        }
    }
}
