package org.apache.commons.compress.archivers.sevenz;

import java.util.function.ToLongFunction;
import org.apache.commons.compress.archivers.tar.TarArchiveStructSparse;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements ToLongFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7621a;

    public /* synthetic */ f(int i7) {
        this.f7621a = i7;
    }

    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        switch (this.f7621a) {
            case 0:
                return ((Integer) obj).longValue();
            case 1:
                return ((TarArchiveStructSparse) obj).getOffset();
            case 2:
                return ((ZipArchiveEntry) obj).getDiskNumberStart();
            default:
                return ((ZipArchiveEntry) obj).getLocalHeaderOffset();
        }
    }
}
