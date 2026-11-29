package org.apache.commons.io;

import java.io.File;
import org.apache.commons.io.filefilter.IOFileFilter;
import org.apache.commons.io.function.IOFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOFileFilter f7817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOFileFilter f7818c;

    public /* synthetic */ k(IOFileFilter iOFileFilter, IOFileFilter iOFileFilter2, int i7) {
        this.f7816a = i7;
        this.f7817b = iOFileFilter;
        this.f7818c = iOFileFilter2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        File file = (File) obj;
        switch (this.f7816a) {
            case 0:
                return FileUtils.lambda$listFiles$9(this.f7817b, this.f7818c, file);
            default:
                return FileUtils.lambda$listFilesAndDirs$11(this.f7817b, this.f7818c, file);
        }
    }
}
